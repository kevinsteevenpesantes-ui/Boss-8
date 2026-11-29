package com.example.bossmod.entity;

import com.example.bossmod.registry.ModEntities;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.ai.goal.RevengeGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.entity.boss.ServerBossBar;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class BossOscuridadEntity extends HostileEntity {

    // Fases de vida solicitadas: Fase 1 (3000), Fase 2 (7000), Fase 3 (18000)
    public static final double VIDA_FASE_1 = 3000.0;
    public static final double VIDA_FASE_2 = 7000.0;
    public static final double VIDA_FASE_3 = 18000.0;

    private static final double VELOCIDAD       = 0.31;
    // Ataques 3 veces más fuertes que los valores base anteriores
    private static final float  DANO_TAJO       = 48f;
    private static final float  DANO_GOLPE      = 72f;
    private static final float  DANO_ONDA       = 42f;
    private static final float  DANO_GIRO       = 30f;

    // Distancias solicitadas: hasta 50 bloques de radio cerca, hasta 300 bloques a distancia
    private static final double ALCANCE_CERCA   = 50.0;
    private static final double LARGO_ONDA      = 300.0;
    private static final float  MULT_FASE_2     = 1.25f;
    private static final float  MULT_FASE_3     = 1.55f;

    private static final TrackedData<Integer> ESTADO_ATAQUE =
            DataTracker.registerData(BossOscuridadEntity.class, TrackedDataHandlerRegistry.INTEGER);
    private static final TrackedData<Integer> FASE_ACTUAL =
            DataTracker.registerData(BossOscuridadEntity.class, TrackedDataHandlerRegistry.INTEGER);
    private static final TrackedData<Boolean> CANSADO_ESBIRROS =
            DataTracker.registerData(BossOscuridadEntity.class, TrackedDataHandlerRegistry.BOOLEAN);

    public enum Ataque {
        NINGUNO(0, 0), TAJO(1, 20), GOLPE(2, 30), ONDA(3, 26), GIRO(4, 28);

        public final int id;
        public final int duracion;

        Ataque(int id, int duracion) {
            this.id = id;
            this.duracion = duracion;
        }

        public static Ataque porId(int id) {
            for (Ataque a : values()) if (a.id == id) return a;
            return NINGUNO;
        }
    }

    private final ServerBossBar bossBar = new ServerBossBar(
            Text.literal("Boss de la Oscuridad - Fase 1"), BossBar.Color.PURPLE, BossBar.Style.NOTCHED_10);

    private Ataque ataque = Ataque.NINGUNO;
    private int ticksAtaque = 0;
    private int cooldown = 32;
    private int cooldownInvocacion = 260;
    private int faseInterna = 1;
    private boolean fase2Iniciada = false;
    private boolean fase3Iniciada = false;
    private boolean cansadoPorEsbirros = false;
    private final List<UUID> esbirrosVivos = new ArrayList<>();
    private Vec3d caraAlObjetivo = new Vec3d(0, 0, 1);

    private int ultimoEstadoCliente = 0;
    private int ticksAnimacionCliente = 0;

    public BossOscuridadEntity(EntityType<? extends HostileEntity> entityType, World world) {
        super(entityType, world);
        this.experiencePoints = 2500;
        this.setPersistent();
    }

    public static DefaultAttributeContainer.Builder createBossAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.MAX_HEALTH, VIDA_FASE_1)
                .add(EntityAttributes.MOVEMENT_SPEED, VELOCIDAD)
                .add(EntityAttributes.ATTACK_DAMAGE, DANO_TAJO)
                .add(EntityAttributes.FOLLOW_RANGE, 300.0)
                .add(EntityAttributes.KNOCKBACK_RESISTANCE, 1.0)
                .add(EntityAttributes.ARMOR, 14.0)
                .add(EntityAttributes.STEP_HEIGHT, 3.0);
    }

    @Override
    protected void initGoals() {
        this.targetSelector.add(1, new RevengeGoal(this, PlayerEntity.class));
        this.targetSelector.add(2, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        super.initDataTracker(builder);
        builder.add(ESTADO_ATAQUE, 0);
        builder.add(FASE_ACTUAL, 1);
        builder.add(CANSADO_ESBIRROS, false);
    }

    public int getEstadoAtaque() {
        return this.dataTracker.get(ESTADO_ATAQUE);
    }

    public int getFaseActual() {
        return this.dataTracker.get(FASE_ACTUAL);
    }

    public boolean isCansadoPorEsbirros() {
        return this.dataTracker.get(CANSADO_ESBIRROS);
    }

    public Ataque getAtaqueActual() {
        return Ataque.porId(getEstadoAtaque());
    }

    public int getTicksAnimacion() {
        return ticksAnimacionCliente;
    }

    @Override
    public void tick() {
        super.tick();

        if (this.getWorld().isClient) {
            int estado = getEstadoAtaque();
            if (estado != ultimoEstadoCliente) {
                ultimoEstadoCliente = estado;
                ticksAnimacionCliente = 0;
            } else {
                ticksAnimacionCliente++;
            }
            return;
        }

        if (this.getWorld() instanceof ServerWorld world) {
            logicaServidor(world);
            bossBar.setPercent(Math.max(0.0f, Math.min(1.0f, this.getHealth() / this.getMaxHealth())));
        }
    }

    private void verificarFases(ServerWorld world) {
        if (faseInterna == 1 && this.getHealth() <= 1.0f && !fase2Iniciada) {
            fase2Iniciada = true;
            faseInterna = 2;
            this.dataTracker.set(FASE_ACTUAL, 2);
            var maxHp = this.getAttributeInstance(EntityAttributes.MAX_HEALTH);
            if (maxHp != null) maxHp.setBaseValue(VIDA_FASE_2);
            this.setHealth((float) VIDA_FASE_2);
            this.bossBar.setName(Text.literal("Boss de la Oscuridad - Fase 2"));
            this.bossBar.setColor(BossBar.Color.PINK);
            sonido(world, SoundEvents.ENTITY_WITHER_SPAWN, 2.0f, 0.65f);
            world.spawnParticles(ParticleTypes.SOUL_FIRE_FLAME, getX(), getY() + 4.0, getZ(), 220, 6.0, 6.0, 6.0, 0.15);
        } else if (faseInterna == 2 && this.getHealth() <= 1.0f && !fase3Iniciada) {
            fase3Iniciada = true;
            faseInterna = 3;
            this.dataTracker.set(FASE_ACTUAL, 3);
            var maxHp = this.getAttributeInstance(EntityAttributes.MAX_HEALTH);
            if (maxHp != null) maxHp.setBaseValue(VIDA_FASE_3);
            this.setHealth((float) VIDA_FASE_3);
            var vel = this.getAttributeInstance(EntityAttributes.MOVEMENT_SPEED);
            if (vel != null) vel.setBaseValue(VELOCIDAD * 1.25);
            this.bossBar.setName(Text.literal("Boss de la Oscuridad - Fase 3"));
            this.bossBar.setColor(BossBar.Color.RED);
            sonido(world, SoundEvents.ENTITY_WITHER_SPAWN, 2.5f, 0.5f);
            world.spawnParticles(ParticleTypes.DRAGON_BREATH, getX(), getY() + 5.0, getZ(), 320, 8.0, 7.0, 8.0, 0.2);
        }
    }

    private void actualizarEstadoEsbirros(ServerWorld world) {
        esbirrosVivos.removeIf(uuid -> {
            var ent = world.getEntity(uuid);
            return ent == null || !ent.isAlive();
        });

        if (cansadoPorEsbirros) {
            this.getNavigation().stop();
            this.setVelocity(0, this.getVelocity().y, 0);
            if (this.age % 6 == 0) {
                world.spawnParticles(ParticleTypes.SMOKE, getX(), getY() + 3.0, getZ(), 14, 2.5, 2.5, 2.5, 0.04);
            }
            if (esbirrosVivos.isEmpty()) {
                cansadoPorEsbirros = false;
                this.dataTracker.set(CANSADO_ESBIRROS, false);
                cooldown = 18;
            }
        }
    }

    private void spawnearOleadaEsqueletos(ServerWorld world) {
        // 30 de cada tipo de esqueleto = 90 esqueletos por oleada
        for (int i = 0; i < 30; i++) {
            invocarEsbirro(world, ModEntities.ESQUELETO_FANTASMA);
            invocarEsbirro(world, ModEntities.CONSUMED_SKELETON);
            invocarEsbirro(world, ModEntities.DARK_SKELETON);
        }
        cansadoPorEsbirros = true;
        this.dataTracker.set(CANSADO_ESBIRROS, true);
        ataque = Ataque.NINGUNO;
        this.dataTracker.set(ESTADO_ATAQUE, 0);
        sonido(world, SoundEvents.ENTITY_WARDEN_ROAR, 2.0f, 0.55f);
    }

    private void invocarEsbirro(ServerWorld world, EntityType<? extends HostileEntity> tipo) {
        HostileEntity mob = tipo.create(world, SpawnReason.MOB_SUMMONED);
        if (mob != null) {
            double ang = this.random.nextDouble() * Math.PI * 2.0;
            double rad = 4.0 + this.random.nextDouble() * 14.0;
            mob.refreshPositionAfterTeleport(
                this.getX() + Math.cos(ang) * rad,
                this.getY(),
                this.getZ() + Math.sin(ang) * rad
            );
            if (this.getTarget() instanceof PlayerEntity player) {
                mob.setTarget(player);
            }
            world.spawnEntity(mob);
            esbirrosVivos.add(mob.getUuid());
        }
    }

    private void logicaServidor(ServerWorld world) {
        verificarFases(world);
        actualizarEstadoEsbirros(world);

        if (cansadoPorEsbirros) {
            return;
        }

        if (cooldownInvocacion > 0) {
            cooldownInvocacion--;
        } else {
            cooldownInvocacion = 340;
            spawnearOleadaEsqueletos(world);
            return;
        }

        LivingEntity objetivo = this.getTarget();
        if (objetivo == null || !objetivo.isAlive()) {
            if (ataque != Ataque.NINGUNO) terminarAtaque(false);
            return;
        }

        this.getLookControl().lookAt(objetivo, 45.0f, 45.0f);

        if (ataque == Ataque.NINGUNO) {
            double dist = Math.sqrt(this.squaredDistanceTo(objetivo));
            if (cooldown > 0) cooldown--;

            if (dist > 14.0) {
                this.getNavigation().startMovingTo(objetivo, 1.35);
            } else {
                this.getNavigation().stop();
            }

            if (cooldown <= 0) {
                Ataque elegido = elegirAtaque(dist);
                if (elegido != null) {
                    empezarAtaque(world, elegido, objetivo);
                } else {
                    cooldown = 8;
                }
            }
            return;
        }

        this.getNavigation().stop();
        ticksAtaque++;

        switch (ataque) {
            case TAJO  -> ejecutarTajo(world, objetivo);
            case GOLPE -> ejecutarGolpe(world, objetivo);
            case ONDA  -> ejecutarOnda(world, objetivo);
            case GIRO  -> ejecutarGiro(world);
            default    -> { }
        }

        if (ticksAtaque >= ataque.duracion) {
            terminarAtaque(true);
        }
    }

    private Ataque elegirAtaque(double dist) {
        if (dist > ALCANCE_CERCA) return Ataque.ONDA;
        if (faseInterna >= 2 && this.random.nextInt(4) == 0) return Ataque.GIRO;
        if (dist > 28.0 && this.random.nextInt(3) == 0) return Ataque.ONDA;
        return this.random.nextInt(100) < 55 ? Ataque.TAJO : Ataque.GOLPE;
    }

    private void empezarAtaque(ServerWorld world, Ataque nuevo, LivingEntity objetivo) {
        this.ataque = nuevo;
        this.ticksAtaque = 0;
        this.dataTracker.set(ESTADO_ATAQUE, nuevo.id);
        actualizarCara(objetivo);
        sonido(world, SoundEvents.ENTITY_WARDEN_ROAR, 1.5f, 0.7f);
    }

    private void terminarAtaque(boolean conCooldown) {
        this.ataque = Ataque.NINGUNO;
        this.ticksAtaque = 0;
        this.dataTracker.set(ESTADO_ATAQUE, 0);
        int baseCd = faseInterna == 3 ? 12 : (faseInterna == 2 ? 18 : 24);
        this.cooldown = conCooldown ? baseCd : 20;
    }

    private void ejecutarTajo(ServerWorld world, LivingEntity objetivo) {
        if (ticksAtaque < 12) {
            particulasCarga(world);
        } else if (ticksAtaque == 12) {
            actualizarCara(objetivo);
            golpearArea(world, ALCANCE_CERCA, 110, DANO_TAJO, 2.4, 0.65, true);
            particulasArco(world, ALCANCE_CERCA, 110);
            sonido(world, SoundEvents.ENTITY_IRON_GOLEM_ATTACK, 2.0f, 0.5f);
        }
    }

    private void ejecutarGolpe(ServerWorld world, LivingEntity objetivo) {
        if (ticksAtaque < 18) {
            particulasCarga(world);
        } else if (ticksAtaque == 18) {
            actualizarCara(objetivo);
            golpearArea(world, ALCANCE_CERCA, 180, DANO_GOLPE, 3.0, 1.1, true);
            sonido(world, SoundEvents.ENTITY_WARDEN_ATTACK_IMPACT, 2.5f, 0.45f);
            for (double r = 6.0; r <= ALCANCE_CERCA; r += 8.0) {
                anillo(world, r);
            }
        } else {
            double radio = 4.0 + (ticksAtaque - 18) * 4.0;
            if (radio <= ALCANCE_CERCA) anillo(world, radio);
        }
    }

    private void ejecutarOnda(ServerWorld world, LivingEntity objetivo) {
        if (ticksAtaque < 14) {
            particulasCarga(world);
        } else if (ticksAtaque == 14) {
            actualizarCara(objetivo);
            Vec3d base = new Vec3d(this.getX(), this.getY() + 2.5, this.getZ());
            Set<LivingEntity> golpeados = new HashSet<>();

            for (int i = 3; i <= (int) LARGO_ONDA; i += 2) {
                Vec3d p = base.add(caraAlObjetivo.multiply(i));
                if (i % 6 == 0) {
                    world.spawnParticles(ParticleTypes.SQUID_INK, p.x, p.y + 1.0, p.z, 10, 1.2, 1.2, 1.2, 0.05);
                    world.spawnParticles(ParticleTypes.SOUL_FIRE_FLAME, p.x, p.y + 1.2, p.z, 8, 1.0, 1.2, 1.0, 0.08);
                }

                Box caja = new Box(p.x - 2.5, p.y - 2.0, p.z - 2.5, p.x + 2.5, p.y + 5.0, p.z + 2.5);
                for (LivingEntity e : world.getEntitiesByClass(LivingEntity.class, caja, this::esVictima)) {
                    if (!golpeados.add(e)) continue;
                    if (e.damage(world, this.getDamageSources().mobAttack(this), DANO_ONDA * multiplicador())) {
                        e.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, 160, 1));
                        e.takeKnockback(1.8, this.getX() - e.getX(), this.getZ() - e.getZ());
                    }
                }
            }
            sonido(world, SoundEvents.ENTITY_WARDEN_SONIC_BOOM, 2.5f, 0.65f);
        }
    }

    private void ejecutarGiro(ServerWorld world) {
        if (ticksAtaque < 10) {
            particulasCarga(world);
        } else if (ticksAtaque == 10 || ticksAtaque == 16 || ticksAtaque == 22) {
            golpearArea(world, ALCANCE_CERCA, 180, DANO_GIRO, 2.2, 0.55, true);
            anillo(world, ALCANCE_CERCA * 0.35);
            anillo(world, ALCANCE_CERCA * 0.7);
            anillo(world, ALCANCE_CERCA);
            sonido(world, SoundEvents.ENTITY_PLAYER_ATTACK_SWEEP, 2.5f, 0.4f);
        }
    }

    private float multiplicador() {
        return switch (faseInterna) {
            case 2 -> MULT_FASE_2;
            case 3 -> MULT_FASE_3;
            default -> 1.0f;
        };
    }

    private boolean esVictima(LivingEntity e) {
        return e != this && e.isAlive() && !(e instanceof BossOscuridadEntity);
    }

    private void actualizarCara(LivingEntity objetivo) {
        double dx = objetivo.getX() - this.getX();
        double dz = objetivo.getZ() - this.getZ();
        Vec3d plano = new Vec3d(dx, 0, dz);
        if (plano.lengthSquared() > 1.0E-4) {
            this.caraAlObjetivo = plano.normalize();
        }
    }

    private void golpearArea(ServerWorld world, double alcance, double anguloMedio,
                             float dano, double empuje, double empujeArriba, boolean oscuridad) {
        double cosMin = Math.cos(Math.toRadians(anguloMedio));
        Box caja = this.getBoundingBox().expand(alcance, 12.0, alcance);

        for (LivingEntity e : world.getEntitiesByClass(LivingEntity.class, caja, this::esVictima)) {
            double dx = e.getX() - this.getX();
            double dz = e.getZ() - this.getZ();
            double d = Math.sqrt(dx * dx + dz * dz);
            if (d > alcance) continue;

            if (anguloMedio < 180 && d > 0.001) {
                double dot = (dx / d) * caraAlObjetivo.x + (dz / d) * caraAlObjetivo.z;
                if (dot < cosMin) continue;
            }

            if (e.damage(world, this.getDamageSources().mobAttack(this), dano * multiplicador())) {
                e.takeKnockback(empuje, this.getX() - e.getX(), this.getZ() - e.getZ());
                if (empujeArriba > 0) {
                    e.setVelocity(e.getVelocity().add(0, empujeArriba, 0));
                    e.velocityModified = true;
                }
                if (oscuridad) {
                    e.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, 120, 0));
                }
            }
        }
    }

    private void particulasCarga(ServerWorld world) {
        world.spawnParticles(ParticleTypes.PORTAL,
                getX(), getY() + getHeight() * 0.45, getZ(), 22, 3.5, 4.5, 3.5, 0.35);
        world.spawnParticles(ParticleTypes.SOUL_FIRE_FLAME,
                getX(), getY() + 2.5, getZ(), 10, 2.5, 2.0, 2.5, 0.08);
    }

    private void particulasArco(ServerWorld world, double alcance, double anguloMedio) {
        for (double ang = -anguloMedio; ang <= anguloMedio; ang += 12) {
            Vec3d dir = rotarY(caraAlObjetivo, ang);
            for (double r = 6; r <= alcance; r += 8) {
                world.spawnParticles(ParticleTypes.SWEEP_ATTACK,
                        getX() + dir.x * r, getY() + 2.5, getZ() + dir.z * r, 2, 0.4, 0.4, 0.4, 0.0);
                world.spawnParticles(ParticleTypes.SQUID_INK,
                        getX() + dir.x * r, getY() + 1.5, getZ() + dir.z * r, 5, 0.6, 0.6, 0.6, 0.04);
            }
        }
    }

    private void anillo(ServerWorld world, double radio) {
        int paso = radio > 25 ? 20 : 12;
        for (int ang = 0; ang < 360; ang += paso) {
            double rad = Math.toRadians(ang);
            world.spawnParticles(ParticleTypes.SQUID_INK,
                    getX() + Math.cos(rad) * radio, getY() + 0.4, getZ() + Math.sin(rad) * radio,
                    3, 0.3, 0.3, 0.3, 0.03);
            world.spawnParticles(ParticleTypes.REVERSE_PORTAL,
                    getX() + Math.cos(rad) * radio, getY() + 1.2, getZ() + Math.sin(rad) * radio,
                    2, 0.3, 0.5, 0.3, 0.06);
        }
    }

    private static Vec3d rotarY(Vec3d v, double grados) {
        double rad = Math.toRadians(grados);
        double cos = Math.cos(rad), sin = Math.sin(rad);
        return new Vec3d(v.x * cos - v.z * sin, 0, v.x * sin + v.z * cos);
    }

    private void sonido(ServerWorld world, SoundEvent sonido, float volumen, float tono) {
        world.playSound(null, getX(), getY(), getZ(), sonido, SoundCategory.HOSTILE, volumen, tono);
    }

    @Override
    public void setCustomName(Text name) {
        super.setCustomName(name);
        this.bossBar.setName(this.getDisplayName());
    }

    @Override
    public void onStartedTrackingBy(ServerPlayerEntity player) {
        super.onStartedTrackingBy(player);
        this.bossBar.addPlayer(player);
    }

    @Override
    public void onStoppedTrackingBy(ServerPlayerEntity player) {
        super.onStoppedTrackingBy(player);
        this.bossBar.removePlayer(player);
    }

    @Override
    public void remove(RemovalReason reason) {
        this.bossBar.clearPlayers();
        super.remove(reason);
    }

    @Override
    public boolean canImmediatelyDespawn(double distanceSquared) {
        return false;
    }

    @Override
    public boolean isFireImmune() {
        return true;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.ENTITY_WARDEN_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_WARDEN_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ENTITY_WARDEN_DEATH;
    }
}

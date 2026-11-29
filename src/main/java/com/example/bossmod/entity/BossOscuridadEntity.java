package com.example.bossmod.entity; // TODO: cambia al package real de tu mod

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.ai.goal.RevengeGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.entity.boss.ServerBossBar;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.damage.DamageSource;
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

import java.util.HashSet;
import java.util.Set;

/**
 * Boss Oscuridad (espada gigante) - Minecraft 1.21.4, Fabric, mappings Yarn.
 *
 * Ataques:
 *  - TAJO  : corte horizontal en arco frontal (rápido, alcance largo).
 *  - GOLPE : espadazo vertical con onda expansiva 360° y empujón hacia arriba.
 *  - ONDA  : onda oscura a distancia en línea recta (da efecto Oscuridad).
 *  - GIRO  : giro con la espada, 3 pulsos de daño 360° (solo en fase 2).
 *
 * Fase 2 (menos del 50% de vida): más rápido, más daño, ataques con menos espera.
 *
 * Para el renderer/animación de Blockbench usa getEstadoAtaque() y getTicksAnimacion().
 */
public class BossOscuridadEntity extends HostileEntity {

    // ====================== AJUSTES (cámbialos a tu gusto) ======================
    // Recuerda: 2 de daño = 1 corazón.
    private static final double VIDA            = 600.0;
    private static final double VELOCIDAD       = 0.26;
    private static final float  DANO_TAJO       = 16f;   // 8 corazones
    private static final float  DANO_GOLPE      = 24f;   // 12 corazones
    private static final float  DANO_ONDA       = 14f;   // 7 corazones
    private static final float  DANO_GIRO       = 10f;   // 5 corazones por pulso
    private static final double ALCANCE_TAJO    = 10.0;
    private static final double ALCANCE_GOLPE   = 11.0;
    private static final double ALCANCE_GIRO    = 12.0;
    private static final double LARGO_ONDA      = 30.0;
    private static final float  MULT_FASE_2     = 1.35f;
    // ============================================================================

    private static final TrackedData<Integer> ESTADO_ATAQUE =
            DataTracker.registerData(BossOscuridadEntity.class, TrackedDataHandlerRegistry.INTEGER);

    public enum Ataque {
        NINGUNO(0, 0), TAJO(1, 28), GOLPE(2, 42), ONDA(3, 36), GIRO(4, 40);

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
            this.getDisplayName(), BossBar.Color.PURPLE, BossBar.Style.NOTCHED_10);

    private Ataque ataque = Ataque.NINGUNO;
    private int ticksAtaque = 0;
    private int cooldown = 60;
    private boolean enfurecido = false;
    private Vec3d caraAlObjetivo = new Vec3d(0, 0, 1);

    // Solo cliente: para animar
    private int ultimoEstadoCliente = 0;
    private int ticksAnimacionCliente = 0;

    public BossOscuridadEntity(EntityType<? extends HostileEntity> entityType, World world) {
        super(entityType, world);
        this.experiencePoints = 500;
        this.setPersistent();
    }

    public static DefaultAttributeContainer.Builder createBossAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.MAX_HEALTH, VIDA)
                .add(EntityAttributes.MOVEMENT_SPEED, VELOCIDAD)
                .add(EntityAttributes.ATTACK_DAMAGE, 16.0)
                .add(EntityAttributes.FOLLOW_RANGE, 64.0)
                .add(EntityAttributes.KNOCKBACK_RESISTANCE, 1.0)
                .add(EntityAttributes.ARMOR, 10.0)
                .add(EntityAttributes.STEP_HEIGHT, 2.0);
    }

    @Override
    protected void initGoals() {
        this.targetSelector.add(1, new RevengeGoal(this));
        this.targetSelector.add(2, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        super.initDataTracker(builder);
        builder.add(ESTADO_ATAQUE, 0);
    }

    // ============================= Getters para el renderer =============================

    /** 0 = nada, 1 = tajo, 2 = golpe, 3 = onda, 4 = giro. */
    public int getEstadoAtaque() {
        return this.dataTracker.get(ESTADO_ATAQUE);
    }

    public Ataque getAtaqueActual() {
        return Ataque.porId(getEstadoAtaque());
    }

    /** Ticks transcurridos desde que empezó el ataque actual (válido en el cliente). */
    public int getTicksAnimacion() {
        return ticksAnimacionCliente;
    }

    // ================================== Lógica principal ==================================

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
            bossBar.setPercent(this.getHealth() / this.getMaxHealth());
        }
    }

    private void logicaServidor(ServerWorld world) {
        if (!enfurecido && this.getHealth() < this.getMaxHealth() * 0.5f) {
            enfurecer(world);
        }

        LivingEntity objetivo = this.getTarget();
        if (objetivo == null || !objetivo.isAlive()) {
            if (ataque != Ataque.NINGUNO) terminarAtaque(false);
            return;
        }

        this.getLookControl().lookAt(objetivo, 30.0f, 30.0f);

        // --- Sin ataque: perseguir y elegir el siguiente ---
        if (ataque == Ataque.NINGUNO) {
            double dist = Math.sqrt(this.squaredDistanceTo(objetivo));
            if (cooldown > 0) cooldown--;

            if (dist > ALCANCE_TAJO * 0.7) {
                this.getNavigation().startMovingTo(objetivo, enfurecido ? 1.25 : 1.0);
            } else {
                this.getNavigation().stop();
            }

            if (cooldown <= 0) {
                Ataque elegido = elegirAtaque(dist);
                if (elegido != null) {
                    empezarAtaque(world, elegido, objetivo);
                } else {
                    cooldown = 10; // sigue persiguiendo un poco más
                }
            }
            return;
        }

        // --- Atacando: se queda quieto y ejecuta el ataque ---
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
        if (enfurecido && this.random.nextInt(4) == 0 && dist < ALCANCE_GIRO) return Ataque.GIRO;
        if (dist > 16.0) return Ataque.ONDA;
        if (dist > 10.0) return this.random.nextInt(3) == 0 ? Ataque.ONDA : null;
        return this.random.nextInt(100) < 55 ? Ataque.TAJO : Ataque.GOLPE;
    }

    private void empezarAtaque(ServerWorld world, Ataque nuevo, LivingEntity objetivo) {
        this.ataque = nuevo;
        this.ticksAtaque = 0;
        this.dataTracker.set(ESTADO_ATAQUE, nuevo.id);
        actualizarCara(objetivo);
        sonido(world, SoundEvents.ENTITY_WARDEN_ROAR, 1.2f, 0.7f);
    }

    private void terminarAtaque(boolean conCooldown) {
        this.ataque = Ataque.NINGUNO;
        this.ticksAtaque = 0;
        this.dataTracker.set(ESTADO_ATAQUE, 0);
        this.cooldown = conCooldown ? (enfurecido ? 20 : 45 + this.random.nextInt(20)) : 30;
    }

    private void enfurecer(ServerWorld world) {
        this.enfurecido = true;
        var vel = this.getAttributeInstance(EntityAttributes.MOVEMENT_SPEED);
        if (vel != null) vel.setBaseValue(VELOCIDAD * 1.25);
        this.bossBar.setColor(BossBar.Color.RED);
        sonido(world, SoundEvents.ENTITY_WITHER_SPAWN, 1.5f, 0.6f);
        world.spawnParticles(ParticleTypes.SQUID_INK,
                getX(), getY() + getHeight() * 0.5, getZ(), 120, 3.0, 4.0, 3.0, 0.1);
    }

    // ===================================== Ataques =====================================

    /** TAJO: corte horizontal. Golpea en el tick 18. */
    private void ejecutarTajo(ServerWorld world, LivingEntity objetivo) {
        if (ticksAtaque < 18) {
            particulasCarga(world);
        } else if (ticksAtaque == 18) {
            actualizarCara(objetivo);
            golpearArea(world, ALCANCE_TAJO, 80, DANO_TAJO, 1.6, 0.35, false);
            particulasArco(world, ALCANCE_TAJO, 80);
            sonido(world, SoundEvents.ENTITY_IRON_GOLEM_ATTACK, 1.5f, 0.5f);
        }
    }

    /** GOLPE: espadazo vertical con onda expansiva. Golpea en el tick 26. */
    private void ejecutarGolpe(ServerWorld world, LivingEntity objetivo) {
        if (ticksAtaque < 26) {
            particulasCarga(world);
        } else if (ticksAtaque == 26) {
            golpearArea(world, ALCANCE_GOLPE, 180, DANO_GOLPE, 2.0, 0.7, false);
            sonido(world, SoundEvents.ENTITY_WARDEN_ATTACK_IMPACT, 2.0f, 0.5f);
            world.spawnParticles(ParticleTypes.EXPLOSION,
                    getX() + caraAlObjetivo.x * 4, getY() + 0.3, getZ() + caraAlObjetivo.z * 4,
                    6, 1.5, 0.2, 1.5, 0.0);
        } else {
            // anillo que se expande
            double radio = 1.0 + (ticksAtaque - 26) * 0.9;
            if (radio <= ALCANCE_GOLPE) anillo(world, radio);
        }
    }

    /** ONDA: línea de oscuridad hacia el objetivo. Se lanza en el tick 22. */
    private void ejecutarOnda(ServerWorld world, LivingEntity objetivo) {
        if (ticksAtaque < 22) {
            particulasCarga(world);
        } else if (ticksAtaque == 22) {
            actualizarCara(objetivo);
            Vec3d base = this.getPos().add(0, 1.2, 0);
            Set<LivingEntity> golpeados = new HashSet<>();

            for (int i = 2; i <= (int) LARGO_ONDA; i++) {
                Vec3d p = base.add(caraAlObjetivo.multiply(i));
                world.spawnParticles(ParticleTypes.SQUID_INK, p.x, p.y + 0.5, p.z, 6, 0.5, 0.5, 0.5, 0.02);
                world.spawnParticles(ParticleTypes.PORTAL, p.x, p.y + 0.8, p.z, 8, 0.6, 0.8, 0.6, 0.4);

                Box caja = new Box(p.x - 1.3, p.y - 1.0, p.z - 1.3, p.x + 1.3, p.y + 3.0, p.z + 1.3);
                for (LivingEntity e : world.getEntitiesByClass(LivingEntity.class, caja, this::esVictima)) {
                    if (!golpeados.add(e)) continue;
                    if (e.damage(world, this.getDamageSources().mobAttack(this), DANO_ONDA * multiplicador())) {
                        e.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, 120, 0));
                        e.takeKnockback(1.0, this.getX() - e.getX(), this.getZ() - e.getZ());
                    }
                }
            }
            sonido(world, SoundEvents.ENTITY_WARDEN_SONIC_BOOM, 2.0f, 0.7f);
        }
    }

    /** GIRO (fase 2): 3 pulsos 360° en los ticks 14, 20 y 26. */
    private void ejecutarGiro(ServerWorld world) {
        if (ticksAtaque < 14) {
            particulasCarga(world);
        } else if (ticksAtaque == 14 || ticksAtaque == 20 || ticksAtaque == 26) {
            golpearArea(world, ALCANCE_GIRO, 180, DANO_GIRO, 1.4, 0.3, false);
            anillo(world, ALCANCE_GIRO * 0.5);
            anillo(world, ALCANCE_GIRO);
            sonido(world, SoundEvents.ENTITY_PLAYER_ATTACK_SWEEP, 2.0f, 0.4f);
        }
    }

    // ===================================== Utilidades =====================================

    private float multiplicador() {
        return enfurecido ? MULT_FASE_2 : 1.0f;
    }

    private boolean esVictima(LivingEntity e) {
        return e != this && e.isAlive() && !(e instanceof BossOscuridadEntity);
    }

    private void actualizarCara(LivingEntity objetivo) {
        Vec3d d = objetivo.getPos().subtract(this.getPos());
        Vec3d plano = new Vec3d(d.x, 0, d.z);
        if (plano.lengthSquared() > 1.0E-4) {
            this.caraAlObjetivo = plano.normalize();
        }
    }

    /**
     * Daña a todos los seres vivos dentro del alcance horizontal.
     * anguloMedio: 180 = círculo completo; menos = arco frontal (80 -> arco de 160°).
     */
    private void golpearArea(ServerWorld world, double alcance, double anguloMedio,
                             float dano, double empuje, double empujeArriba, boolean oscuridad) {
        double cosMin = Math.cos(Math.toRadians(anguloMedio));
        Box caja = this.getBoundingBox().expand(alcance, 4.0, alcance);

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
                    e.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, 100, 0));
                }
            }
        }
    }

    private void particulasCarga(ServerWorld world) {
        world.spawnParticles(ParticleTypes.PORTAL,
                getX(), getY() + getHeight() * 0.5, getZ(), 8, 1.8, 2.5, 1.8, 0.3);
        if (ticksAtaque % 4 == 0) {
            world.spawnParticles(ParticleTypes.SQUID_INK,
                    getX(), getY() + 1.0, getZ(), 5, 1.2, 0.3, 1.2, 0.02);
        }
    }

    private void particulasArco(ServerWorld world, double alcance, double anguloMedio) {
        for (double ang = -anguloMedio; ang <= anguloMedio; ang += 10) {
            Vec3d dir = rotarY(caraAlObjetivo, ang);
            for (double r = 3; r <= alcance; r += 3) {
                world.spawnParticles(ParticleTypes.SWEEP_ATTACK,
                        getX() + dir.x * r, getY() + 1.5, getZ() + dir.z * r, 1, 0, 0, 0, 0);
                world.spawnParticles(ParticleTypes.SQUID_INK,
                        getX() + dir.x * r, getY() + 1.0, getZ() + dir.z * r, 3, 0.2, 0.2, 0.2, 0.02);
            }
        }
    }

    private void anillo(ServerWorld world, double radio) {
        for (int ang = 0; ang < 360; ang += 15) {
            double rad = Math.toRadians(ang);
            world.spawnParticles(ParticleTypes.SQUID_INK,
                    getX() + Math.cos(rad) * radio, getY() + 0.2, getZ() + Math.sin(rad) * radio,
                    2, 0.1, 0.1, 0.1, 0.02);
            world.spawnParticles(ParticleTypes.REVERSE_PORTAL,
                    getX() + Math.cos(rad) * radio, getY() + 0.4, getZ() + Math.sin(rad) * radio,
                    1, 0.1, 0.2, 0.1, 0.05);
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

    // ================================== Barra de jefe ==================================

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

    // ================================ Comportamiento general ================================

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

/*
 * ======================= REGISTRO (ponlo en tu clase de entidades) =======================
 *
 * public static final Identifier ID_BOSS = Identifier.of("tumod", "boss_oscuridad");
 * public static final EntityType<BossOscuridadEntity> BOSS_OSCURIDAD = Registry.register(
 *         Registries.ENTITY_TYPE, ID_BOSS,
 *         EntityType.Builder.create(BossOscuridadEntity::new, SpawnGroup.MONSTER)
 *                 .dimensions(3.0f, 9.0f)   // ajusta al tamaño con el que escales el modelo
 *                 .maxTrackingRange(16)
 *                 .build(RegistryKey.of(RegistryKeys.ENTITY_TYPE, ID_BOSS)));
 *
 * // En onInitialize():
 * FabricDefaultAttributeRegistry.register(BOSS_OSCURIDAD, BossOscuridadEntity.createBossAttributes());
 *
 * // Y en el cliente registra tu renderer con el modelo boss_oscuridad.
 */

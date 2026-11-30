package com.example.bossmod.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.entity.ai.goal.RevengeGoal;
import net.minecraft.entity.ai.goal.SwimGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class MiniBossOscuroEntity extends HostileEntity {
    private static final float DANO_GOLPE = 24.0f;
    private static final float DANO_SONICO = 18.0f;
    private static final double ALCANCE_SONICO = 24.0;

    private int cooldownSonico = 90;
    private int ticksRugido = 0;

    public MiniBossOscuroEntity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
        this.experiencePoints = 180;
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
            .add(EntityAttributes.MAX_HEALTH, 500.0)
            .add(EntityAttributes.MOVEMENT_SPEED, 0.36)
            .add(EntityAttributes.ATTACK_DAMAGE, DANO_GOLPE)
            .add(EntityAttributes.FOLLOW_RANGE, 48.0)
            .add(EntityAttributes.KNOCKBACK_RESISTANCE, 0.95)
            .add(EntityAttributes.ARMOR, 10.0)
            .add(EntityAttributes.STEP_HEIGHT, 1.5);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.55, false));
        this.goalSelector.add(2, new LookAtEntityGoal(this, PlayerEntity.class, 36.0f));
        this.targetSelector.add(1, new RevengeGoal(this, PlayerEntity.class));
        this.targetSelector.add(2, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    @Override
    public boolean canTarget(LivingEntity target) {
        return target instanceof PlayerEntity && super.canTarget(target);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient || !(this.getWorld() instanceof ServerWorld world)) return;

        LivingEntity target = this.getTarget();
        if (!(target instanceof PlayerEntity player) || !player.isAlive()) return;

        if (ticksRugido > 0) {
            ticksRugido--;
            this.getNavigation().stop();
            world.spawnParticles(ParticleTypes.SONIC_BOOM, this.getX(), this.getY() + 1.6, this.getZ(), 2, 0.3, 0.3, 0.3, 0.0);
            if (ticksRugido == 0) {
                dispararOndaSonica(world, player);
            }
            return;
        }

        if (cooldownSonico > 0) {
            cooldownSonico--;
        } else if (this.squaredDistanceTo(player) > 36.0 && this.canSee(player)) {
            ticksRugido = 16;
            cooldownSonico = 110;
            world.playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.ENTITY_WARDEN_ROAR, SoundCategory.HOSTILE, 1.8f, 0.8f);
        }
    }

    private void dispararOndaSonica(ServerWorld world, PlayerEntity target) {
        Vec3d inicio = new Vec3d(this.getX(), this.getEyeY(), this.getZ());
        Vec3d destino = new Vec3d(target.getX(), target.getY() + target.getStandingEyeHeight() * 0.5, target.getZ());
        Vec3d delta = destino.subtract(inicio);
        double distancia = Math.min(ALCANCE_SONICO, delta.length());
        if (distancia <= 0.1) return;

        Vec3d dir = delta.normalize();
        for (int i = 1; i <= (int) distancia; i++) {
            Vec3d punto = inicio.add(dir.multiply(i));
            world.spawnParticles(ParticleTypes.SONIC_BOOM, punto.x, punto.y, punto.z, 1, 0.0, 0.0, 0.0, 0.0);

            Box caja = new Box(punto.x - 1.1, punto.y - 1.1, punto.z - 1.1, punto.x + 1.1, punto.y + 1.1, punto.z + 1.1);
            for (PlayerEntity p : world.getEntitiesByClass(PlayerEntity.class, caja, ent -> ent.isAlive())) {
                if (p.damage(world, this.getDamageSources().sonicBoom(this), DANO_SONICO)) {
                    p.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, 140, 0));
                    p.takeKnockback(1.4, this.getX() - p.getX(), this.getZ() - p.getZ());
                }
            }
        }
        world.playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.ENTITY_WARDEN_SONIC_BOOM, SoundCategory.HOSTILE, 2.0f, 0.9f);
    }

    @Override
    public boolean tryAttack(ServerWorld world, Entity target) {
        if (!(target instanceof PlayerEntity player)) {
            return false;
        }
        boolean hit = player.damage(world, this.getDamageSources().mobAttack(this), DANO_GOLPE);
        if (hit) {
            player.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, 120, 0));
            player.takeKnockback(1.5, this.getX() - player.getX(), this.getZ() - player.getZ());
            world.playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.ENTITY_WARDEN_ATTACK_IMPACT, SoundCategory.HOSTILE, 1.5f, 0.85f);
        }
        return hit;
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

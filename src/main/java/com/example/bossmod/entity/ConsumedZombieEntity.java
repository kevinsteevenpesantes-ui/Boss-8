package com.example.bossmod.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LightningEntity;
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
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;

public class ConsumedZombieEntity extends HostileEntity {
    private int ticksInvisible = 0;
    private int cooldownFase = 100;

    private boolean esperandoExplosionMuerte = false;
    private int ticksCuentaMuerte = 0;
    private double muerteX;
    private double muerteY;
    private double muerteZ;

    public ConsumedZombieEntity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
        this.experiencePoints = 25;
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
            .add(EntityAttributes.MAX_HEALTH, 50.0)
            .add(EntityAttributes.MOVEMENT_SPEED, 0.36)
            .add(EntityAttributes.ATTACK_DAMAGE, 8.5) // Espada de diamante + Filo 3
            .add(EntityAttributes.FOLLOW_RANGE, 40.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.55, false));
        this.goalSelector.add(2, new LookAtEntityGoal(this, PlayerEntity.class, 28.0f));
        this.targetSelector.add(1, new RevengeGoal(this));
        this.targetSelector.add(2, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    @Override
    public boolean isInvisible() {
        return ticksInvisible > 0 || super.isInvisible();
    }

    @Override
    public void tick() {
        if (esperandoExplosionMuerte) {
            if (this.getWorld() instanceof ServerWorld world) {
                ticksCuentaMuerte--;
                world.spawnParticles(ParticleTypes.SMOKE, muerteX, muerteY + 0.6, muerteZ, 12, 0.8, 0.8, 0.8, 0.04);
                if (ticksCuentaMuerte <= 0) {
                    LightningEntity rayo = EntityType.LIGHTNING_BOLT.create(world, net.minecraft.entity.SpawnReason.TRIGGERED);
                    if (rayo != null) {
                        rayo.refreshPositionAfterTeleport(muerteX, muerteY, muerteZ);
                        world.spawnEntity(rayo);
                    }
                    world.createExplosion(null, muerteX, muerteY, muerteZ, 6.0f, World.ExplosionSourceType.MOB);
                    super.remove(RemovalReason.KILLED);
                }
            }
            return;
        }

        super.tick();
        if (this.getWorld().isClient || !(this.getWorld() instanceof ServerWorld world)) return;

        if (ticksInvisible > 0) {
            ticksInvisible--;
            if (ticksInvisible == 0 && this.getTarget() != null) {
                this.refreshPositionAfterTeleport(
                    this.getTarget().getX() + (this.random.nextDouble() - 0.5) * 4.0,
                    this.getTarget().getY(),
                    this.getTarget().getZ() + (this.random.nextDouble() - 0.5) * 4.0
                );
                world.spawnParticles(ParticleTypes.PORTAL, this.getX(), this.getY() + 1.0, this.getZ(), 24, 0.5, 0.8, 0.5, 0.1);
            }
        } else if (cooldownFase > 0) {
            cooldownFase--;
        } else if (this.getTarget() != null) {
            ticksInvisible = 50; // 2.5 segundos desaparecido
            cooldownFase = 140;
            world.spawnParticles(ParticleTypes.PORTAL, this.getX(), this.getY() + 1.0, this.getZ(), 24, 0.5, 0.8, 0.5, 0.1);
        }
    }

    @Override
    public boolean tryAttack(ServerWorld world, Entity target) {
        boolean hit = target.damage(world, this.getDamageSources().mobAttack(this), 8.5f);
        if (hit && target instanceof LivingEntity living) {
            living.addStatusEffect(new StatusEffectInstance(StatusEffects.BLINDNESS, 100, 0));
            living.addStatusEffect(new StatusEffectInstance(StatusEffects.WITHER, 120, 1));
        }
        return hit;
    }

    @Override
    public void onDeath(DamageSource source) {
        if (this.getWorld() instanceof ServerWorld world && !esperandoExplosionMuerte) {
            esperandoExplosionMuerte = true;
            ticksCuentaMuerte = 50; // ~2.5 segundos para escapar
            muerteX = this.getX();
            muerteY = this.getY();
            muerteZ = this.getZ();
            this.setHealth(1.0f);
            world.playSound(null, muerteX, muerteY, muerteZ, SoundEvents.ENTITY_CREEPER_PRIMED, SoundCategory.HOSTILE, 2.0f, 0.7f);
            return;
        }
        super.onDeath(source);
    }
}

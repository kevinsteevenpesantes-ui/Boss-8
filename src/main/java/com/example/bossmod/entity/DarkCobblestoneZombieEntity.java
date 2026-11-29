package com.example.bossmod.entity;

import net.minecraft.entity.AreaEffectCloudEntity;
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
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;

public class DarkCobblestoneZombieEntity extends HostileEntity {
    public DarkCobblestoneZombieEntity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
        this.experiencePoints = 18;
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
            .add(EntityAttributes.MAX_HEALTH, 36.0)
            .add(EntityAttributes.MOVEMENT_SPEED, 0.39)
            .add(EntityAttributes.ATTACK_DAMAGE, 7.0) // Espada de diamante
            .add(EntityAttributes.FOLLOW_RANGE, 40.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.6, false));
        this.goalSelector.add(2, new LookAtEntityGoal(this, PlayerEntity.class, 28.0f));
        this.targetSelector.add(1, new RevengeGoal(this));
        this.targetSelector.add(2, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    @Override
    public boolean tryAttack(ServerWorld world, Entity target) {
        boolean hit = target.damage(world, this.getDamageSources().mobAttack(this), 7.0f);
        if (hit && target instanceof LivingEntity living) {
            living.addStatusEffect(new StatusEffectInstance(StatusEffects.WITHER, 100, 0));
            living.addStatusEffect(new StatusEffectInstance(StatusEffects.HUNGER, 140, 1));
            living.addStatusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 120, 0));
        }
        return hit;
    }

    @Override
    public void onDeath(DamageSource source) {
        super.onDeath(source);
        if (this.getWorld() instanceof ServerWorld world) {
            world.createExplosion(this, this.getX(), this.getY(), this.getZ(), 2.2f, World.ExplosionSourceType.MOB);
            AreaEffectCloudEntity nubeVeneno = new AreaEffectCloudEntity(world, this.getX(), this.getY(), this.getZ());
            nubeVeneno.setRadius(3.5f);
            nubeVeneno.setDuration(200);
            nubeVeneno.setWaitTime(10);
            nubeVeneno.addEffect(new StatusEffectInstance(StatusEffects.POISON, 120, 1));
            world.spawnEntity(nubeVeneno);
        }
    }
}

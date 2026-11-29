package com.example.bossmod.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.entity.ai.goal.RevengeGoal;
import net.minecraft.entity.ai.goal.SwimGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;

public abstract class BaseFastSkeletonEntity extends HostileEntity {
    protected static final float DANO_SIN_ARMADURA = 20.0f; // 10 corazones

    protected BaseFastSkeletonEntity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createFastSkeletonAttributes(
        double maxHealth,
        double movementSpeed,
        double followRange
    ) {
        return HostileEntity.createHostileAttributes()
            .add(EntityAttributes.MAX_HEALTH, maxHealth)
            .add(EntityAttributes.MOVEMENT_SPEED, movementSpeed)
            .add(EntityAttributes.ATTACK_DAMAGE, DANO_SIN_ARMADURA)
            .add(EntityAttributes.FOLLOW_RANGE, followRange);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.75, false));
        this.goalSelector.add(2, new LookAtEntityGoal(this, PlayerEntity.class, 48.0f));
        this.targetSelector.add(1, new RevengeGoal(this, PlayerEntity.class));
        this.targetSelector.add(2, new ActiveTargetGoal<>(this, PlayerEntity.class, false));
    }

    @Override
    public boolean canTarget(net.minecraft.entity.LivingEntity target) {
        return target instanceof PlayerEntity && super.canTarget(target);
    }

    @Override
    public boolean tryAttack(ServerWorld world, Entity target) {
        if (!(target instanceof PlayerEntity player)) {
            return false;
        }
        return player.damage(world, this.getDamageSources().mobAttack(this), DANO_SIN_ARMADURA);
    }
}

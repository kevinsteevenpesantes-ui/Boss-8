package com.example.bossmod.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LightningEntity;
import net.minecraft.entity.SpawnReason;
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

public class MiniCreeperElectricoEntity extends HostileEntity {
    private int fuseTicks = 22;

    public MiniCreeperElectricoEntity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
        this.experiencePoints = 12;
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
            .add(EntityAttributes.MAX_HEALTH, 12.0)
            .add(EntityAttributes.MOVEMENT_SPEED, 0.38)
            .add(EntityAttributes.ATTACK_DAMAGE, 6.0)
            .add(EntityAttributes.FOLLOW_RANGE, 28.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.6, false));
        this.goalSelector.add(2, new LookAtEntityGoal(this, PlayerEntity.class, 24.0f));
        this.targetSelector.add(1, new RevengeGoal(this));
        this.targetSelector.add(2, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient || !(this.getWorld() instanceof ServerWorld world)) return;

        if (this.getTarget() != null && this.squaredDistanceTo(this.getTarget()) < 7.5) {
            fuseTicks--;
            if (fuseTicks <= 0) {
                LightningEntity rayo = EntityType.LIGHTNING_BOLT.create(world, SpawnReason.TRIGGERED);
                if (rayo != null) {
                    rayo.refreshPositionAfterTeleport(this.getX(), this.getY(), this.getZ());
                    world.spawnEntity(rayo);
                }
                world.createExplosion(this, this.getX(), this.getY(), this.getZ(), 6.0f, World.ExplosionSourceType.MOB);
                this.discard();
            }
        }
    }
}

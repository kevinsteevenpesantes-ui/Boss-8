package com.example.bossmod.entity;

import com.example.bossmod.registry.ModEntities;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.entity.ai.goal.RevengeGoal;
import net.minecraft.entity.ai.goal.SwimGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;

public class EsquirlaEstallanteEntity extends HostileEntity {
    private int fuseTicks = 24;

    public EsquirlaEstallanteEntity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
        this.experiencePoints = 15;
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
            .add(EntityAttributes.MAX_HEALTH, 16.0)
            .add(EntityAttributes.MOVEMENT_SPEED, 0.45) // Muy rápido
            .add(EntityAttributes.ATTACK_DAMAGE, 4.0)
            .add(EntityAttributes.FOLLOW_RANGE, 32.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.8, false));
        this.goalSelector.add(2, new LookAtEntityGoal(this, PlayerEntity.class, 24.0f));
        this.targetSelector.add(1, new RevengeGoal(this));
        this.targetSelector.add(2, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient || !(this.getWorld() instanceof ServerWorld world)) return;

        if (this.getTarget() != null && this.squaredDistanceTo(this.getTarget()) < 9.0) {
            fuseTicks--;
            if (fuseTicks <= 0) {
                explotarYGenerarMiniCreeper(world);
            }
        }
    }

    @Override
    public void onDeath(DamageSource source) {
        super.onDeath(source);
        if (this.getWorld() instanceof ServerWorld world) {
            generarMiniCreeper(world);
        }
    }

    private void explotarYGenerarMiniCreeper(ServerWorld world) {
        world.createExplosion(this, this.getX(), this.getY(), this.getZ(), 3.0f, World.ExplosionSourceType.MOB);
        generarMiniCreeper(world);
        this.discard();
    }

    private void generarMiniCreeper(ServerWorld world) {
        MiniCreeperElectricoEntity mini = ModEntities.MINI_CREEPER_ELECTRICO.create(world, SpawnReason.TRIGGERED);
        if (mini != null) {
            mini.refreshPositionAfterTeleport(this.getX(), this.getY(), this.getZ());
            world.spawnEntity(mini);
        }
    }
}

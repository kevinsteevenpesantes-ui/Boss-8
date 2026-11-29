package com.example.bossmod.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.entity.ai.goal.RevengeGoal;
import net.minecraft.entity.ai.goal.SwimGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class EsqueletoFantasmaEntity extends HostileEntity {
    private static final float DANO_SIN_ARMADURA = 20.0f; // 10 corazones

    public EsqueletoFantasmaEntity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
        this.experiencePoints = 25;
        this.equipStack(EquipmentSlot.MAINHAND, new ItemStack(Items.IRON_SWORD));
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
            .add(EntityAttributes.MAX_HEALTH, 80.0)
            .add(EntityAttributes.MOVEMENT_SPEED, 0.42)
            .add(EntityAttributes.ATTACK_DAMAGE, DANO_SIN_ARMADURA)
            .add(EntityAttributes.FOLLOW_RANGE, 64.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.65, false));
        this.goalSelector.add(2, new LookAtEntityGoal(this, PlayerEntity.class, 48.0f));
        this.targetSelector.add(1, new RevengeGoal(this, PlayerEntity.class));
        this.targetSelector.add(2, new ActiveTargetGoal<>(this, PlayerEntity.class, false));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient) return;

        LivingEntity target = this.getTarget();
        if (target instanceof PlayerEntity player && player.isAlive()) {
            this.noClip = true;
            this.setNoGravity(true);
            Vec3d dir = new Vec3d(
                player.getX() - this.getX(),
                (player.getY() + 0.5) - this.getY(),
                player.getZ() - this.getZ()
            );
            if (dir.lengthSquared() > 1.0E-4) {
                Vec3d vel = dir.normalize().multiply(0.55);
                this.setVelocity(vel);
                this.velocityModified = true;
            }
            this.getLookControl().lookAt(player, 45.0f, 45.0f);
        } else {
            this.noClip = false;
            this.setNoGravity(false);
        }
    }

    @Override
    public boolean tryAttack(ServerWorld world, Entity target) {
        if (!(target instanceof PlayerEntity player)) {
            return false;
        }
        boolean hit = player.damage(world, this.getDamageSources().mobAttack(this), DANO_SIN_ARMADURA);
        if (hit) {
            player.addStatusEffect(new StatusEffectInstance(StatusEffects.LEVITATION, 10, 0, false, false));
        }
        return hit;
    }
}

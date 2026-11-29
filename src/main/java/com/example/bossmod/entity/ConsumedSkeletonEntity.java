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
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;

public class ConsumedSkeletonEntity extends HostileEntity {
    private static final float DANO_SIN_ARMADURA = 20.0f; // 10 corazones
    private int cooldownDisparo = 0;

    public ConsumedSkeletonEntity(EntityType<? extends HostileEntity> type, World world) {
        super(type, world);
        this.experiencePoints = 30;
        this.equipStack(EquipmentSlot.MAINHAND, new ItemStack(Items.CROSSBOW));
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return HostileEntity.createHostileAttributes()
            .add(EntityAttributes.MAX_HEALTH, 96.0)
            .add(EntityAttributes.MOVEMENT_SPEED, 0.43)
            .add(EntityAttributes.ATTACK_DAMAGE, DANO_SIN_ARMADURA)
            .add(EntityAttributes.FOLLOW_RANGE, 56.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(1, new MeleeAttackGoal(this, 1.75, false));
        this.goalSelector.add(2, new LookAtEntityGoal(this, PlayerEntity.class, 40.0f));
        this.targetSelector.add(1, new RevengeGoal(this, PlayerEntity.class));
        this.targetSelector.add(2, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient || !(this.getWorld() instanceof ServerWorld world)) return;

        if (cooldownDisparo > 0) cooldownDisparo--;

        LivingEntity target = this.getTarget();
        if (target instanceof PlayerEntity player && player.isAlive()) {
            double distSq = this.squaredDistanceTo(player);
            if (distSq <= 16.0) {
                if (!this.getMainHandStack().isOf(Items.IRON_AXE)) {
                    this.equipStack(EquipmentSlot.MAINHAND, new ItemStack(Items.IRON_AXE));
                }
                this.getNavigation().startMovingTo(player, 1.85);
            } else {
                if (!this.getMainHandStack().isOf(Items.CROSSBOW)) {
                    this.equipStack(EquipmentSlot.MAINHAND, new ItemStack(Items.CROSSBOW));
                }
                this.getNavigation().startMovingTo(player, 1.6);
                if (cooldownDisparo <= 0 && this.canSee(player)) {
                    dispararFlechaCertera(world, player);
                    cooldownDisparo = 22;
                }
            }
        }
    }

    private void dispararFlechaCertera(ServerWorld world, PlayerEntity target) {
        double dx = target.getX() - this.getX();
        double dy = (target.getY() + target.getStandingEyeHeight() * 0.75) - this.getEyeY();
        double dz = target.getZ() - this.getZ();

        ArrowEntity flecha = new ArrowEntity(world, this, new ItemStack(Items.ARROW), null);
        flecha.setVelocity(dx, dy, dz, 3.2f, 0.0f);
        flecha.setDamage(DANO_SIN_ARMADURA * 0.5);
        flecha.addEffect(new StatusEffectInstance(StatusEffects.WITHER, 160, 1));
        world.spawnEntity(flecha);
        this.playSound(SoundEvents.ENTITY_CROSSBOW_SHOOT, 1.2f, 0.9f);
    }

    @Override
    public boolean tryAttack(ServerWorld world, Entity target) {
        if (!(target instanceof PlayerEntity player)) {
            return false;
        }
        boolean hit = player.damage(world, this.getDamageSources().mobAttack(this), DANO_SIN_ARMADURA);
        if (hit) {
            player.addStatusEffect(new StatusEffectInstance(StatusEffects.WITHER, 160, 1));
        }
        return hit;
    }
}

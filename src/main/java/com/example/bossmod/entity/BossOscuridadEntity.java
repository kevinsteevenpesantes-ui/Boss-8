package com.example.bossmod.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class BossOscuridadEntity {
    public static final double PHASE_1_HEARTS = 3000.0;
    public static final double PHASE_2_HEARTS = 7000.0;
    public static final double PHASE_3_HEARTS = 18000.0;

    public static final double JUMP_ATTACK_HEARTS = 20.0;
    public static final double MELEE_ATTACK_HEARTS = 7.0;
    public static final double EXPLOSION_ATTACK_HEARTS = 10.0;
    public static final double POTENCY_MULTIPLIER = 3.0;

    public static final double MELEE_RADIUS_BLOCKS = 50.0;
    public static final double RANGED_RADIUS_BLOCKS = 300.0;
    public static final int CONCENTRATED_EXPLOSION_COUNT = 10;
    public static final int MIN_SKELETONS_PER_TYPE = 30;
    public static final float ATTACK_SPEED_MULTIPLIER = 1.45f;

    private int phase = 1;
    private double currentHearts = PHASE_1_HEARTS;
    private boolean exhaustedWaitingForMinions = false;
    private final List<UUID> activeMinionIds = new ArrayList<>();
    private String currentAnimation = "idle_void_aura";
    private String currentSpecialAttack = "none";

    public enum SpecialAttack {
        ABYSSAL_LEAP_SLAM,
        CONVERGENT_VOID_EXPLOSIONS,
        SHADOW_RIFT_SWEEP,
        DARK_SKELETON_LEGION_SUMMON,
        ECLIPSE_SHOCKWAVE_PULSE
    }

    public void updatePhaseFromHearts() {
        if (currentHearts <= PHASE_1_HEARTS && phase < 1) {
            phase = 1;
        } else if (currentHearts > PHASE_1_HEARTS && currentHearts <= PHASE_2_HEARTS) {
            phase = 2;
        } else if (currentHearts > PHASE_2_HEARTS) {
            phase = 3;
        }
    }

    public void summonSkeletonLegion(List<UUID> spawnedSkeletonIds) {
        activeMinionIds.clear();
        activeMinionIds.addAll(spawnedSkeletonIds);
        exhaustedWaitingForMinions = !activeMinionIds.isEmpty();
        currentAnimation = exhaustedWaitingForMinions ? "exhausted_kneel" : "cast_summon_sigil";
        currentSpecialAttack = SpecialAttack.DARK_SKELETON_LEGION_SUMMON.name();
    }

    public void onMinionDefeated(UUID minionId) {
        activeMinionIds.remove(minionId);
        if (activeMinionIds.isEmpty()) {
            exhaustedWaitingForMinions = false;
            currentAnimation = "awakened_roar";
        }
    }

    public boolean canMoveOrAttack() {
        return !exhaustedWaitingForMinions;
    }

    public int getPhase() {
        return phase;
    }

    public void setCurrentHearts(double hearts) {
        this.currentHearts = Math.max(0.0, hearts);
        updatePhaseFromHearts();
    }

    public double getCurrentHearts() {
        return currentHearts;
    }

    public String getCurrentAnimation() {
        return currentAnimation;
    }

    public void triggerSpecialAttack(SpecialAttack attack) {
        if (!canMoveOrAttack()) {
            return;
        }
        this.currentSpecialAttack = attack.name();
        switch (attack) {
            case ABYSSAL_LEAP_SLAM -> this.currentAnimation = "anim_leap_slam_50m";
            case CONVERGENT_VOID_EXPLOSIONS -> this.currentAnimation = "anim_convergent_10x_explosions";
            case SHADOW_RIFT_SWEEP -> this.currentAnimation = "anim_wide_shadow_cleave";
            case DARK_SKELETON_LEGION_SUMMON -> this.currentAnimation = "anim_summon_ritual";
            case ECLIPSE_SHOCKWAVE_PULSE -> this.currentAnimation = "anim_eclipse_nova";
        }
    }

    public String getCurrentSpecialAttack() {
        return currentSpecialAttack;
    }
}

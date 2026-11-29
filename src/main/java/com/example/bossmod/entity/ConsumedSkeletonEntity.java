package com.example.bossmod.entity;

public class ConsumedSkeletonEntity extends BaseFastSkeletonEntity {
    public static final String RANGED_WEAPON = "crossbow_high_accuracy";
    public static final String CLOSE_WEAPON = "pillager_tier_axe";
    public static final double CLOSE_RANGE_SWITCH_BLOCKS = 4.0;
    public static final float EFFECT_SPEED_MULTIPLIER = 1.35f;
    public static final float EFFECT_DURATION_MULTIPLIER = 1.5f;
    public static final double PILLAGER_AXE_DAMAGE_HEARTS = 6.0;
    public static final int WITHER_AMPLIFIER_CLOSE = 2;

    public String selectWeaponForDistance(double distanceBlocks) {
        return distanceBlocks <= CLOSE_RANGE_SWITCH_BLOCKS ? CLOSE_WEAPON : RANGED_WEAPON;
    }
}

package com.example.bossmod.entity;

public abstract class BaseFastSkeletonEntity {
    public static final double UNARMORED_ATTACK_HEARTS = 10.0;
    public static final float SPRINT_TO_PLAYER_SPEED = 0.48f;
    public static final boolean TARGETS_ONLY_PLAYERS = true;
    public static final boolean ATTACKS_OTHER_MOBS = false;

    public boolean canTargetEntity(boolean isPlayer) {
        return TARGETS_ONLY_PLAYERS && isPlayer;
    }
}

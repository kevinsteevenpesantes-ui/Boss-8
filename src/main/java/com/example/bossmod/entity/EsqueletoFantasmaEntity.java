package com.example.bossmod.entity;

public class EsqueletoFantasmaEntity extends BaseFastSkeletonEntity {
    public static final double WHITE_SWORD_DAMAGE_HEARTS = 2.0;
    public static final float LEVITATION_DURATION_SECONDS = 0.5f;
    public static final int LEVITATION_AMPLIFIER = 0;
    public static final boolean NO_CLIP_WALLS = true;
    public static final boolean TRACKS_PLAYERS_THROUGH_WALLS = true;

    public int getLevitationDurationTicks() {
        return Math.round(LEVITATION_DURATION_SECONDS * 20.0f);
    }
}

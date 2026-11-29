package com.example.bossmod.entity;

public class ConsumedZombieEntity {
    public static final double DIAMOND_SWORD_SHARPNESS_3_HEARTS = 4.75;
    public static final boolean APPLIES_BLINDNESS = true;
    public static final boolean APPLIES_WITHER = true;
    public static final int PHASE_VISIBILITY_INTERVAL_TICKS = 60;
    public static final int CHARGED_CREEPER_ESCAPE_DELAY_SECONDS = 3;

    private boolean phasedOut = false;

    public void togglePhaseVisibility() {
        phasedOut = !phasedOut;
    }

    public boolean isPhasedOut() {
        return phasedOut;
    }
}

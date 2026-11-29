package com.example.bossmod.entity;

public class CobblestoneZombieEntity {
    public static final float RUNNER_SPEED_MULTIPLIER = 1.45f;
    public static final double BASE_ZOMBIE_DAMAGE_HEARTS = 1.5;
    public static final int CHARGE_COOLDOWN_TICKS = 140;
    public static final double CHARGE_DAMAGE_HEARTS = 4.0;

    private int chargeCooldownRemaining = 0;

    public void tickCooldown() {
        if (chargeCooldownRemaining > 0) {
            chargeCooldownRemaining--;
        }
    }

    public boolean tryStartCharge() {
        if (chargeCooldownRemaining <= 0) {
            chargeCooldownRemaining = CHARGE_COOLDOWN_TICKS;
            return true;
        }
        return false;
    }
}

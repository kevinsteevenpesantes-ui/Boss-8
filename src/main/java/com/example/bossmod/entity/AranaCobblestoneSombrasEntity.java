package com.example.bossmod.entity;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class AranaCobblestoneSombrasEntity {
    public static final double ELEVATED_DAMAGE_HEARTS = 2.5;
    public static final int FIRE_SECONDS = 4;
    public static final int MILD_WITHER_AMPLIFIER = 0;
    private final Set<UUID> previouslyAttackedPlayers = new HashSet<>();

    public void recordAttackedPlayer(UUID playerId) {
        previouslyAttackedPlayers.add(playerId);
    }

    public Set<UUID> getPreviouslyAttackedPlayers() {
        return previouslyAttackedPlayers;
    }
}

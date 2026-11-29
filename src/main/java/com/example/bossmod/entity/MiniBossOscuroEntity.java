package com.example.bossmod.entity;

import java.util.concurrent.ThreadLocalRandom;

public class MiniBossOscuroEntity {
    public static final int MIN_DARK_FRAGMENTS = 1;
    public static final int MAX_DARK_FRAGMENTS = 2;

    public int rollDarkFragmentDrops() {
        return ThreadLocalRandom.current().nextInt(MIN_DARK_FRAGMENTS, MAX_DARK_FRAGMENTS + 1);
    }
}

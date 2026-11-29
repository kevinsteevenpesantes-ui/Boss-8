package com.example.bossmod.registry;

import com.example.bossmod.BossMod;
import java.util.List;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

public class ModBlocks {
    public static final RegistryKey<Block> MINERAL_OSCURO_KEY = RegistryKey.of(
        RegistryKeys.BLOCK,
        Identifier.of(BossMod.MOD_ID, "mineral_oscuro")
    );

    public static final Block MINERAL_OSCURO = Registry.register(
        Registries.BLOCK,
        MINERAL_OSCURO_KEY,
        new Block(AbstractBlock.Settings.create()
            .registryKey(MINERAL_OSCURO_KEY)
            .strength(4.5f, 9.0f)
            .requiresTool()
            .sounds(BlockSoundGroup.DEEPSLATE))
    );

    public static final List<Block> REGISTERED_BLOCKS = List.of(MINERAL_OSCURO);

    public static void register() {
        // Bloque registrado estáticamente en Registries.BLOCK
    }
}

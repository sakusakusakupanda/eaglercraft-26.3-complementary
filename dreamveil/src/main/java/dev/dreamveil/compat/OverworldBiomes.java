package dev.dreamveil.compat;

import dev.dreamveil.Dreamveil;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
// TODO(biomeapi): add the import lines for BiomeRegion and BiomeReplacements from the JONE500 Biome API
// (in IntelliJ: put the cursor on the red name and press Alt+Enter -> Import class).
// This file is only compiled when gradle.properties has biomeapi=true.

/** Mixes the Dreamveil overworld biomes into normal worlds through JONE500 Biome API. */
public final class OverworldBiomes {
    private static ResourceKey<Biome> key(String name) {
        return ResourceKey.create(Registries.BIOME, Dreamveil.id(name));
    }

    public static void init() {
        // "Dream regions": big patches of the overworld (weight 4, vanilla = 10) where vanilla biomes become Dreamveil biomes.
        BiomeRegion.builder(Dreamveil.id("dream_regions"))
                .weight(4)
                .replace(Biomes.PLAINS, key("crystal_meadow"))
                .replace(Biomes.SUNFLOWER_PLAINS, key("crystal_meadow"))
                .replace(Biomes.FOREST, key("aurora_forest"))
                .replace(Biomes.BIRCH_FOREST, key("aurora_forest"))
                .replace(Biomes.FLOWER_FOREST, key("lantern_grove"))
                .replace(Biomes.CHERRY_GROVE, key("lantern_grove"))
                .replace(Biomes.SNOWY_PLAINS, key("prism_tundra"))
                .replace(Biomes.SNOWY_TAIGA, key("prism_tundra"))
                .replace(Biomes.SWAMP, key("moonlit_marsh"))
                .replace(Biomes.DARK_FOREST, key("moonlit_marsh"))
                .replace(Biomes.DESERT, key("glimmering_dunes"))
                .register();

        // A little bit of Dreamveil everywhere, even outside the dream regions.
        BiomeReplacements.replace(Biomes.PLAINS, key("crystal_meadow"), 0.15F);
        BiomeReplacements.replace(Biomes.FOREST, key("aurora_forest"), 0.15F);
        BiomeReplacements.replace(Biomes.SWAMP, key("moonlit_marsh"), 0.3F);
        BiomeReplacements.replace(Biomes.DESERT, key("glimmering_dunes"), 0.3F);
    }

    private OverworldBiomes() {}
}

package dev.dreamveil.registry;

import dev.dreamveil.Dreamveil;
import net.fabricmc.fabric.api.biome.v1.NetherBiomes;
import net.fabricmc.fabric.api.biome.v1.TheEndBiomes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.Climate;

/**
 * Adds the Dreamveil Nether and End biomes to the vanilla dimensions.
 * (Overworld biomes are provided through the "Dreamveil" world preset, see README.)
 */
public final class ModWorldgen {
    private static ResourceKey<Biome> key(String name) {
        return ResourceKey.create(Registries.BIOME, Dreamveil.id(name));
    }

    public static void init() {
        // Skipped automatically when the mod was built with -Pworldgen=false
        if (ModWorldgen.class.getResource("/data/dreamveil/worldgen/biome/emberbloom_fields.json") == null) {
            Dreamveil.LOGGER.warn("Dreamveil worldgen data not found, skipping biome registration");
            return;
        }
        NetherBiomes.addNetherBiome(key("emberbloom_fields"), Climate.parameters(0.20f, -0.30f, 0.0f, 0.0f, 0.0f, 0.0f, 0.05f));
        NetherBiomes.addNetherBiome(key("crystal_hollows"), Climate.parameters(-0.30f, 0.30f, 0.0f, 0.0f, 0.0f, 0.0f, 0.05f));
        NetherBiomes.addNetherBiome(key("phantom_ashlands"), Climate.parameters(0.60f, 0.30f, 0.0f, 0.0f, 0.0f, 0.0f, 0.05f));
        NetherBiomes.addNetherBiome(key("lava_lantern_forest"), Climate.parameters(-0.20f, -0.60f, 0.0f, 0.0f, 0.0f, 0.0f, 0.05f));

        TheEndBiomes.addHighlandsBiome(key("nebula_garden"), 1.0);
        TheEndBiomes.addSmallIslandsBiome(key("starlit_isles"), 1.0);
        TheEndBiomes.addBarrensBiome(Biomes.END_HIGHLANDS, key("void_bloom_barrens"), 1.0);
    }
}

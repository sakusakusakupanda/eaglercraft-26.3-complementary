package dev.dreamveil;

import dev.dreamveil.dungeon.DungeonManager;
import dev.dreamveil.registry.ModBlocks;
import dev.dreamveil.registry.ModEntities;
import dev.dreamveil.registry.ModItems;
import dev.dreamveil.registry.ModTabs;
import dev.dreamveil.registry.ModWorldgen;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Dreamveil implements ModInitializer {
    public static final String MOD_ID = "dreamveil";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        ModBlocks.init();
        ModItems.init();
        ModEntities.init();
        ModTabs.init();
        ModWorldgen.init();
        DungeonManager.init();
        if (FabricLoader.getInstance().isModLoaded("jone500-biome-api")) {
            try {
                Class.forName("dev.dreamveil.compat.OverworldBiomes").getMethod("init").invoke(null);
                LOGGER.info("Dreamveil overworld biomes registered through JONE500 Biome API");
            } catch (ReflectiveOperationException | LinkageError e) {
                LOGGER.warn("JONE500 Biome API found but Dreamveil's overworld integration is not compiled in (see README)", e);
            }
        }
        LOGGER.info("Dreamveil loaded");
    }
}

package dev.dreamveil;

import dev.dreamveil.dungeon.DungeonManager;
import dev.dreamveil.registry.ModBlocks;
import dev.dreamveil.registry.ModEntities;
import dev.dreamveil.registry.ModItems;
import dev.dreamveil.registry.ModTabs;
import dev.dreamveil.registry.ModWorldgen;
import net.fabricmc.api.ModInitializer;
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
        LOGGER.info("Dreamveil loaded");
    }
}

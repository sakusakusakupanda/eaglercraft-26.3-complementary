package dev.dreamveil.client;

import dev.dreamveil.registry.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public class DreamveilClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(ModEntities.HOLLOW_KNIGHT, HollowKnightRenderer::new);
        EntityRendererRegistry.register(ModEntities.DREAM_WARDEN, DreamWardenRenderer::new);
        EntityRendererRegistry.register(ModEntities.RUNE_ARCHER, RuneArcherRenderer::new);
    }
}

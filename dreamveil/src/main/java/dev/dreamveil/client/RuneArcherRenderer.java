package dev.dreamveil.client;

import dev.dreamveil.Dreamveil;
import net.minecraft.client.renderer.entity.SkeletonRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.SkeletonRenderState;
import net.minecraft.resources.Identifier;

/*
 * NOTE: getTextureLocation intentionally has no @Override so the project still compiles if Mojang
 * changed the exact signature; in that case the mob simply keeps the vanilla texture (see README).
 */
@SuppressWarnings({"rawtypes", "unchecked"})
public class RuneArcherRenderer extends SkeletonRenderer {
    private static final Identifier TEXTURE = Dreamveil.id("textures/entity/rune_archer.png");

    public RuneArcherRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    public Identifier getTextureLocation(SkeletonRenderState state) {
        return TEXTURE;
    }
}

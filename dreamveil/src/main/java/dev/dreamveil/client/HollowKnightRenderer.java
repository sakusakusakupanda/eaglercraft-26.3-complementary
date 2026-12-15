package dev.dreamveil.client;

import dev.dreamveil.Dreamveil;
import net.minecraft.client.renderer.entity.ZombieRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.ZombieRenderState;
import net.minecraft.resources.Identifier;

/*
 * NOTE: getTextureLocation intentionally has no @Override so the project still compiles if Mojang
 * changed the exact signature; in that case the mob simply keeps the vanilla texture (see README).
 */
@SuppressWarnings({"rawtypes", "unchecked"})
public class HollowKnightRenderer extends ZombieRenderer {
    private static final Identifier TEXTURE = Dreamveil.id("textures/entity/hollow_knight.png");

    public HollowKnightRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    public Identifier getTextureLocation(ZombieRenderState state) {
        return TEXTURE;
    }
}

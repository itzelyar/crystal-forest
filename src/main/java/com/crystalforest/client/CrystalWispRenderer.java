package com.crystalforest.client;

import com.crystalforest.CrystalForest;
import net.minecraft.client.renderer.entity.AllayRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.AllayRenderState;
import net.minecraft.resources.Identifier;

/** Draws the Crystal Wisp with the allay's model (and its full-bright glow), but our own crystal texture. */
public class CrystalWispRenderer extends AllayRenderer {
    private static final Identifier TEXTURE = CrystalForest.id("textures/entity/crystal_wisp.png");

    public CrystalWispRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public Identifier getTextureLocation(AllayRenderState state) {
        return TEXTURE;
    }
}

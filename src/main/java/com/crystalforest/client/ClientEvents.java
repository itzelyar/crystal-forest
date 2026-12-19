package com.crystalforest.client;

import com.crystalforest.CrystalForest;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Client-only setup: tells the game how to draw the Crystal Wisp. */
@Mod.EventBusSubscriber(modid = CrystalForest.MODID, value = Dist.CLIENT)
public final class ClientEvents {
    private ClientEvents() {}

    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(CrystalForest.CRYSTAL_WISP.get(), CrystalWispRenderer::new);
    }
}

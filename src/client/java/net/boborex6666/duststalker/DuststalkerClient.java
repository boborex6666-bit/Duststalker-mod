package net.boborex6666.duststalker;

import net.minecraft.client.renderer.entity.EntityRenderers;
import net.fabricmc.api.ClientModInitializer;

public final class DuststalkerClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        DuststalkerModelLayers.register();
        EntityRenderers.register(ModEntities.DUSTSTALKER, DuststalkerRenderer::new);
    }
}

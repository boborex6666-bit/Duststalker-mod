package net.boborex6666.duststalker;

import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.fabricmc.api.ClientModInitializer;

public final class DuststalkerClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        DuststalkerModelLayers.register();
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.DUSTSTALKER, DuststalkerRenderer::new);
    }
}

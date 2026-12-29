package net.boborex6666.duststalker;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.Identifier;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;

public final class DuststalkerModelLayers {
    public static final ModelLayerLocation MAIN = new ModelLayerLocation(
            Identifier.fromNamespaceAndPath(DuststalkerMod.MOD_ID, "duststalker"), "main");

    public static void register() {
        ModelLayerRegistry.registerModelLayer(MAIN, DuststalkerModel::createBodyLayer);
    }

    private DuststalkerModelLayers() {}
}

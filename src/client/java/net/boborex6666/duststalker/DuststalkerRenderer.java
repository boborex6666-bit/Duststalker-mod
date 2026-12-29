package net.boborex6666.duststalker;

import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public final class DuststalkerRenderer extends MobRenderer<DuststalkerEntity, DuststalkerRenderState, DuststalkerModel> {
    private static final Identifier VISIBLE_TEXTURE = Identifier.fromNamespaceAndPath(
            DuststalkerMod.MOD_ID, "textures/entity/duststalker.png");
    private static final Identifier FAINT_TEXTURE = Identifier.fromNamespaceAndPath(
            DuststalkerMod.MOD_ID, "textures/entity/duststalker_faint.png");

    public DuststalkerRenderer(EntityRendererProvider.Context context) {
        super(context, new DuststalkerModel(context.bakeLayer(DuststalkerModelLayers.MAIN)), 0.65F);
    }

    @Override
    public DuststalkerRenderState createRenderState() {
        return new DuststalkerRenderState();
    }

    @Override
    public void extractRenderState(DuststalkerEntity entity, DuststalkerRenderState state, float tickProgress) {
        super.extractRenderState(entity, state, tickProgress);
        state.revealed = entity.isRevealed();
    }

    @Override
    protected RenderType getRenderType(DuststalkerRenderState state, boolean bodyVisible, boolean translucent, boolean glowing) {
        return RenderType.entityTranslucent(this.getTextureLocation(state));
    }

    @Override
    public Identifier getTextureLocation(DuststalkerRenderState state) {
        return state.revealed ? VISIBLE_TEXTURE : FAINT_TEXTURE;
    }
}

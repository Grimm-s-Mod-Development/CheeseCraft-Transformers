package org.gsdistance.obx.cheesecrafttransformers.client.renderer;

import org.gsdistance.obx.cheesecrafttransformers.entity.CucumberlandscucumbersEntity;
import org.gsdistance.obx.cheesecrafttransformers.client.model.Modelyesssss;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class CucumberlandscucumbersRenderer extends MobRenderer<CucumberlandscucumbersEntity, LivingEntityRenderState, Modelyesssss> {
	private CucumberlandscucumbersEntity entity = null;
	private final ResourceLocation entityTexture = ResourceLocation.parse("cheesecrafttransformers:textures/entities/texture4.png");

	public CucumberlandscucumbersRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelyesssss(context.bakeLayer(Modelyesssss.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(CucumberlandscucumbersEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}
}
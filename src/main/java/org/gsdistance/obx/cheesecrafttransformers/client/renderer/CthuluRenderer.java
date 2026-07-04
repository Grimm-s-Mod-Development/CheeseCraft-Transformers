package org.gsdistance.obx.cheesecrafttransformers.client.renderer;

import org.gsdistance.obx.cheesecrafttransformers.entity.CthuluEntity;
import org.gsdistance.obx.cheesecrafttransformers.client.model.ModelCthulu;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import com.mojang.blaze3d.vertex.PoseStack;

public class CthuluRenderer extends MobRenderer<CthuluEntity, LivingEntityRenderState, ModelCthulu> {
	private CthuluEntity entity = null;
	private final ResourceLocation entityTexture = ResourceLocation.parse("cheesecrafttransformers:textures/entities/texture6.png");

	public CthuluRenderer(EntityRendererProvider.Context context) {
		super(context, new ModelCthulu(context.bakeLayer(ModelCthulu.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(CthuluEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}

	@Override
	protected void scale(LivingEntityRenderState state, PoseStack poseStack) {
		poseStack.scale(100f, 100f, 100f);
	}
}
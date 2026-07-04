package org.gsdistance.obx.cheesecrafttransformers.client.renderer;

import org.gsdistance.obx.cheesecrafttransformers.entity.BigcucumberboiEntity;
import org.gsdistance.obx.cheesecrafttransformers.client.model.Modelyesssss;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import com.mojang.blaze3d.vertex.PoseStack;

public class BigcucumberboiRenderer extends MobRenderer<BigcucumberboiEntity, LivingEntityRenderState, Modelyesssss> {
	private BigcucumberboiEntity entity = null;
	private final ResourceLocation entityTexture = ResourceLocation.parse("cheesecrafttransformers:textures/entities/texture4.png");

	public BigcucumberboiRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelyesssss(context.bakeLayer(Modelyesssss.LAYER_LOCATION)), 1.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(BigcucumberboiEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}

	@Override
	protected void scale(LivingEntityRenderState state, PoseStack poseStack) {
		poseStack.scale(3f, 3f, 3f);
	}
}
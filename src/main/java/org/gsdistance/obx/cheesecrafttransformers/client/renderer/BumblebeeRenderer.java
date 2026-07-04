package org.gsdistance.obx.cheesecrafttransformers.client.renderer;

import org.gsdistance.obx.cheesecrafttransformers.entity.BumblebeeEntity;
import org.gsdistance.obx.cheesecrafttransformers.client.model.animations.BumblebeeAnimation;
import org.gsdistance.obx.cheesecrafttransformers.client.model.ModelBumblebee;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.animation.AnimationDefinition;

import java.util.Map;

import com.mojang.blaze3d.vertex.PoseStack;

public class BumblebeeRenderer extends MobRenderer<BumblebeeEntity, LivingEntityRenderState, ModelBumblebee> {
	private BumblebeeEntity entity = null;
	private final ResourceLocation entityTexture = ResourceLocation.parse("cheesecrafttransformers:textures/entities/texture5.png");

	public BumblebeeRenderer(EntityRendererProvider.Context context) {
		super(context, new AnimatedModel(context.bakeLayer(ModelBumblebee.LAYER_LOCATION)), 5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(BumblebeeEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
		this.entity = entity;
		if (this.model instanceof AnimatedModel) {
			((AnimatedModel) this.model).setEntity(entity);
		}
	}

	@Override
	public ResourceLocation getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}

	@Override
	protected void scale(LivingEntityRenderState state, PoseStack poseStack) {
		poseStack.scale(10f, 10f, 10f);
	}

	private static final class AnimatedModel extends ModelBumblebee {
		private BumblebeeEntity entity = null;
		private final KeyframeAnimation keyframeAnimation0;

		public AnimatedModel(ModelPart root) {
			super(root);
			this.keyframeAnimation0 = safeBake(BumblebeeAnimation.animation);
		}

		private KeyframeAnimation safeBake(AnimationDefinition source) {
			try {
				return source.bake(root);
			} catch (IllegalArgumentException e) {
				return new AnimationDefinition(0, false, Map.of()).bake(root);
			}
		}

		public void setEntity(BumblebeeEntity entity) {
			this.entity = entity;
		}

		@Override
		public void setupAnim(LivingEntityRenderState state) {
			this.root().getAllParts().forEach(ModelPart::resetPose);
			this.keyframeAnimation0.apply(entity.animationState0, state.ageInTicks, 1f);
			super.setupAnim(state);
		}
	}
}
// Made with Blockbench 5.1.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class ModelBumblebee<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "bumblebee"), "main");
	private final ModelPart ayak;
	private final ModelPart kanca;
	private final ModelPart gövdesel;
	private final ModelPart süspansiyon;
	private final ModelPart kol;
	private final ModelPart gafa;
	private final ModelPart tavukayagı;

	public ModelBumblebee(ModelPart root) {
		this.ayak = root.getChild("ayak");
		this.kanca = root.getChild("kanca");
		this.gövdesel = root.getChild("gövdesel");
		this.süspansiyon = root.getChild("süspansiyon");
		this.kol = root.getChild("kol");
		this.gafa = root.getChild("gafa");
		this.tavukayagı = root.getChild("tavukayagı");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition ayak = partdefinition.addOrReplaceChild("ayak",
				CubeListBuilder.create().texOffs(0, 24)
						.addBox(-1.0F, -6.0F, -9.0F, 8.0F, 6.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(32, 0)
						.addBox(-12.0F, -6.0F, -9.0F, 8.0F, 6.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offset(4.0F, 24.0F, 0.0F));

		PartDefinition kanca = partdefinition.addOrReplaceChild("kanca",
				CubeListBuilder.create().texOffs(56, 16)
						.addBox(-14.0F, -15.0F, -5.0F, 4.0F, 15.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(56, 37)
						.addBox(-3.0F, -15.0F, -5.0F, 4.0F, 15.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offset(8.0F, 12.0F, -2.0F));

		PartDefinition gövdesel = partdefinition.addOrReplaceChild("gövdesel", CubeListBuilder.create().texOffs(0, 0)
				.addBox(-1.0F, -18.0F, -1.0F, 10.0F, 18.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-2.0F, -5.0F, -6.0F));

		PartDefinition süspansiyon = partdefinition.addOrReplaceChild("süspansiyon",
				CubeListBuilder.create().texOffs(28, 62)
						.addBox(-3.0F, -3.0F, -1.0F, 5.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(0, 68)
						.addBox(2.0F, -3.0F, -1.0F, 5.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, -2.0F, -6.0F));

		PartDefinition kol = partdefinition.addOrReplaceChild("kol", CubeListBuilder.create(),
				PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition cube_r1 = kol.addOrReplaceChild("cube_r1",
				CubeListBuilder.create().texOffs(36, 16)
						.addBox(-3.0F, -2.0F, -2.0F, 4.0F, 17.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(36, 39)
						.addBox(-17.0F, -2.0F, -2.0F, 4.0F, 17.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(10.0F, -45.0F, -5.0F, -1.5708F, 0.0F, 0.0F));

		PartDefinition gafa = partdefinition.addOrReplaceChild("gafa", CubeListBuilder.create().texOffs(56, 58).addBox(
				-1.0F, -53.0F, -7.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition tavukayagı = partdefinition.addOrReplaceChild("tavukayagı",
				CubeListBuilder.create().texOffs(0, 54)
						.addBox(4.0F, -12.0F, -8.0F, 6.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(0, 40)
						.addBox(-7.0F, -12.0F, -8.0F, 6.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 24.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
			float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay,
			float red, float green, float blue, float alpha) {
		ayak.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		kanca.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		gövdesel.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		süspansiyon.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		kol.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		gafa.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		tavukayagı.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}
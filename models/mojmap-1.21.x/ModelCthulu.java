// Made with Blockbench 5.1.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class ModelCthulu<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "cthulu"), "main");
	private final ModelPart cthulurightfoot;
	private final ModelPart cthululeftfoot;
	private final ModelPart cthululeftknee;
	private final ModelPart cthulurightknee;
	private final ModelPart cthulurightupperleg;
	private final ModelPart cthululeftupperleg;
	private final ModelPart cthulubody;
	private final ModelPart cthulurighthand;
	private final ModelPart cthulurightfingers;
	private final ModelPart cthulurightarm;
	private final ModelPart cthululeftarm;
	private final ModelPart cthululefthand;
	private final ModelPart cthulurightfingers2;
	private final ModelPart cthuluspike;
	private final ModelPart cthulutail;
	private final ModelPart cthuluhead;
	private final ModelPart cthulubeard;
	private final ModelPart cthulurightwing;
	private final ModelPart cthululeftwing;

	public ModelCthulu(ModelPart root) {
		this.cthulurightfoot = root.getChild("cthulurightfoot");
		this.cthululeftfoot = root.getChild("cthululeftfoot");
		this.cthululeftknee = root.getChild("cthululeftknee");
		this.cthulurightknee = root.getChild("cthulurightknee");
		this.cthulurightupperleg = root.getChild("cthulurightupperleg");
		this.cthululeftupperleg = root.getChild("cthululeftupperleg");
		this.cthulubody = root.getChild("cthulubody");
		this.cthulurighthand = root.getChild("cthulurighthand");
		this.cthulurightfingers = this.cthulurighthand.getChild("cthulurightfingers");
		this.cthulurightarm = root.getChild("cthulurightarm");
		this.cthululeftarm = root.getChild("cthululeftarm");
		this.cthululefthand = root.getChild("cthululefthand");
		this.cthulurightfingers2 = this.cthululefthand.getChild("cthulurightfingers2");
		this.cthuluspike = root.getChild("cthuluspike");
		this.cthulutail = root.getChild("cthulutail");
		this.cthuluhead = root.getChild("cthuluhead");
		this.cthulubeard = this.cthuluhead.getChild("cthulubeard");
		this.cthulurightwing = root.getChild("cthulurightwing");
		this.cthululeftwing = root.getChild("cthululeftwing");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition cthulurightfoot = partdefinition.addOrReplaceChild("cthulurightfoot",
				CubeListBuilder.create().texOffs(76, 101)
						.addBox(0.0F, -3.0F, 0.0F, 5.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(30, 83)
						.addBox(0.0F, -14.0F, 0.0F, 5.0F, 11.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-8.0F, 24.0F, -4.0F));

		PartDefinition cube_r1 = cthulurightfoot
				.addOrReplaceChild("cube_r1",
						CubeListBuilder.create().texOffs(36, 110).addBox(-1.0F, -2.0F, -4.0F, 2.0F, 2.0F, 5.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(5.0F, 0.0F, 0.0F, 0.0F, -0.48F, 0.0F));

		PartDefinition cube_r2 = cthulurightfoot
				.addOrReplaceChild("cube_r2",
						CubeListBuilder.create().texOffs(110, 83).addBox(-1.0F, -2.0F, -4.0F, 2.0F, 2.0F, 5.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(2.0F, 0.0F, 0.0F, 0.0F, 0.0873F, 0.0F));

		PartDefinition cube_r3 = cthulurightfoot
				.addOrReplaceChild("cube_r3",
						CubeListBuilder.create().texOffs(50, 110).addBox(-1.0F, -2.0F, -4.0F, 2.0F, 2.0F, 5.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.8727F, 0.0F));

		PartDefinition cthululeftfoot = partdefinition.addOrReplaceChild("cthululeftfoot",
				CubeListBuilder.create().texOffs(96, 101)
						.addBox(0.0F, -3.0F, 0.0F, 5.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(50, 85)
						.addBox(0.0F, -14.0F, 0.0F, 5.0F, 11.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offset(5.0F, 24.0F, -4.0F));

		PartDefinition cube_r4 = cthululeftfoot
				.addOrReplaceChild("cube_r4",
						CubeListBuilder.create().texOffs(112, 109).addBox(-1.0F, -2.0F, -4.0F, 2.0F, 2.0F, 5.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(5.0F, 0.0F, 0.0F, 0.0F, -0.48F, 0.0F));

		PartDefinition cube_r5 = cthululeftfoot
				.addOrReplaceChild("cube_r5",
						CubeListBuilder.create().texOffs(0, 112).addBox(-1.0F, -2.0F, -4.0F, 2.0F, 2.0F, 5.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(2.0F, 0.0F, 0.0F, 0.0F, 0.0873F, 0.0F));

		PartDefinition cube_r6 = cthululeftfoot
				.addOrReplaceChild("cube_r6",
						CubeListBuilder.create().texOffs(110, 90).addBox(-1.0F, -2.0F, -4.0F, 2.0F, 2.0F, 5.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.8727F, 0.0F));

		PartDefinition cthululeftknee = partdefinition.addOrReplaceChild("cthululeftknee",
				CubeListBuilder.create().texOffs(64, 113)
						.addBox(-1.0F, -2.0F, 0.0F, 5.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(36, 101)
						.addBox(-1.0F, -6.0F, -5.0F, 5.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offset(6.0F, 10.0F, -2.0F));

		PartDefinition cube_r7 = cthululeftknee.addOrReplaceChild("cube_r7",
				CubeListBuilder.create().texOffs(54, 117).addBox(0.0F, -3.0F, -1.5F, 1.0F, 1.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.0F, -2.0F, -5.0F, 0.3052F, 0.0416F, -0.0131F));

		PartDefinition cube_r8 = cthululeftknee
				.addOrReplaceChild("cube_r8",
						CubeListBuilder.create().texOffs(72, 47).addBox(0.0F, -2.0F, -1.0F, 1.0F, 1.0F, 2.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(1.0F, 0.0F, 4.0F, 0.48F, 0.0F, 0.0F));

		PartDefinition cube_r9 = cthululeftknee
				.addOrReplaceChild("cube_r9",
						CubeListBuilder.create().texOffs(94, 12).addBox(-1.0F, -5.0F, -2.0F, 5.0F, 5.0F, 5.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.6109F, 0.0F, 0.0F));

		PartDefinition cthulurightknee = partdefinition.addOrReplaceChild("cthulurightknee",
				CubeListBuilder.create().texOffs(80, 113)
						.addBox(-1.0F, -2.0F, 0.0F, 5.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(56, 101)
						.addBox(-1.0F, -6.0F, -5.0F, 5.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-7.0F, 10.0F, -2.0F));

		PartDefinition cube_r10 = cthulurightknee.addOrReplaceChild("cube_r10",
				CubeListBuilder.create().texOffs(118, 0).addBox(0.0F, -3.0F, -1.5F, 1.0F, 1.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.0F, -2.0F, -5.0F, 0.3052F, 0.0416F, -0.0131F));

		PartDefinition cube_r11 = cthulurightknee
				.addOrReplaceChild("cube_r11",
						CubeListBuilder.create().texOffs(72, 50).addBox(0.0F, -2.0F, -1.0F, 1.0F, 1.0F, 2.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(1.0F, 0.0F, 4.0F, 0.48F, 0.0F, 0.0F));

		PartDefinition cube_r12 = cthulurightknee
				.addOrReplaceChild("cube_r12",
						CubeListBuilder.create().texOffs(100, 60).addBox(-1.0F, -5.0F, -2.0F, 5.0F, 5.0F, 5.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.6109F, 0.0F, 0.0F));

		PartDefinition cthulurightupperleg = partdefinition.addOrReplaceChild("cthulurightupperleg", CubeListBuilder
				.create().texOffs(18, 96).addBox(-8.0F, -22.0F, -6.0F, 5.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition cube_r13 = cthulurightupperleg.addOrReplaceChild("cube_r13",
				CubeListBuilder.create().texOffs(96, 113).addBox(-1.0F, -1.5F, -2.5F, 2.0F, 1.0F, 5.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.0F, -29.0F, 0.0F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r14 = cthulurightupperleg.addOrReplaceChild("cube_r14",
				CubeListBuilder.create().texOffs(0, 96).addBox(-2.0F, -11.0F, -1.0F, 4.0F, 11.0F, 5.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.0F, -29.0F, -1.0F, -0.3712F, 0.1313F, 0.3244F));

		PartDefinition cube_r15 = cthulurightupperleg.addOrReplaceChild("cube_r15",
				CubeListBuilder.create().texOffs(64, 110).addBox(-1.0F, -2.0F, 0.11F, 5.0F, 2.0F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.0F, -20.0F, -7.0F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r16 = cthulurightupperleg.addOrReplaceChild("cube_r16",
				CubeListBuilder.create().texOffs(70, 85).addBox(-1.0F, -11.0F, -4.0F, 5.0F, 11.0F, 5.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.0F, -19.0F, -3.0F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cthululeftupperleg = partdefinition.addOrReplaceChild("cthululeftupperleg", CubeListBuilder
				.create().texOffs(114, 16).addBox(-8.0F, -22.0F, -6.0F, 5.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(13.0F, 24.0F, 0.0F));

		PartDefinition cube_r17 = cthululeftupperleg.addOrReplaceChild("cube_r17",
				CubeListBuilder.create().texOffs(108, 46).addBox(-1.0F, -1.5F, -2.5F, 3.0F, 1.0F, 5.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.0F, -29.0F, 0.0F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r18 = cthululeftupperleg.addOrReplaceChild("cube_r18",
				CubeListBuilder.create().texOffs(18, 99).addBox(-2.0F, -11.0F, -1.0F, 4.0F, 11.0F, 5.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.0F, -30.0F, -1.0F, -0.3444F, -0.1925F, -0.49F));

		PartDefinition cube_r19 = cthululeftupperleg.addOrReplaceChild("cube_r19",
				CubeListBuilder.create().texOffs(114, 19).addBox(-1.0F, -2.0F, 0.11F, 5.0F, 2.0F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.0F, -20.0F, -7.0F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r20 = cthululeftupperleg.addOrReplaceChild("cube_r20",
				CubeListBuilder.create().texOffs(90, 85).addBox(-1.0F, -11.0F, -4.0F, 5.0F, 11.0F, 5.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.0F, -19.0F, -3.0F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cthulubody = partdefinition.addOrReplaceChild("cthulubody",
				CubeListBuilder.create().texOffs(42, 35)
						.addBox(-4.0F, -53.0F, 1.0F, 9.0F, 15.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(42, 23)
						.addBox(-7.0F, -59.0F, 1.0F, 15.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition cthulurighthand = partdefinition.addOrReplaceChild("cthulurighthand", CubeListBuilder.create(),
				PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition cube_r21 = cthulurighthand.addOrReplaceChild("cube_r21",
				CubeListBuilder.create().texOffs(0, 57).addBox(-5.0F, -2.0F, -6.0F, 6.0F, 3.0F, 11.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-20.0F, -39.0F, 2.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r22 = cthulurighthand.addOrReplaceChild("cube_r22",
				CubeListBuilder.create().texOffs(78, 60).addBox(-1.0F, -2.0F, -2.0F, 6.0F, 3.0F, 5.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-24.0F, -41.0F, 2.0F, -0.5672F, 0.0F, 0.0F));

		PartDefinition cthulurightfingers = cthulurighthand.addOrReplaceChild("cthulurightfingers",
				CubeListBuilder.create(), PartPose.offset(-27.0F, -37.0F, -4.0F));

		PartDefinition cube_r23 = cthulurightfingers.addOrReplaceChild("cube_r23",
				CubeListBuilder.create().texOffs(106, 42).addBox(-1.0F, -2.0F, -1.0F, 8.0F, 2.0F, 2.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(5.0F, 0.0F, 1.0F, 2.4232F, 1.5148F, 2.5031F));

		PartDefinition cube_r24 = cthulurightfingers.addOrReplaceChild("cube_r24",
				CubeListBuilder.create().texOffs(108, 56).addBox(-0.5F, -2.0F, -1.0F, 7.0F, 2.0F, 2.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.0F, 0.0F, 1.0F, 2.9718F, 1.351F, 3.055F));

		PartDefinition cube_r25 = cthulurightfingers.addOrReplaceChild("cube_r25",
				CubeListBuilder.create().texOffs(108, 52).addBox(-1.0F, -2.0F, -1.0F, 7.0F, 2.0F, 2.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(7.0F, 0.0F, 1.0F, 0.1214F, 1.2618F, 0.1948F));

		PartDefinition cube_r26 = cthulurightfingers
				.addOrReplaceChild("cube_r26",
						CubeListBuilder.create().texOffs(116, 101).addBox(0.0F, -2.0F, -1.0F, 3.0F, 2.0F, 2.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.6109F, 0.0F));

		PartDefinition cube_r27 = cthulurightfingers
				.addOrReplaceChild("cube_r27",
						CubeListBuilder.create().texOffs(110, 97).addBox(-1.0F, -2.0F, -1.0F, 4.0F, 2.0F, 2.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(8.0F, 0.0F, 2.0F, 0.0F, 0.4363F, 0.0F));

		PartDefinition cthulurightarm = partdefinition.addOrReplaceChild("cthulurightarm",
				CubeListBuilder.create().texOffs(84, 22)
						.addBox(9.0F, -7.0F, -5.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(106, 34)
						.addBox(-1.0F, -2.0F, -5.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-19.0F, -30.0F, 6.0F));

		PartDefinition cube_r28 = cthulurightarm
				.addOrReplaceChild("cube_r28",
						CubeListBuilder.create().texOffs(56, 0).addBox(-13.0F, -3.0F, -1.0F, 14.0F, 6.0F, 5.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, 0.0F, 0.0F, -1.309F));

		PartDefinition cube_r29 = cthulurightarm.addOrReplaceChild("cube_r29",
				CubeListBuilder.create().texOffs(0, 71).addBox(-10.0F, -3.0F, -2.0F, 11.0F, 6.0F, 6.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(10.0F, -4.0F, -3.0F, 0.0F, 0.0F, -0.48F));

		PartDefinition cthululeftarm = partdefinition.addOrReplaceChild("cthululeftarm",
				CubeListBuilder.create().texOffs(94, 0)
						.addBox(9.0F, -7.0F, -5.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(108, 22)
						.addBox(-1.0F, -2.0F, -5.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(22.0F, -31.0F, 4.0F, 2.9983F, 0.1164F, 2.965F));

		PartDefinition cube_r30 = cthululeftarm
				.addOrReplaceChild("cube_r30",
						CubeListBuilder.create().texOffs(56, 11).addBox(-13.0F, -3.0F, -1.0F, 14.0F, 6.0F, 5.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, 0.0F, 0.0F, -1.309F));

		PartDefinition cube_r31 = cthululeftarm.addOrReplaceChild("cube_r31",
				CubeListBuilder.create().texOffs(72, 35).addBox(-10.0F, -3.0F, -2.0F, 11.0F, 6.0F, 6.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(10.0F, -4.0F, -3.0F, -0.0436F, 0.0F, -0.48F));

		PartDefinition cthululefthand = partdefinition.addOrReplaceChild("cthululefthand", CubeListBuilder.create(),
				PartPose.offset(48.0F, 20.0F, 5.0F));

		PartDefinition cube_r32 = cthululefthand.addOrReplaceChild("cube_r32",
				CubeListBuilder.create().texOffs(34, 69).addBox(-5.0F, -2.0F, -6.0F, 6.0F, 3.0F, 11.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-20.0F, -39.0F, 2.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r33 = cthululefthand.addOrReplaceChild("cube_r33",
				CubeListBuilder.create().texOffs(100, 70).addBox(-1.0F, -2.0F, -2.0F, 6.0F, 3.0F, 5.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-24.0F, -41.0F, 2.0F, -0.5672F, 0.0F, 0.0F));

		PartDefinition cthulurightfingers2 = cthululefthand.addOrReplaceChild("cthulurightfingers2",
				CubeListBuilder.create(), PartPose.offset(-27.0F, -37.0F, -4.0F));

		PartDefinition cube_r34 = cthulurightfingers2.addOrReplaceChild("cube_r34",
				CubeListBuilder.create().texOffs(108, 30).addBox(-1.0F, -2.0F, -1.0F, 8.0F, 2.0F, 2.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(5.0F, 0.0F, 1.0F, 2.4232F, 1.5148F, 2.5031F));

		PartDefinition cube_r35 = cthulurightfingers2.addOrReplaceChild("cube_r35",
				CubeListBuilder.create().texOffs(94, 109).addBox(-0.5F, -2.0F, -1.0F, 7.0F, 2.0F, 2.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.0F, 0.0F, 1.0F, 2.9718F, 1.351F, 3.055F));

		PartDefinition cube_r36 = cthulurightfingers2.addOrReplaceChild("cube_r36",
				CubeListBuilder.create().texOffs(76, 109).addBox(-1.0F, -2.0F, -1.0F, 7.0F, 2.0F, 2.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(7.0F, 0.0F, 1.0F, 0.1214F, 1.2618F, 0.1948F));

		PartDefinition cube_r37 = cthulurightfingers2
				.addOrReplaceChild("cube_r37",
						CubeListBuilder.create().texOffs(116, 105).addBox(0.0F, -2.0F, -1.0F, 3.0F, 2.0F, 2.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.6109F, 0.0F));

		PartDefinition cube_r38 = cthulurightfingers2
				.addOrReplaceChild("cube_r38",
						CubeListBuilder.create().texOffs(114, 12).addBox(-1.0F, -2.0F, -1.0F, 4.0F, 2.0F, 2.0F,
								new CubeDeformation(0.0F)),
						PartPose.offsetAndRotation(8.0F, 0.0F, 2.0F, 0.0F, 0.4363F, 0.0F));

		PartDefinition cthuluspike = partdefinition.addOrReplaceChild("cthuluspike",
				CubeListBuilder.create().texOffs(34, 57)
						.addBox(0.0F, -51.0F, 7.0F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(38, 117)
						.addBox(0.0F, -47.0F, 7.0F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(46, 117)
						.addBox(0.0F, -43.0F, 7.0F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(34, 62)
						.addBox(0.0F, -54.0F, 7.0F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition cthulutail = partdefinition.addOrReplaceChild("cthulutail", CubeListBuilder.create()
				.texOffs(100, 78).addBox(-3.0F, -40.0F, 6.0F, 7.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition cube_r39 = cthulutail.addOrReplaceChild("cube_r39",
				CubeListBuilder.create().texOffs(42, 56).addBox(-3.0F, -2.0F, 0.0F, 7.0F, 2.0F, 11.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -30.0F, 26.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r40 = cthulutail.addOrReplaceChild("cube_r40",
				CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -2.0F, -1.0F, 7.0F, 2.0F, 21.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -38.0F, 9.0F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cthuluhead = partdefinition.addOrReplaceChild("cthuluhead", CubeListBuilder.create()
				.texOffs(68, 69).addBox(-3.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, -36.0F, 3.0F));

		PartDefinition cthulubeard = cthuluhead.addOrReplaceChild("cthulubeard",
				CubeListBuilder.create().texOffs(18, 115)
						.addBox(-5.0F, -2.0F, 0.0F, 1.0F, 12.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 115)
						.addBox(-3.0F, -2.0F, 0.0F, 1.0F, 12.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(26, 115)
						.addBox(-1.0F, -2.0F, 0.0F, 1.0F, 12.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(14, 112)
						.addBox(-7.0F, -2.0F, 0.0F, 1.0F, 12.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(4.0F, -3.0F, -5.0F));

		PartDefinition cube_r41 = cthulubeard.addOrReplaceChild("cube_r41",
				CubeListBuilder.create().texOffs(34, 117)
						.addBox(-1.0F, -2.0F, 0.0F, 1.0F, 12.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(114, 116)
						.addBox(-3.0F, -2.0F, 0.0F, 1.0F, 12.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(110, 116)
						.addBox(-5.0F, -2.0F, 0.0F, 1.0F, 12.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(30, 115)
						.addBox(-7.0F, -2.0F, 0.0F, 1.0F, 12.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3054F, 0.0F, 0.0F));

		PartDefinition cthulurightwing = partdefinition.addOrReplaceChild("cthulurightwing",
				CubeListBuilder.create().texOffs(0, 23)
						.addBox(-7.0F, -10.0F, -1.0F, 21.0F, 17.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(78, 47)
						.addBox(-14.0F, -13.0F, -1.0F, 15.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-15.0F, -38.0F, 8.0F));

		PartDefinition cthululeftwing = partdefinition.addOrReplaceChild("cthululeftwing",
				CubeListBuilder.create().texOffs(0, 40)
						.addBox(-7.0F, -10.0F, -1.0F, 21.0F, 17.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(0, 83)
						.addBox(-14.0F, -13.0F, -1.0F, 15.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(16.0F, -38.0F, 8.0F, 0.0F, 3.0543F, 0.0F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
			float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay,
			float red, float green, float blue, float alpha) {
		cthulurightfoot.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		cthululeftfoot.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		cthululeftknee.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		cthulurightknee.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		cthulurightupperleg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		cthululeftupperleg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		cthulubody.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		cthulurighthand.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		cthulurightarm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		cthululeftarm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		cthululefthand.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		cthuluspike.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		cthulutail.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		cthuluhead.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		cthulurightwing.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		cthululeftwing.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}
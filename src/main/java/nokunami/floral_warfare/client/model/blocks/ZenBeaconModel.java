package nokunami.floral_warfare.client.model.blocks;// Made with Blockbench 5.1.3
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.RenderType;
import nokunami.floral_warfare.common.block.entity.ZenBeaconBlockEntity;
import org.jetbrains.annotations.NotNull;

public class ZenBeaconModel<T extends ZenBeaconBlockEntity> extends FWBlockEntityModel<T> {
	private final ModelPart base;
	private final ModelPart flower;
	private final ModelPart flowerhead;
	private final ModelPart petals;
	private final ModelPart petalNorth;
	private final ModelPart petalEast;
	private final ModelPart petalSouth;
	private final ModelPart petalWest;
	private final ModelPart fence;
	private final ModelPart group7;
	private final ModelPart group6;
	private final ModelPart group8;
	private final ModelPart group;

	public ZenBeaconModel(ModelPart root) {
        super(RenderType::entityCutoutNoCull);
        base = root.getChild("base");
		flower = base.getChild("flower");
		flowerhead = flower.getChild("flowerhead");
		petals = flowerhead.getChild("petals");
		petalNorth = petals.getChild("petalNorth");
		petalEast = petals.getChild("petalEast");
		petalSouth = petals.getChild("petalSouth");
		petalWest = petals.getChild("petalWest");
		fence = base.getChild("fence");
		group7 = fence.getChild("group7");
		group6 = fence.getChild("group6");
		group8 = fence.getChild("group8");
		group = fence.getChild("group");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition base = partdefinition.addOrReplaceChild("base", CubeListBuilder.create().texOffs(0, 36).addBox(-8, 6, -8, 16, 2, 16)
		.texOffs(0, 20).addBox(-6, 2, -6, 12, 4, 12), PartPose.offset(0, 16, 0));

		PartDefinition flower = base.addOrReplaceChild("flower", CubeListBuilder.create().texOffs(30, 0).addBox(-2, -14, 0, 2, 8, 2), PartPose.offset(1, 8, -1));

		PartDefinition flowerhead = flower.addOrReplaceChild("flowerhead", CubeListBuilder.create().texOffs(0, 3).addBox(-2.5F, -14.5F, -0.5F, 3, 1, 3)
		.texOffs(12, 5).addBox(-4, -15, -2, 6, 1, 6), PartPose.ZERO);

		PartDefinition petals = flowerhead.addOrReplaceChild("petals", CubeListBuilder.create(), PartPose.ZERO);

		petals.addOrReplaceChild("petalNorth", CubeListBuilder.create().texOffs(12, 12).addBox(-3, -3, 0, 6, 3, 0), PartPose.offsetAndRotation(-1, -14, -2, 1.1781F, 0, 0));
		petals.addOrReplaceChild("petalEast", CubeListBuilder.create().texOffs(12, 12).addBox(-3, -3, 0, 6, 3, 0), PartPose.offsetAndRotation(-4, -14, 1, 1.1781F, 1.5708F, 0));
		petals.addOrReplaceChild("petalSouth", CubeListBuilder.create().texOffs(12, 12).addBox(-3, -3, 0, 6, 3, 0), PartPose.offsetAndRotation(-1, -14, 4, 1.1781F, 3.1416F, 0));
		petals.addOrReplaceChild("petalWest", CubeListBuilder.create().texOffs(12, 12).addBox(-3, -3, 0, 6, 3, 0), PartPose.offsetAndRotation(2, -14, 1, 1.1781F, -1.5708F, 0));

		PartDefinition fence = base.addOrReplaceChild("fence", CubeListBuilder.create(), PartPose.ZERO);

		fence.addOrReplaceChild("group7", CubeListBuilder.create()
				.texOffs(0, 0).mirror().addBox(4, -6, -7, 3, 12, 3).mirror(false)
				.texOffs(0, 15).addBox(-4, -4, -6, 8, 4, 1), PartPose.ZERO);

		PartDefinition group6 = fence.addOrReplaceChild("group6", CubeListBuilder.create().texOffs(0, 0).addBox(-7, -6, -7, 3, 12, 3), PartPose.ZERO);

		group6.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 15).addBox(-7.5F, -4, -0.5F, 8, 4, 1), PartPose.offsetAndRotation(-5.5F, 0, -3.5F, 0, 1.5708F, 0));
		
		fence.addOrReplaceChild("group8", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-7, -6, 4, 3, 12, 3)
				.texOffs(0, 15).mirror().addBox(-4, -4, 5, 8, 4, 1).mirror(false), PartPose.ZERO);

		PartDefinition group = fence.addOrReplaceChild("group", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(4, -6, 4, 3, 12, 3).mirror(false), PartPose.ZERO);
		group.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 15).mirror().addBox(-7.5F, -4, -0.5F, 8, 4, 1).mirror(false), PartPose.offsetAndRotation(5.5F, 0, -3.5F, 0, 1.5708F, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void renderToBuffer(@NotNull PoseStack poseStack, @NotNull VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		base.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	@Override
	public void setupAnim(T block, float ageInTicks, float partialTick) {

	}
}
package nokunami.floral_warfare.client.model.plants.basic;// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.common.entity.plants.basic.winter.WinterMelon;

public class WinterMelonModel<T extends WinterMelon> extends MelonPultModel<T> {

	public WinterMelonModel(ModelPart root) { super(root); }

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = createMesh();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition pultArmSeg = partdefinition.getChild("bone").getChild("stemBase").getChild("headBase").getChild("pultArm").getChild("pultArmSeg");
		pultArmSeg.addOrReplaceChild("hand", CubeListBuilder.create()
				.texOffs(48, 16).addBox(-5, -2, 0, 10, 8, 10)
				.texOffs(38, 34).addBox(-5, 2, 0, 10, 0, 10), PartPose.offsetAndRotation(0, -4, 1.5F, 1.0472F, 0, 0));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}
}
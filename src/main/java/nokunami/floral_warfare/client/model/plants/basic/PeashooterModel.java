package nokunami.floral_warfare.client.model.plants.basic;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.client.animations.PeashooterAnimation;
import nokunami.floral_warfare.client.model.FWModelType;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractPeashooterModel;
import nokunami.floral_warfare.common.entity.plants.basic.appease.Peashooter;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.model.plants.abstractModel.AbstractPeashooterModel.PeaPart.getPart;

public class PeashooterModel<T extends Peashooter> extends AbstractPeashooterModel<T> {
    private final ModelPart backLeaf1;

	public PeashooterModel(ModelPart root) {
        super(root);
        backLeaf1 = backLeaf.getChild("backLeaf1");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractPeashooterModel.createMesh(FWModelType.DEFAULT);
		PartDefinition partdefinition = meshdefinition.getRoot();
        
        PartDefinition backLeaf = getPart(partdefinition).backLeaf();
        backLeaf.addOrReplaceChild("backLeaf1", CubeListBuilder.create().texOffs(28, 6).addBox(-1.5F, -2, 0, 3, 2, 4), PartPose.offsetAndRotation(0, -4, 4, -0.7418F, 0, 0));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

    @Override
    public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        animate(entity.spawnAnim, PeashooterAnimation.spawnUnique, ageInTicks);
    }
}
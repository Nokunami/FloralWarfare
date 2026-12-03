package nokunami.floral_warfare.client.model.plants.basic;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.client.animations.entity.PeashooterAnimation;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.client.model.FWModelType;
import nokunami.floral_warfare.client.model.plants.abstractModel.AbstractPeashooterModel;
import nokunami.floral_warfare.common.entity.plants.basic.appease.Peashooter;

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
    public void keyFramedAnim(T entity, float ageInTicks) {
        super.keyFramedAnim(entity, ageInTicks);
        animate(entity.spawnAnim, PeashooterAnimation.spawnUnique, ageInTicks);
    }

    @Override
    public <R extends FWHierarchicalModel<?>> void copyTo(R model) {
        super.copyTo(model);
        if (model instanceof PeashooterModel<?> peaModel) {
            backLeaf1.visible = peaModel.backLeaf1.visible;
        }
    }
}
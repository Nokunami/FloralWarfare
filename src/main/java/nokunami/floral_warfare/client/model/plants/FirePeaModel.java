package nokunami.floral_warfare.client.model.plants;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import nokunami.floral_warfare.client.model.FWModelUtils;
import nokunami.floral_warfare.common.entity.living.plants.pepper.FirePea;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.model.FWModelUtils.noDeform;
import static nokunami.floral_warfare.client.model.ModelPartUtils.setPart;

public class FirePeaModel<T extends FirePea> extends AbstractPeashooterModel<T> {
    private final ModelPart backLeaf1;
    private final ModelPart backFire;

	public FirePeaModel(ModelPart root) {
        super(root);
        backLeaf1 = backLeaf.getChild("backLeaf1");
        backFire = backLeaf.getChild("backFire");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = AbstractPeashooterModel.createMesh();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition backLeaf = partdefinition.getChild("bone").getChild("stemBase").getChild("stem").getChild("head").getChild("backLeaf");
        PartDefinition backLeaf1 = backLeaf.addOrReplaceChild("backLeaf1", CubeListBuilder.create(), PartPose.offset(0, -4, 4));

        backLeaf1.addOrReplaceChild("cube_r1", CubeListBuilder.create()
                .texOffs(28, 6).addBox(-1.5F, -2, 0, 3, 2, 4, noDeform), PartPose.rotation(-0.7418F, 0, 0));

        backLeaf.addOrReplaceChild("backFire", CubeListBuilder.create()
                .texOffs(30, 18).mirror().addBox(-3, -8, 4, 6, 9, 1, noDeform).mirror(false)
                .texOffs(26, 12).addBox(-3, -8, 1, 6, 3, 3, noDeform), PartPose.ZERO);

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

    @Override
    public void resetPosRot() {
        super.resetPosRot();
        setPart(backLeaf1).pos(0, -4, 4);
        setPart(backFire).zero();
    }
}
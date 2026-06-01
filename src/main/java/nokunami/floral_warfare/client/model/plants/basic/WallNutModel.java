package nokunami.floral_warfare.client.model.plants.basic;

import com.google.common.collect.ImmutableList;
import net.minecraft.client.model.HeadedModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.client.animations.WallNutAnimation;
import nokunami.floral_warfare.client.model.FWHierarchicalModel;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.WallNut;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class WallNutModel<T extends WallNut> extends FWHierarchicalModel<T> implements HeadedModel {
    private final ModelPart bone;
    private final ModelPart body;
    private final ModelPart face;
    private final ModelPart faceBlink;
    private final ModelPart pupils;
    private final ModelPart leftPupil;
    private final ModelPart rightPupil;

	public WallNutModel(ModelPart root) {
        super(root);
        bone = root.getChild("bone");
        body = bone.getChild("body");
        face = body.getChild("face");
        faceBlink = body.getChild("faceBlink");
        pupils = body.getChild("pupils");
        leftPupil = pupils.getChild("leftPupil");
        rightPupil = pupils.getChild("rightPupil");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

        PartDefinition body = bone.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-6, -8, -5, 12, 16, 10)
                .texOffs(0, 26).addBox(-5, -7, -3, 10, 14, 6), PartPose.offset(0, -8, 0));
        body.addOrReplaceChild("face", CubeListBuilder.create().texOffs(44, 0).addBox(-5, -4, 0, 10, 7, 0), PartPose.offset(0, -3, -5.05F));
        body.addOrReplaceChild("faceBlink", CubeListBuilder.create().texOffs(44, 7).addBox(-5, -4, 0, 10, 7, 0), PartPose.offset(0, -3, -5.05F));

        PartDefinition pupils = body.addOrReplaceChild("pupils", CubeListBuilder.create(), PartPose.offset(0, -4, -5));
        pupils.addOrReplaceChild("leftPupil", CubeListBuilder.create().texOffs(44, 14).addBox(-2, -1, -0.1F, 4, 3, 0), PartPose.offset(3, 0, 0));
        pupils.addOrReplaceChild("rightPupil", CubeListBuilder.create().texOffs(44, 17).addBox(-2, -1, -0.1F, 4, 3, 0), PartPose.offset(-3, 0, 0));

        return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        // Credits: Crops and Corpses WallNutModel
        Vec3 leftEyeOrigin = new Vec3(3, 0, 0);
        Vec3 rightEyeOrigin = new Vec3(-3, 0, 0);
        Vec3 lookTarget = Vec3.directionFromRotation(headPitch, netHeadYaw);
        float eyeY = Mth.clamp((float) (-1 / lookTarget.z * lookTarget.y + leftEyeOrigin.y), -1, 1);

//        leftPupil.setPos(Mth.clamp((float) (2 / lookTarget.z * lookTarget.x + leftEyeOrigin.x), 3, 4), eyeY, 0);
//        rightPupil.setPos(Mth.clamp((float) (2 / lookTarget.z * lookTarget.x + rightEyeOrigin.x), -4, -3), eyeY, 0);

        leftPupil.setPos(Mth.clamp((float) (2 / lookTarget.z * lookTarget.x + leftEyeOrigin.x), 2, 5), eyeY, 0);
        rightPupil.setPos(Mth.clamp((float) (2 / lookTarget.z * lookTarget.x + rightEyeOrigin.x), -5, -2), eyeY, 0);

        animate(entity.idleAnim, WallNutAnimation.idle, !entity.isBeingPushed() ? 0 : 1);
	}

    @Override public @NotNull ModelPart getHead() { return body; }

    @Override
    public void extraAnim(T entity, FWModelProperties properties) {
        float partialTick = properties.partialTick();
        float ageInTicks = properties.ageInTicks();
        float limbSwing = properties.limbSwing();
        float limbSwingAmount = properties.limbSwingAmount();
        float bodyRot = properties.bodyRotation();
        float bodyRotAmount = properties.bodyRotationAmount();
        float fall = properties.fall();
    }

    @Override public List<ModelPart> blinkParts() { return ImmutableList.of(faceBlink); }

    @Override
    public void blink(T entity, float partialTick) {
        super.blink(entity, partialTick);
        face.visible = !entity.blink;
        pupils.visible = !entity.blink;
    }
}
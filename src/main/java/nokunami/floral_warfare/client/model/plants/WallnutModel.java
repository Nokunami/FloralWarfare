package nokunami.floral_warfare.client.model.plants;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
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

import static nokunami.floral_warfare.client.model.ModelPartUtils.*;

public class WallnutModel<T extends WallNut> extends FWHierarchicalModel<T> implements HeadedModel {
    private final ModelPart bone;
    private final ModelPart body;
    private final ModelPart pupils;
    private final ModelPart leftPupil;
    private final ModelPart rightPupil;

	public WallnutModel(ModelPart root) {
        bone = root.getChild("bone");
        body = bone.getChild("body");
        pupils = body.getChild("pupils");
        leftPupil = pupils.getChild("leftPupil");
        rightPupil = pupils.getChild("rightPupil");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 24, 0));

        PartDefinition body = bone.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-6, -8, -5, 12, 16, 10, noDeform)
                .texOffs(0, 26).addBox(-5, -7, -3, 10, 14, 6, noDeform), PartPose.offset(0, -8, 0));

        PartDefinition pupils = body.addOrReplaceChild("pupils", CubeListBuilder.create(), PartPose.offset(0, -3, -5));
        pupils.addOrReplaceChild("leftPupil", CubeListBuilder.create().texOffs(32, 30).addBox(-2, -2, -0.1F, 4, 4, 0, noDeform), PartPose.offset(3, 0, 0));
        pupils.addOrReplaceChild("rightPupil", CubeListBuilder.create().texOffs(32, 26).addBox(-2, -2, -0.1F, 4, 4, 0, noDeform), PartPose.offset(-3, 0, 0));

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

//        leftPupil.setPos(Mth.clamp((float) (2 / lookTarget.z * lookTarget.x + leftEyeOrigin.x), (eyeY > 0 ? 3 : 2), (eyeY < 0 ? 4 : 5)), eyeY, 0);
//        rightPupil.setPos(Mth.clamp((float) (2 / lookTarget.z * lookTarget.x + rightEyeOrigin.x), (eyeY < 0 ? -4 : -5), (eyeY > 0 ? -3 : -2)), eyeY, 0);
        animate(entity.idleAnim, WallNutAnimation.idle, !entity.isBeingPushed() ? 0 : 1);
	}

	@Override
	public void renderToBuffer(@NotNull PoseStack poseStack, @NotNull VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

    @Override public @NotNull ModelPart root() { return bone; }

    @Override public @NotNull ModelPart getHead() { return body; }

    @Override
    public void resetPosRot(float partialTicks, T entity) {
        setBone(bone);
        setPart(body).pos(0, -8, 0);
        setPart(pupils).pos(0, -3, -5);
        setPart(leftPupil).pos(3, 0, 0);
        setPart(rightPupil).pos(-3, 0, 0);
    }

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
}
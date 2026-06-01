package nokunami.floral_warfare.api.client;

import com.google.common.collect.ImmutableList;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelPart;

public interface IArmorWearer {

    void translateToHead(ModelPart part, PoseStack poseStack);
    void translateToChest(ModelPart part, PoseStack poseStack);
    void translateToArms(ModelPart part, PoseStack poseStack);
    void translateToLegs(ModelPart part, PoseStack poseStack);

    default Iterable<ModelPart> headList() { return ImmutableList.of(); }
    default Iterable<ModelPart> bodyList() { return ImmutableList.of(); }
    default Iterable<ModelPart> leftArmList() { return ImmutableList.of(); }
    default Iterable<ModelPart> rightArmList() { return ImmutableList.of(); }
    default Iterable<ModelPart> leftLegList() { return ImmutableList.of(); }
    default Iterable<ModelPart> rightLegList() { return ImmutableList.of(); }
}

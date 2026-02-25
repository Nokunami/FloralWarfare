package nokunami.floral_warfare.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.HeadedModel;

public interface ZombieHeadedModel extends HeadedModel {

    void translateToHead(PoseStack pPoseStack);
}

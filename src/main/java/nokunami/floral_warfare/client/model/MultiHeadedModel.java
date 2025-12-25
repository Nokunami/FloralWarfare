package nokunami.floral_warfare.client.model;

import net.minecraft.client.model.geom.ModelPart;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;

public interface MultiHeadedModel {

    ModelPart root();

    <P extends BasePlant> void extraHeadAnimations(P entity, float partialTick, boolean shouldSit);
}

package nokunami.floral_warfare.api.client;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public interface ThreeHeadedModel extends TwoHeadedModel {
    ModelPart getThirdHead();
}

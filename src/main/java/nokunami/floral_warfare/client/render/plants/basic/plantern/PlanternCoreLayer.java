package nokunami.floral_warfare.client.render.plants.basic.plantern;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import nokunami.floral_warfare.client.model.plants.basic.PlanternModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.Plantern;
import org.jetbrains.annotations.NotNull;

public class PlanternCoreLayer<T extends Plantern> extends RenderLayer<T, PlanternModel<T>> {

    public PlanternCoreLayer(RenderLayerParent<T, PlanternModel<T>> pRenderer) {
        super(pRenderer);
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!entity.isInvisible()) {
            renderColoredCutoutModel(this.getParentModel(), FWTextureUtils.PLANTERN[1], poseStack, buffer, LightTexture.FULL_BRIGHT, entity, 1, 1, 1);
        }
    }
}

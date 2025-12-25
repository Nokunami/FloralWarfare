package nokunami.floral_warfare.client.render.plants.firePea;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import nokunami.floral_warfare.client.model.plants.FirePeaModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.common.entity.living.plants.pepper.FirePea;
import org.jetbrains.annotations.NotNull;

public class FirePeaEmissiveLayer<T extends FirePea> extends RenderLayer<T, FirePeaModel<T>> {

    public FirePeaEmissiveLayer(RenderLayerParent<T, FirePeaModel<T>> pRenderer) {
        super(pRenderer);
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!(entity.isInvisible() || entity.isWet())) {
            renderColoredCutoutModel(this.getParentModel(), FWTextureUtils.FIREPEA_EMISSIVE, poseStack, buffer, LightTexture.FULL_BRIGHT, entity, 1, 1, 1);
        }
    }
}

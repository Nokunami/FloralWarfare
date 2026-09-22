package nokunami.floral_warfare.client.render.entity.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HeadedModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.LivingEntity;
import nokunami.floral_warfare.api.client.ModelGetter;
import nokunami.floral_warfare.api.common.zombieTypes.IZombotany;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import org.jetbrains.annotations.NotNull;

public class ZombotanyPlantLayer<T extends LivingEntity & IZombotany, M extends EntityModel<T>> extends RenderLayer<T, M> {

    public ZombotanyPlantLayer(RenderLayerParent<T, M> pRenderer) {
        super(pRenderer);
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!entity.isInvisible() && entity.getPlantType() != null) {
            var plantType = entity.getPlantType();
            var plant = plantType.create(entity.level());
            var model = ModelGetter.getModelFromType(plantType, entity.level());
            if (plant instanceof BasePlant basePlant && model instanceof HeadedModel headedModel) {
                var vc = buffer.getBuffer(model.renderType(FWTextureUtils.defaultPlant(basePlant)));
                headedModel.getHead().render(poseStack, vc, packedLight, OverlayTexture.NO_OVERLAY);
            }
        }
    }
}

package nokunami.floral_warfare.client.render.plants.sunflower;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import nokunami.floral_warfare.client.model.plants.basic.SunflowerModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.Sunflower;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_DEPRESSED;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_SAD;

public class SunflowerFaceLayer<T extends Sunflower> extends RenderLayer<T, SunflowerModel<T>> {

    public SunflowerFaceLayer(RenderLayerParent<T, SunflowerModel<T>> renderer) { super(renderer); }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, @NotNull T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!(entity.isInvisible() || entity.isPlantBaby())) {
//            boolean producingSun = (entity.getActTick() > entity.getDefaultDelay() - (entity.getStartAnimDelay() + 5) || entity.brightnessLayer > 0) && entity.isProducingSun();
//            boolean producingSun1 = entity.getActTick() > entity.getDefaultDelay() - (entity.getStartAnimDelay() + 5) && entity.isProducingSun();
            boolean producingSun = entity.getActTick() <= entity.getStartAnimDelay() && entity.isProducingSun();
            boolean producingSun1 = entity.getActTick() <= entity.getPostAnimDelay() && entity.isProducingSun();
            int blink = entity.isPlantAlive() && entity.isBlinking() && !producingSun ? 1 : 0;
//            int i = !entity.isPlantAlive() ? 11 : entity.isPlantSleeping() ? 9 : entity.isMood(IS_SAD) || entity.isMood(IS_DEPRESSED) ? (producingSun1 ? 8 : producingSun ? 7 : 3) : (producingSun1 ? 6 : producingSun ? 5 : 1);
            int i = !entity.isPlantAlive() ? 9 : entity.isPlantSleeping() ? 7 : entity.getMood(IS_SAD) || entity.getMood(IS_DEPRESSED) ? (producingSun1 ? 6 : producingSun ? 5 : 4) : (producingSun1 ? 3 : producingSun ? 2 : 1);

//            renderColoredCutoutModel(getParentModel(), FWTextureUtils.sunflower(i + blink), poseStack, buffer, packedLight, entity, 1, 1, 1);
            renderColoredCutoutModel(getParentModel(), FWTextureUtils.sunflowerFace(entity), poseStack, buffer, packedLight, entity, 1, 1, 1);
        }
    }
}

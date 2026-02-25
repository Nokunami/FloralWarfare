package nokunami.floral_warfare.client.render.plants.sunflower;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.client.model.plants.SunflowerModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.Sunflower;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.FloralWarfare.id;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_DEPRESSED;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_SAD;

public class SunflowerFaceLayer<T extends Sunflower> extends RenderLayer<T, SunflowerModel<T>> {
    public static ResourceLocation texture(int value, boolean shouldBlink, int sun) {
//        String base = value == 4 ? "_closed_1" : value == 3 ? "_closed_0" : value == 2 ? "_depressed" : value == 1 ? "_sad" : "_base";
        String base = value == 2 ? (sun > 0 ? "_sad" : "_depressed") : value == 1 ? "_sad" : sun > 0 ? "happy" : "";
        String blink = (value == 3 || value == 4) ? ".png" : shouldBlink ? "_blink.png" : ".png";
        return id("textures/entity/plants/sunflower/sunflower" + base + blink);
    }

    public SunflowerFaceLayer(RenderLayerParent<T, SunflowerModel<T>> renderer) {
        super(renderer);
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, @NotNull T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!entity.isInvisible()) {
            boolean producingSun = (entity.getActTick() > entity.getDefaultActionDelay() - (entity.getAnimDelay() + 5) || entity.brightnessLayer > 0) && entity.isProducingSun();
            boolean producingSun1 = entity.getActTick() > entity.getDefaultActionDelay() - (entity.getAnimDelay() + 5) && entity.isProducingSun();
//            int i = entity.getMood(IS_DEPRESSED) ? 2 : /*producingSun ? 3 :*/ entity.getMood(IS_SAD) ? (entity.isPlantSleeping() ?  : 1) : 0;
//            boolean blink = !entity.canPerformActions() || entity.blink;
//            renderColoredCutoutModel(getParentModel(), texture(i, blink, 0), poseStack, buffer, packedLight, entity, 1, 1, 1);
            int blink = entity.isPlantAlive() && entity.blink && !producingSun ? 1 : 0;
            int i = !entity.isPlantAlive() ? 11 : entity.isPlantSleeping() ? 9 : entity.isMood(IS_SAD) || entity.isMood(IS_DEPRESSED) ? (producingSun1 ? 8 : producingSun ? 7 : 3) : (producingSun1 ? 6 : producingSun ? 5 : 1);

            renderColoredCutoutModel(getParentModel(), FWTextureUtils.sunflower(i + blink), poseStack, buffer, packedLight, entity, 1, 1, 1);
        }
    }
}

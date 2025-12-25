package nokunami.floral_warfare.client.render.plants.sunflower;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.client.model.plants.SunflowerModel;
import nokunami.floral_warfare.common.entity.living.plants.enlighten.Sunflower;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.FloralWarfare.FWResLoc;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_DEPRESSED;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_SAD;

@OnlyIn(Dist.CLIENT)
public class SunflowerEyesLayer<T extends Sunflower> extends RenderLayer<T, SunflowerModel<T>> {
    public static ResourceLocation eyes(int value, boolean shouldBlink) {
        String base = value == 4 ? "_closed_1" : value == 3 ? "_closed_0" : value == 2 ? "_depressed" : value == 1 ? "_sad" : "_base";
        String blink = (value == 3 || value == 4) ? ".png" : shouldBlink ? "_blink.png" : ".png";
        return FWResLoc("textures/entity/plants/sunflower/sunflower_eye" + base + blink);
    }

    public SunflowerEyesLayer(RenderLayerParent<T, SunflowerModel<T>> pRenderer) {
        super(pRenderer);
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, @NotNull T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!entity.isInvisible()) {
            boolean producingSun = (entity.getSunDelay() > entity.getDefaultSunDelay() - (entity.getSunAnim() + 5) || entity.brightnessLayer > 0) && entity.isProducingSun();
            int i = entity.getMood(IS_DEPRESSED) ? 2 : producingSun ? 3 : entity.getMood(IS_SAD) ? 1 : 0;
            boolean blink = !entity.isPlantAlive() || entity.isPlantSleeping() || entity.blink;
            renderColoredCutoutModel(this.getParentModel(), eyes(i, blink), poseStack, buffer, packedLight, entity, 1, 1, 1);
        }
    }
}

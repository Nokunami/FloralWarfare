package nokunami.floral_warfare.client.render.plants.sunflower;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.FloralWarfare;
import nokunami.floral_warfare.client.model.plants.basic.SunflowerModel;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.Sunflower;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.FloralWarfare.fwId;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_DEPRESSED;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_SAD;

@OnlyIn(Dist.CLIENT)
public class SunflowerMouthLayer<T extends Sunflower> extends RenderLayer<T, SunflowerModel<T>> {
    public static ResourceLocation mouth(int value) {
        String base = value == 6 ? "_open_1" : value == 5 ? "_open_0" : value == 4 ? "_frown" :  value == 3 ? "_sleep_1" :  value == 2 ? "_sleep_0" : value == 1 ? "_sad" : "_base";
        return FloralWarfare.fwId("textures/entity/plants/sunflower/sunflower_mouth" + base + ".png");
    }

    public SunflowerMouthLayer(RenderLayerParent<T, SunflowerModel<T>> pRenderer) {
        super(pRenderer);
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, @NotNull T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!entity.isInvisible()) {
            boolean producingSun = entity.getActTick() > entity.getDefaultDelay() - (entity.getStartAnimDelay() + 5) && entity.isProducingSun();
            int i = !entity.isPlantAlive() ? (entity.deathTime < 10 ? 6 : 4) : entity.isPlantSleeping() ? (entity.isBlinking() ? 3 : 2) : entity.getMood(IS_DEPRESSED) ? 4 : entity.getMood(IS_SAD) ? 1 : (producingSun ? 5 : 0);
            renderColoredCutoutModel(this.getParentModel(), mouth(i), poseStack, buffer, packedLight, entity, 1, 1, 1);
        }
    }
}

package nokunami.floral_warfare.client.render.plants.curendula;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.client.model.plants.MendingSunflowerModel;
import nokunami.floral_warfare.common.entity.living.plants.reinforce.Curendula;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.FloralWarfare.FWResLoc;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_DEPRESSED;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_SAD;

@OnlyIn(Dist.CLIENT)
public class CureNdulaMouthLayer<T extends Curendula> extends RenderLayer<T, MendingSunflowerModel<T>> {
    public static ResourceLocation mouth(int value) {
        String base = value == 4 ? "_frown" :  value == 3 ? "_sleep_1" :  value == 2 ? "_sleep_0" : value == 1 ? "_sad" : "_base";
        return FWResLoc("textures/entity/plants/mending_sunflower/mending_sunflower_mouth" + base + ".png");
    }

    public CureNdulaMouthLayer(RenderLayerParent<T, MendingSunflowerModel<T>> pRenderer) {
        super(pRenderer);
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, @NotNull T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!entity.isInvisible()) {
            int i = !entity.isPlantAlive() ? 4 : entity.isPlantSleeping() ? (entity.blink ? 3 : 2) : entity.getMood(IS_DEPRESSED) ? 4 : entity.getMood(IS_SAD) ? 1 : 0;
            renderColoredCutoutModel(this.getParentModel(), mouth(i), poseStack, buffer, packedLight, entity, 1, 1, 1);
        }
    }
}

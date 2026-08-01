package nokunami.floral_warfare.client.render.plants.curendula;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.FloralWarfare;
import nokunami.floral_warfare.client.model.plants.basic.CurendulaModel;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.Curendula;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.FloralWarfare.fwId;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_DEPRESSED;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_SAD;

@OnlyIn(Dist.CLIENT)
public class CureNdulaEyesLayer<T extends Curendula> extends RenderLayer<T, CurendulaModel<T>> {
    public static ResourceLocation eyes(int value, boolean shouldBlink) {
        String base = value == 2 ? "_depressed" : "_base";
        String blink = shouldBlink ? "_blink.png" : ".png";
        return FloralWarfare.fwId("textures/entity/plants/cure_ndula/mending_sunflower_eye" + base + blink);
    }

    public CureNdulaEyesLayer(RenderLayerParent<T, CurendulaModel<T>> renderer) {
        super(renderer);
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, @NotNull T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!entity.isInvisible()) {
            int i = entity.getMood(IS_DEPRESSED) ? 2 : entity.getMood(IS_SAD) ? 1 : 0;
            boolean blink = !entity.isPlantAlive() || entity.isSleeping() || entity.isBlinking();
            renderColoredCutoutModel(this.getParentModel(), eyes(i, blink), poseStack, buffer, packedLight, entity, 1, 1, 1);
        }
    }
}

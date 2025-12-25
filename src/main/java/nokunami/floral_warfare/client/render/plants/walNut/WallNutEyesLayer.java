package nokunami.floral_warfare.client.render.plants.walNut;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.client.model.plants.WallnutModel;
import nokunami.floral_warfare.common.entity.living.plants.reinforce.WallNut;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.FloralWarfare.FWResLoc;

@OnlyIn(Dist.CLIENT)
public class WallNutEyesLayer<T extends WallNut> extends RenderLayer<T, WallnutModel<T>> {
    public static ResourceLocation eyes(int value, boolean shouldBlink) {
        String degradation = value == 2 ? "_heavily_damaged" : value == 1 ? "_damaged" : "";
        String blink = shouldBlink ? "_blink" : "_base";
        return FWResLoc("textures/entity/plants/wall_nut/wall_nut_eye" + blink + degradation + ".png");
    }

    public WallNutEyesLayer(RenderLayerParent<T, WallnutModel<T>> renderer) {
        super(renderer);
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, @NotNull T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!entity.isInvisible()) {
            int i = entity.getDegradationStage();
            boolean blink = !entity.isPlantAlive() || entity.isPlantSleeping() || entity.blink;
            renderColoredCutoutModel(this.getParentModel(), eyes(i, blink), poseStack, buffer, packedLight, entity, 1, 1, 1);
        }
    }
}

package nokunami.floral_warfare.client.render.plants.basic.explodeONut;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.FloralWarfare;
import nokunami.floral_warfare.client.model.plants.basic.WallNutModel;
import nokunami.floral_warfare.client.render.FWRenderType;
import nokunami.floral_warfare.common.entity.plants.basic.bombard.ExplodeONut;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.render.FWTextureUtils.getDefaultType;
import static nokunami.floral_warfare.client.render.FWTextureUtils.plant;

@OnlyIn(Dist.CLIENT)
public class ExplodeONutEmissiveLayer<T extends ExplodeONut> extends RenderLayer<T, WallNutModel<T>> {
    public static ResourceLocation eyes(int value, boolean shouldBlink) {
        String degradation = value == 2 ? "_heavily_damaged" : value == 1 ? "_damaged" : "";
        String blink = shouldBlink ? "_blink" : "_base";
        return FloralWarfare.fwId("textures/entity/plants/explode_o_nut/explode_o_nut_eye" + blink + degradation + ".png");
    }

    public ExplodeONutEmissiveLayer(RenderLayerParent<T, WallNutModel<T>> renderer) {
        super(renderer);
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, @NotNull T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!entity.isInvisible()) {
//            int i = entity.getCrackiness().ordinal();
//            boolean blink = !entity.canPerformActions() || entity.isBlinking();
//            renderColoredCutoutModel(getParentModel(), eyes(i, blink), poseStack, buffer, packedLight, entity, 1, 1, 1);
            var path = getDefaultType(entity);
            var core = buffer.getBuffer(FWRenderType.noShading(plant(path + "/" + path + "_core.png")));
            getParentModel().renderToBuffer(poseStack, core, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
        }
    }
}

package nokunami.floral_warfare.client.render.plants.potatoMine;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Enemy;
import nokunami.floral_warfare.client.model.plants.basic.PlanternModel;
import nokunami.floral_warfare.client.model.plants.basic.PotatoMineModel;
import nokunami.floral_warfare.client.render.FWRenderType;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.common.entity.plants.basic.bombard.PotatoMine;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.Plantern;
import org.jetbrains.annotations.NotNull;

import java.util.HashSet;
import java.util.Set;

import static nokunami.floral_warfare.client.render.FWTextureUtils.plant;

public class PotatoMineDetectorLayer<T extends PotatoMine> extends RenderLayer<T, PotatoMineModel<T>> {

    public PotatoMineDetectorLayer(RenderLayerParent<T, PotatoMineModel<T>> renderer) {
        super(renderer);
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!entity.isInvisible()) {
            var level = entity.level();

            Set<Mob> hitSet = new HashSet<>(level.getEntitiesOfClass(Mob.class, entity.getBoundingBox().inflate(10), c -> c instanceof Enemy || entity.getTarget() == c));
            if (entity.isPrimed()) {
                if (entity.detectorTick == 1) entity.delayTick = 1; else if (entity.detectorTick == 0) entity.delayTick = 0;
                float step = entity.detectorTick < 1 && entity.delayTick != 1 ? -0.1F : 0.1F;
                if (!hitSet.isEmpty()) {
                    for (Mob target : hitSet) {
                        float mobDist = Math.max(target.distanceTo(entity) / 10, 0.1F);
                        step = entity.detectorTick < 1 && entity.delayTick != 1 ? -mobDist : mobDist;
                    }
                }
                entity.detectorTick = Mth.clampedLerp(0, 1, entity.detectorTick + step);
                entity.detectorTickO = entity.detectorTick;
            }
            float tick = (float) Mth.lerp(partialTick, entity.detectorTickO, entity.detectorTick);

//            renderColoredCutoutModel(getParentModel(), plant("potato_mine/potato_mine" + (entity.isBaby() ? "_baby" : "") +"_detector.png"), poseStack, buffer, LightTexture.FULL_BRIGHT, entity, 1, 1, 1);

            VertexConsumer vertexConsumer = buffer.getBuffer(FWRenderType.noShading(plant("potato_mine/potato_mine" + (entity.isBaby() ? "_baby" : "") +"_detector.png")));
            getParentModel().renderToBuffer(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, tick);
        }
    }
}

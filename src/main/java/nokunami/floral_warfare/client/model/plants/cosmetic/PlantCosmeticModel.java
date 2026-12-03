package nokunami.floral_warfare.client.model.plants.cosmetic;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.NotNull;

import java.util.function.Function;

public abstract class PlantCosmeticModel<T extends LivingEntity> extends EntityModel<T> {
    private final ModelPart root;

    public PlantCosmeticModel(ModelPart rootPart) { this(rootPart, RenderType::entityCutoutNoCull); }
    public PlantCosmeticModel(ModelPart rootPart, Function<ResourceLocation, RenderType> renderType) {
        super(renderType);
        root = rootPart;
    }

    @Override public void setupAnim(@NotNull T entity, float pLimbSwing, float pLimbSwingAmount, float pAgeInTicks, float pNetHeadYaw, float pHeadPitch) { }

    @Override public void renderToBuffer(@NotNull PoseStack poseStack, @NotNull VertexConsumer consumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        root.render(poseStack, consumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
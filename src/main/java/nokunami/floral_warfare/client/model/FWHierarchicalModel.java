package nokunami.floral_warfare.client.model;

import com.google.common.collect.ImmutableList;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import nokunami.floral_warfare.api.client.IFloralWarfareModel;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.function.Function;

public class FWHierarchicalModel<T extends LivingEntity> extends HierarchicalModel<T> implements IFloralWarfareModel<T> {
    private final ModelPart root;

    public FWHierarchicalModel(ModelPart rootPart) { this(rootPart, RenderType::entityCutoutNoCull); }

    public FWHierarchicalModel(ModelPart rootPart, Function<ResourceLocation, RenderType> renderTypeFunction) {
        super(renderTypeFunction);
        root = rootPart;
    }

    @Override
    public void setupAnim(@NotNull T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        mathAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, false);
        keyFramedAnim(entity, ageInTicks);
    }

    public void setupInvertedAnim(@NotNull T entity, FWModelProperties properties) {
        float ageInTicks = properties.ageInTicks();
        extraAnim(entity, properties, true);
        mathAnim(entity, properties.limbSwing(), properties.limbSwingAmount(), ageInTicks, properties.netHeadYaw, properties.headPitch, true);
        keyFramedAnim(entity, ageInTicks);
    }

    public void mathAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, boolean invert) {
    }

    public void keyFramedAnim(T entity, float ageInTicks) {
    }

    @Override public @NotNull ModelPart root() { return root; }

    public void extraAnim(T entity, FWModelProperties properties, boolean invert) {
        root().getAllParts().forEach(ModelPart::resetPose);
//        float partialTick = properties.partialTick();
//        float ageInTicks = properties.ageInTicks();
//        float limbSwing = properties.limbSwing();
//        float limbSwingAmount = properties.limbSwingAmount();
//        float bodyRot = properties.bodyRotation();
//        float bodyRotAmount = properties.bodyRotationAmount();
//        float fall = properties.fall();
    }

    public List<ModelPart> blinkParts() { return ImmutableList.of(); }

    public void blink(T entity, float partialTick) {
        if (!blinkParts().isEmpty() && entity instanceof AbstractPlant plant) {
            blinkParts().forEach(p -> p.visible = plant.isBlinking() || !plant.isPlantAlive() || plant.isPlantSleeping());
        }
    }

    public <R extends FWHierarchicalModel<?>> void copyTo(R model) { root.visible = model.root().visible; }
}
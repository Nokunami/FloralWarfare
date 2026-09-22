package nokunami.floral_warfare.client.render.entity;

import com.google.common.collect.Lists;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import nokunami.floral_warfare.common.entity.projectile.AbstractPlantProjectile;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public abstract class PlantProjectileRenderer<T extends AbstractPlantProjectile, M extends EntityModel<T>> extends EntityRenderer<T> implements RenderLayerParent<T, M> {
    protected M model;
    protected final List<RenderLayer<T, M>> layers = Lists.newArrayList();

    public PlantProjectileRenderer(EntityRendererProvider.Context context, M model) {
        super(context);
        this.model = model;
    }

    public boolean renderProjectile(T entity) { return entity.renderProjectile(); }

    public final boolean addLayer(RenderLayer<T, M> layer) { return layers.add(layer); }

    @Override public @NotNull M getModel() { return model; }

    @Override
    public void render(@NotNull T entity, float entityYaw, float partialTick, @NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight) {

        for(RenderLayer<T, M> renderlayer : layers) {
            renderlayer.render(poseStack, buffer, packedLight, entity, packedLight, 0, partialTick, 0, 0, 0);
        }
        super.render(entity, entityYaw, partialTick, poseStack, buffer, packedLight);
    }
}
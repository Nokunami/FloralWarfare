package nokunami.floral_warfare.client.render.plants.basic;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.api.client.IFWModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.KernelPultModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyKernelPultModel;
import nokunami.floral_warfare.client.render.entity.AgeablePlantRenderer;
import nokunami.floral_warfare.client.render.entity.BabyModelProvider;
import nokunami.floral_warfare.common.entity.plants.basic.arma.KernelPult;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.render.FWTextureUtils.genericPlant;

@OnlyIn(Dist.CLIENT)
public class KernelPultRenderer<T extends KernelPult> extends AgeablePlantRenderer<T, KernelPultModel<T>> {

    public KernelPultRenderer(EntityRendererProvider.Context context) {
        super(context, new KernelPultModel<>(context.bakeLayer(FWModelLayers.KERNEL_PULT)), 0.5F);
    }

    @Override public @NotNull ResourceLocation getTextureLocation(@NotNull T entity) { return genericPlant(entity); }

    @Override
    public IFWModelProvider<T, KernelPultModel<T>> getCustomModel(T entity, EntityRendererProvider.Context context) {
        return new BabyModelProvider<>(new BabyKernelPultModel<>(context));
    }
}

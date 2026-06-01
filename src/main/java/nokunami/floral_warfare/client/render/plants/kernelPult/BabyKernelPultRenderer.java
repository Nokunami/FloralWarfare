package nokunami.floral_warfare.client.render.plants.kernelPult;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.api.client.IAgeableModelProvider;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyKernelPultModel;
import nokunami.floral_warfare.common.entity.plants.basic.arma.KernelPult;

import java.util.Optional;

public class BabyKernelPultRenderer<T extends KernelPult, M extends EntityModel<T>> implements IAgeableModelProvider<T, M> {
    protected final BabyKernelPultModel<T> babyModel;

    public BabyKernelPultRenderer(EntityRendererProvider.Context context) {
        babyModel = new BabyKernelPultModel<>(context.bakeLayer(FWModelLayers.KERNEL_PULT_BABY));
    }

    @Override
    public Optional<M> getModel(T entity) {
//        if (entity.isPlantBaby()) return (Optional<M>) Optional.of(babyModel);
//        return Optional.empty();
        return entity.isPlantBaby() ? (Optional<M>) Optional.of(babyModel) : Optional.empty();
    }
}
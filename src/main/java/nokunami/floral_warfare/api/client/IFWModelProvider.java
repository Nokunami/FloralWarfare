package nokunami.floral_warfare.api.client;

import net.minecraft.client.model.EntityModel;
import net.minecraft.world.entity.LivingEntity;

import java.util.Optional;
import java.util.function.Supplier;

public interface IFWModelProvider<T extends LivingEntity, M extends EntityModel<T>> {

    Optional<M> getModel(T entity);

    default M getModel(T entity, Supplier<? extends M> defaultModel) {
        return getModel(entity).orElseGet(defaultModel);
    }
}

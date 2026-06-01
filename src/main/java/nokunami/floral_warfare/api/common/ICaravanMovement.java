package nokunami.floral_warfare.api.common;

import net.minecraft.world.entity.LivingEntity;

import javax.annotation.Nullable;

public interface ICaravanMovement {

    default void leaveCaravan() {
        if (getCaravanHead() != null) getCaravanHead().setCaravanTail(null);
        setCaravanHead(null);
    }

    default  <T extends LivingEntity & ICaravanMovement> void joinCaravan(T caravanHead) {
        setCaravanHead(caravanHead);
        setCaravanTail((T) this);
    }

    default boolean hasCaravanTail() {
        return getCaravanTail() != null;
    }

    default boolean inCaravan() {
        return getCaravanHead() != null;
    }

    @Nullable <T extends LivingEntity & ICaravanMovement> T getCaravanHead();
    <T extends LivingEntity & ICaravanMovement> void setCaravanHead(T t);

    @Nullable <T extends LivingEntity & ICaravanMovement> T getCaravanTail();
    <T extends LivingEntity & ICaravanMovement> void setCaravanTail(T t);
}

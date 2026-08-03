package nokunami.floral_warfare.api.common;

import nokunami.floral_warfare.common.capability.hiding.PlantHiding;

public interface IHidablePlant {

//    @Deprecated
//    default boolean isHiding() {
//        return false;
//    }

//    @Deprecated
//    default void shouldHide(boolean hide) { }

    PlantHiding getHidingCap();
}

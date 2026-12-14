package nokunami.floral_warfare.api.common;

import nokunami.floral_warfare.common.capability.lunarPower.ConcealMintPowered;

public interface IConcealMint {

    default boolean isEmpowered() { return getConcealMint().isEmpowered(); }
//    @Deprecated default void setEmpowered(boolean power) { }

    ConcealMintPowered getConcealMint();

//    default void checkConcealMints(AbstractPlant plant) {
//        if (!plant.level().isClientSide()) {
//            List<BasePlant> toEmpower = plant.level().getEntitiesOfClass(BasePlant.class, new AABB(plant.blockPosition()).inflate(5), p -> p instanceof IConcealMint && p != plant);
//            for (BasePlant plant1 : toEmpower) {
//                var concealMint = ConcealMintPowered.instance(plant1);
//                if (concealMint != null) {
//                    concealMint.setEmpoweredSynced(true);
//                }
//            }
//        }
//    }
//
//    default void checkForMoonFlower(AbstractPlant plant) {
//        if (!plant.level().isClientSide()) {
//            if (plant.tickCount % 20 == 0) {
//                List<Moonflower> check = plant.level().getEntitiesOfClass(Moonflower.class, new AABB(plant.blockPosition()).inflate(5), p -> p != plant);
//                if (check.isEmpty()) getConcealMint().setEmpoweredSynced(false);
//            }
//        }
//    }
}

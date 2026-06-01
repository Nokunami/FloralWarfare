package nokunami.floral_warfare.api.common;

import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.common.capability.lunarPower.ConcealMintPowered;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.plants.basic.conceal.MoonFlower;

import java.util.List;

public interface IConcealMint {

    @Deprecated default boolean isEmpowered() { return false; }
    @Deprecated default void setEmpowered(boolean power) { }

    ConcealMintPowered getConcealMint();

    default void checkConcealMints(BasePlant plant) {
        List<BasePlant> toEmpower = plant.level().getEntitiesOfClass(BasePlant.class, new AABB(plant.blockPosition()).inflate(5), p -> p instanceof IConcealMint && p != plant);
        for (BasePlant plant1 : toEmpower) {
            if (plant1 instanceof IConcealMint concealMint) {
                concealMint.getConcealMint().setEmpowered(true);
            }
        }
    }

    default void checkForMoonFlower(BasePlant plant) {
        List<MoonFlower> check = plant.level().getEntitiesOfClass(MoonFlower.class, new AABB(plant.blockPosition()).inflate(5), p -> p != plant);
        if (check.isEmpty()) getConcealMint().setEmpowered(false);
    }
}

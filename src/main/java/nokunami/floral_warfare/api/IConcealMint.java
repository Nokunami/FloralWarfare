package nokunami.floral_warfare.api;

import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import nokunami.floral_warfare.common.entity.living.plants.conceal.MoonFlower;

import java.util.List;

public interface IConcealMint {

    default boolean isEmpowered() {
        return false;
    }

    void setEmpowered(boolean power);

    default void checkConcealMints(BasePlant plant) {
        List<BasePlant> toEmpower = plant.level().getEntitiesOfClass(BasePlant.class, new AABB(plant.blockPosition()).inflate(5), p -> p instanceof IConcealMint && p != plant);
        for (BasePlant plant1 : toEmpower) {
            if (plant1 instanceof IConcealMint concealMint) {
                concealMint.setEmpowered(true);
            }
        }
    }

    default void checkForMoonFlower(BasePlant plant) {
        List<MoonFlower> check = plant.level().getEntitiesOfClass(MoonFlower.class, new AABB(plant.blockPosition()).inflate(5), p -> p != plant);
        if (check.isEmpty()) this.setEmpowered(false);
    }
}

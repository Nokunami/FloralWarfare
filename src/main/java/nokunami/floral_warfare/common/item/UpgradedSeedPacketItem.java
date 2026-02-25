package nokunami.floral_warfare.common.item;

import net.minecraft.world.entity.EntityType;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;

import java.util.function.Supplier;

public class UpgradedSeedPacketItem extends SeedPacketItem {

    public UpgradedSeedPacketItem(Supplier<? extends EntityType<? extends AbstractPlant>> type, Supplier<? extends Integer> cooldown, Properties properties) {
        super(type, cooldown, properties);
    }
}
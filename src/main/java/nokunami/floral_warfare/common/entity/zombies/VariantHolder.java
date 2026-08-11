package nokunami.floral_warfare.common.entity.zombies;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractBrainMuncher;

import java.util.function.Supplier;

public class VariantHolder {
    public final Supplier<? extends EntityType<? extends AbstractBrainMuncher>> defaultType;
    Supplier<? extends Item> itemSup;
    String name;

    public VariantHolder(Supplier<? extends EntityType<? extends AbstractBrainMuncher>> type, Supplier<? extends Item> supplier, String id) {
        defaultType = type;
        itemSup = supplier;
        name = id;
    }
}

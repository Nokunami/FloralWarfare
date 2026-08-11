package nokunami.floral_warfare.common.entity.zombies;

import com.mojang.datafixers.util.Pair;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractBrainMuncher;

import javax.annotation.Nullable;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class ZombieHolder {
    public final Supplier<? extends EntityType<? extends AbstractBrainMuncher>> defaultType;
    final @Nullable List<Pair<EquipmentSlot, Supplier<Item>>> itemSup;

    public ZombieHolder(Supplier<? extends EntityType<? extends AbstractBrainMuncher>> type) {
        this(type, null);
    }
    public ZombieHolder(Supplier<? extends EntityType<? extends AbstractBrainMuncher>> type, @Nullable List<Pair<EquipmentSlot, Supplier<Item>>> suppliers) {
        defaultType = type;
        itemSup = suppliers;
    }

    public EntityType<? extends AbstractBrainMuncher> getZombie() {
        return defaultType.get();
    }

    public void apply(Entity entity) {
        if (itemSup != null) {
            itemSup.forEach(supplier -> {
                if (supplier != null)
                    entity.setItemSlot(supplier.getFirst(), new ItemStack(supplier.getSecond().get()));
            });
        }
    }

    public boolean match(AbstractBrainMuncher brainMuncher) {
        if (itemSup != null) {
            Map<EquipmentSlot, Supplier<Item>> map = itemSup.stream().collect(Collectors.toMap(Pair::getFirst, Pair::getSecond));
            for (EquipmentSlot slot : EquipmentSlot.values()) {
                ItemStack stackInMap = new ItemStack(map.getOrDefault(slot, () -> Items.AIR).get());
                ItemStack stackInZombie = brainMuncher.getItemBySlot(slot);
                if (!ItemStack.isSameItem(stackInMap, stackInZombie))
                    return false;
            }
        }
        return getZombie() == brainMuncher.getType();
    }
}

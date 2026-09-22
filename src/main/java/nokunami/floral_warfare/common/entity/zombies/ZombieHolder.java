package nokunami.floral_warfare.common.entity.zombies;

import com.google.common.collect.Maps;
import com.mojang.datafixers.util.Pair;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractBrainMuncher;
import nokunami.floral_warfare.common.item.GravePacketItem;
import nokunami.floral_warfare.common.item.SeedPacketItem;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import static nokunami.floral_warfare.common.entity.zombies.VariantHolder.ZOMBIE_VARIANTS;

public class ZombieHolder implements IZombieSpawner {
    public static final List<ZombieHolder> ZOMBIE_HOLDERS = new ArrayList<>();
    public static final Map<EntityType<? extends AbstractBrainMuncher>, ZombieHolder> ZOMBIES = Maps.newIdentityHashMap();
    public final Supplier<? extends EntityType<? extends AbstractBrainMuncher>> defaultType;
    final @Nullable List<Pair<EquipmentSlot, Supplier<Item>>> itemSup;

    public ZombieHolder(Supplier<? extends EntityType<? extends AbstractBrainMuncher>> type) {
        this(type, null);
    }
    public ZombieHolder(Supplier<? extends EntityType<? extends AbstractBrainMuncher>> type, @Nullable List<Pair<EquipmentSlot, Supplier<Item>>> suppliers) {
        defaultType = type;
        itemSup = suppliers;
        if (type != null) ZOMBIE_HOLDERS.add(this);
    }

    public @Nullable List<Pair<EquipmentSlot, Supplier<Item>>> getItemSup() { return itemSup; }

    @Override
    public EntityType<? extends AbstractBrainMuncher> getZombie() {
        return defaultType.get();
    }

    @Override
    public void applyEquipment(Entity entity) {
        if (itemSup != null) {
            itemSup.forEach(supplier -> {
                if (supplier != null)
                    entity.setItemSlot(supplier.getFirst(), new ItemStack(supplier.getSecond().get()));
            });
        }
    }

    @Override
    public boolean match(AbstractBrainMuncher brainMuncher) {
//        if (itemSup != null && getZombie() == brainMuncher.getType()) {
//            Map<EquipmentSlot, Supplier<Item>> map = itemSup.stream().collect(Collectors.toMap(Pair::getFirst, Pair::getSecond));
//            for (EquipmentSlot slot : EquipmentSlot.values()) {
//                ItemStack stackInMap = new ItemStack(map.getOrDefault(slot, () -> Items.AIR).get());
//                ItemStack stackInZombie = brainMuncher.getItemBySlot(slot);
//                if (!ItemStack.isSameItem(stackInMap, stackInZombie))
//                    return false;
//            }
//        }
//        return false;
        var holderZomb = getZombie();
        var zomb = brainMuncher.getType();
        if (holderZomb == zomb) {
//            if (itemSup != null) {
//                Map<EquipmentSlot, Supplier<Item>> map = itemSup.stream().collect(Collectors.toMap(Pair::getFirst, Pair::getSecond));
//                for (EquipmentSlot slot : EquipmentSlot.values()) {
//                    ItemStack stackInMap = new ItemStack(map.getOrDefault(slot, () -> Items.AIR).get());
//                    ItemStack stackInZombie = brainMuncher.getItemBySlot(slot);
//                    if (!ItemStack.isSameItem(stackInMap, stackInZombie))
//                        return false;
//                }
//            }
//            return true;

            var ret = ZOMBIE_VARIANTS.get(this);
            if (ret != null) {
                Map<EquipmentSlot, Supplier<Item>> map = ret.stream().collect(Collectors.toMap(Pair::getFirst, Pair::getSecond));
                for (EquipmentSlot slot : EquipmentSlot.values()) {
                    ItemStack stackInMap = new ItemStack(map.getOrDefault(slot, () -> Items.AIR).get());
                    ItemStack stackInZombie = brainMuncher.getItemBySlot(slot);
                    if (!ItemStack.isSameItem(stackInMap, stackInZombie))
                        return false;
                }
            }
            return true;
        }
        return false;
    }
}

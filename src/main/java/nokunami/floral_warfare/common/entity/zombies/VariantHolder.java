package nokunami.floral_warfare.common.entity.zombies;

import com.google.common.collect.Maps;
import com.mojang.datafixers.util.Pair;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractBrainMuncher;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class VariantHolder implements IZombieSpawner {
    public static final List<ZombieHolder> ZOMBIE_VARIANT_HOLDERS = new ArrayList<>();
    public static final Map<ZombieHolder, List<Pair<EquipmentSlot, Supplier<Item>>>> ZOMBIE_VARIANTS = Maps.newIdentityHashMap();
    public final IZombieSpawner holder;
    final @Nullable List<Pair<EquipmentSlot, Supplier<Item>>> itemSup;

    public VariantHolder(IZombieSpawner zombieHolder, @Nullable List<Pair<EquipmentSlot, Supplier<Item>>> supplier) {
        holder = zombieHolder;
        itemSup = supplier;
    }

    public @Nullable List<Pair<EquipmentSlot, Supplier<Item>>> getItemSup() { return itemSup; }

    @Override public EntityType<? extends AbstractBrainMuncher> getZombie() { return holder.getZombie(); }

    @Override public void applyEquipment(Entity entity) {
        if (itemSup != null) {
            itemSup.forEach(supplier -> {
                if (supplier != null)
                    entity.setItemSlot(supplier.getFirst(), new ItemStack(supplier.getSecond().get()));
            });
        }
    }

    @Override
    public boolean match(AbstractBrainMuncher brainMuncher) {
        return false;
    }
}
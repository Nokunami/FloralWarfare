package nokunami.floral_warfare.common.entity.zombies;

import com.mojang.datafixers.util.Pair;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractBrainMuncher;

import javax.annotation.Nullable;
import java.util.List;
import java.util.function.Supplier;

public interface IZombieSpawner {

    @Nullable List<Pair<EquipmentSlot, Supplier<Item>>> getItemSup();

    EntityType<? extends AbstractBrainMuncher> getZombie();

    void applyEquipment(Entity entity);

    boolean match(AbstractBrainMuncher brainMuncher);
}

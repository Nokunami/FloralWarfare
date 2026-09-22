package nokunami.floral_warfare.common.gardenOps.rewrite.mobGroup;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import nokunami.floral_warfare.api.common.raid.IFWRaider;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractBrainMuncher;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class BasicRaiderInstance extends AbstractRaiderInstance {
    List<Supplier<? extends Item>> equipments = new ArrayList<>();

    public BasicRaiderInstance(Supplier<? extends EntityType<? extends AbstractBrainMuncher>> raider, int cost, int minWaveToAppear) {
        super(raider, cost, minWaveToAppear);
    }

    public BasicRaiderInstance addEquipment(Supplier<? extends Item> supplier) {
        equipments.add(supplier);
        return this;
    }

    @Override
    protected <T extends Mob & IFWRaider> void addEquipmentToZombie(T raider) {
        equipments.forEach(supplier -> raider.equipItemIfPossible(new ItemStack(supplier.get())));
    }
}

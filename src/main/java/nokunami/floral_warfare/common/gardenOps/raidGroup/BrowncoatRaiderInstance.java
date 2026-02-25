package nokunami.floral_warfare.common.gardenOps.raidGroup;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import nokunami.floral_warfare.common.entity.zombies.AbstractBrainMuncher;

import java.util.function.Supplier;

public class BrowncoatRaiderInstance extends AbstractRaiderInstance {
    Item hat;

    public BrowncoatRaiderInstance(Supplier<EntityType<? extends AbstractBrainMuncher>> raider, int cost, int minWaveToAppear, Supplier<Item> helmet) {
        super(raider, cost, minWaveToAppear);
        hat = helmet.get();
    }

    @Override
    protected void addEquipmentToZombie(AbstractBrainMuncher zombie) {
        zombie.setItemSlot(EquipmentSlot.HEAD, new ItemStack(hat));
    }
}
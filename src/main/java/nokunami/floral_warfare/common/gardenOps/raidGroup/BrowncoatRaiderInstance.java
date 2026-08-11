package nokunami.floral_warfare.common.gardenOps.raidGroup;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractBrainMuncher;

import java.util.function.Supplier;

public class BrowncoatRaiderInstance extends AbstractRaiderInstance {
    Supplier<Item> hat;

    public BrowncoatRaiderInstance(Supplier<? extends EntityType<? extends AbstractBrainMuncher>> raider, int cost, int minWaveToAppear, Supplier<Item> helmet) {
        super(raider, cost, minWaveToAppear);
        hat = helmet;
    }

    @Override
    protected void addEquipmentToZombie(AbstractBrainMuncher zombie) {
        zombie.setItemSlot(EquipmentSlot.HEAD, new ItemStack(hat.get()));
    }
}
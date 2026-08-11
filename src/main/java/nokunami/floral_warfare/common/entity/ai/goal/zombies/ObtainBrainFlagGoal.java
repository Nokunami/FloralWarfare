package nokunami.floral_warfare.common.entity.ai.goal.zombies;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractBrainMuncher;
import nokunami.floral_warfare.common.gardenOps.GardenRaid;

import java.util.EnumSet;
import java.util.List;

public class ObtainBrainFlagGoal<T extends AbstractBrainMuncher> extends Goal {
    final T zombie;

    public ObtainBrainFlagGoal(T mob) {
        zombie = mob;
        setFlags(EnumSet.of(Goal.Flag.MOVE));
    }

    /**
     * Returns whether execution should begin. You can also read and cache any state necessary for execution in this
     * method as well.
     */
    public boolean canUse() {
        GardenRaid raid = zombie.getCurrentRaid();
        if (zombie.hasActiveRaid() && !zombie.getCurrentRaid().isOver() && zombie.canBeFlagHolder() && raid.getRaidGroup() != null && !ItemStack.matches(zombie.getItemBySlot(EquipmentSlot.MAINHAND), raid.getRaidGroup().getFlagItem())) {
            AbstractBrainMuncher raider = raid.getLeader(zombie.getWave());
            if (raider == null || !raider.isAlive()) {
                List<ItemEntity> list = zombie.level().getEntitiesOfClass(ItemEntity.class, zombie.getBoundingBox().inflate(16.0D, 8.0D, 16.0D), AbstractBrainMuncher.ALLOWED_ITEMS);
                if (!list.isEmpty()) {
                    return zombie.getNavigation().moveTo(list.get(0), 1.15F);
                }
            }

            return false;
        } else {
            return false;
        }
    }

    /**
     * Keep ticking a continuous task that has already been started
     */
    public void tick() {
        if (zombie.getNavigation().getTargetPos().closerToCenterThan(zombie.position(), 1.414D)) {
            List<ItemEntity> list = zombie.level().getEntitiesOfClass(ItemEntity.class, zombie.getBoundingBox().inflate(4.0D, 4.0D, 4.0D), AbstractBrainMuncher.ALLOWED_ITEMS);
            if (!list.isEmpty()) {
                zombie.canPickupItem(list.get(0));
            }
        }

    }
}

package nokunami.floral_warfare.api;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import nokunami.floral_warfare.common.item.SunPouchItem;
import nokunami.floral_warfare.common.registries.FWItems;

import java.util.ArrayList;
import java.util.List;

import static nokunami.floral_warfare.common.entity.MobUtil.playerInstaBuild;

public class SunGetter {

    public static boolean getSunFrom(Player player, int cost) {
        if (/*player.getAbilities().instabuild*/playerInstaBuild(player)) return true;
        if (getSunFromPouches(player, cost)) return true;
        else return getSunFromInv(player, cost);
    }

    public static boolean getSunFromPouches(Player player, int cost) {
        if (/*player.getAbilities().instabuild*/playerInstaBuild(player)) return true;
        ItemStack pouch = null;
        for (ItemStack stack : player.getInventory().items) {
            if (stack.getItem() instanceof SunPouchItem && pouch == null) pouch = stack;
        }
        if (pouch != null && SunPouchItem.getSun(pouch) >= cost) {
            SunPouchItem.removeSun(pouch, cost);
            return true;
        }
        return false;
    }

    public static boolean getSunFromInv(Player player, int cost) {
        ItemStack sun = new ItemStack(FWItems.SUN.get(), cost);
        if (/*player.getAbilities().instabuild*/playerInstaBuild(player)) return true;
        List<ItemStack> stacks = new ArrayList<>();
        for (ItemStack item : player.getInventory().items) {
            if (ItemStack.isSameItem(item, sun)) {
                stacks.add(item);
            }
        }
        if (stacks.stream().mapToInt(ItemStack::getCount).sum() >= sun.getCount()) {
            int count = sun.getCount();
            int iteration = 0;
            while (count > 0) {
                count -= stacks.get(iteration).getCount();
                player.getInventory().removeItem(player.getInventory().findSlotMatchingItem(stacks.get(iteration)), Math.min(sun.getCount(), stacks.get(iteration).getCount()));
                iteration++;
            }
            return true;
        }
        return false;
    }

    public static void decrementSun(Player player, int inv, int pouch) {
        decrementPouch(player, pouch);
        decrementInv(player, inv);
    }

    public static boolean decrementPouch(Player player, int amount) {
        if (/*player.getAbilities().instabuild*/playerInstaBuild(player)) return true;
        ItemStack pouch = null;
        for (ItemStack stack : player.getInventory().items) {
            if (stack.getItem() instanceof SunPouchItem) {
                if (SunPouchItem.getSun(stack) >= amount) {
                    pouch = stack;
                    break;
                }
            }
        }
        if (pouch != null) {
            SunPouchItem.removeSun(pouch, amount);
            return true;
        }
        return false;
    }

    public static boolean decrementInv(Player player, int amount) {
        ItemStack sun = new ItemStack(FWItems.SUN.get(), amount);
        if (/*player.getAbilities().instabuild*/playerInstaBuild(player)) return true;
        List<ItemStack> stacks = new ArrayList<>();
        for (ItemStack item : player.getInventory().items) {
            if (ItemStack.isSameItem(item, sun)) {
                stacks.add(item);
            }
        }
        if (stacks.stream().mapToInt(ItemStack::getCount).sum() >= sun.getCount()) {
            int count = sun.getCount();
            int iteration = 0;
            while (count > 0) {
                count -= stacks.get(iteration).getCount();
                player.getInventory().removeItem(player.getInventory().findSlotMatchingItem(stacks.get(iteration)), Math.min(sun.getCount(), stacks.get(iteration).getCount()));
                iteration++;
            }
            return true;
        }
        return false;
    }
}
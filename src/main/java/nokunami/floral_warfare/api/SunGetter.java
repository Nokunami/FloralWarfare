package nokunami.floral_warfare.api;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import nokunami.floral_warfare.common.item.SunPouchItem;
import nokunami.floral_warfare.common.registries.FWItems;

import java.util.ArrayList;
import java.util.List;

import static nokunami.floral_warfare.api.util.MobUtil.playerInstaBuild;

public class SunGetter {

    public static boolean enoughSunToPlant(Player player, int cost) {
        boolean instaBuild = playerInstaBuild(player);
        int sunFromPouch = getSunFromPouches(player);
        int sunFromInv = getSunFromInv(player);
        int totalSun = sunFromPouch + sunFromInv;
        int toBeDeducted = cost;
        if (totalSun >= cost) {
            if (!instaBuild) {
                toBeDeducted = decrementPouch1(player, toBeDeducted);
                toBeDeducted = decrementInv1(player, toBeDeducted);
            } else toBeDeducted -= cost;
            return toBeDeducted <= 0;
        }
        return instaBuild;
    }
    public static int getSunFromPlayer(Player player) {
        int sunFromPouch = getSunFromPouches(player);
        int sunFromInv = getSunFromInv(player);
        return sunFromPouch + sunFromInv;
    }
    public static int getSunFromPouches(Player player) {
        List<ItemStack> pouches = new ArrayList<>();
        int sun = 0;
        for (ItemStack stack : player.getInventory().items) {
            if (stack.getItem() instanceof SunPouchItem) pouches.add(stack);
        }
        for (ItemStack pouch : pouches) {
            sun += SunPouchItem.getSun(pouch);
        }
        return sun;
    }
    public static int getSunFromInv(Player player) {
        ItemStack sun = new ItemStack(FWItems.SUN.get());
        List<ItemStack> stacks = new ArrayList<>();
        for (ItemStack item : player.getInventory().items) {
            if (ItemStack.isSameItem(item, sun)) {
                stacks.add(item);
            }
        }
        return stacks.stream().mapToInt(ItemStack::getCount).sum();
    }

    public static int decrementPouch1(Player player, int amount) {
        List<ItemStack> pouches = new ArrayList<>();
        int toBeDeducted = amount;
        for (ItemStack stack : player.getInventory().items)
            if (stack.getItem() instanceof SunPouchItem) pouches.add(stack);
        for (ItemStack pouch : pouches) {
            if (toBeDeducted > 0) {
                int temp = toBeDeducted;
                toBeDeducted = Math.max(0, toBeDeducted - SunPouchItem.getSun(pouch));
                SunPouchItem.removeSun(pouch, temp);
            } else break;
        }
        return toBeDeducted;
    }
    public static int decrementInv1(Player player, int amount) {
        ItemStack sun = new ItemStack(FWItems.SUN.get(), amount);
        List<ItemStack> stacks = new ArrayList<>();
        int toBeDeducted = sun.getCount();
        for (ItemStack item : player.getInventory().items) {
            if (ItemStack.isSameItem(item, sun)) stacks.add(item);
        }
        var inv = player.getInventory();
        int iteration = 0;
        while (toBeDeducted > 0) {
            var currentStack = stacks.get(iteration);
            toBeDeducted -= currentStack.getCount();
            inv.removeItem(inv.findSlotMatchingItem(currentStack), Math.min(sun.getCount(), currentStack.getCount()));
            iteration++;
        }
        return toBeDeducted;
    }

    public static boolean getSunFrom(Player player, int cost) {
        if (playerInstaBuild(player)) return true;
        if (getSunFromPouches(player, cost)) return true;
        else return getSunFromInv(player, cost);
    }

    public static boolean getSunFromPouches(Player player, int cost) {
        if (playerInstaBuild(player)) return true;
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
        if (playerInstaBuild(player)) return true;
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
        if (playerInstaBuild(player)) return true;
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
        if (playerInstaBuild(player)) return true;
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
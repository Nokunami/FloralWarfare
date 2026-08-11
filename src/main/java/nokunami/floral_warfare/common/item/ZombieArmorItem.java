package nokunami.floral_warfare.common.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Equipable;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractBrainMuncher;
import nokunami.floral_warfare.common.registries.FWSounds;
import nokunami.floral_warfare.common.tag.FWItemTags;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class ZombieArmorItem extends Item implements Equipable {
    public EquipmentSlot slot;

    public ZombieArmorItem(int durability, EquipmentSlot slot, Properties properties) {
        super(properties.defaultDurability(durability));
        this.slot = slot;
    }

    @Override
    public @NotNull InteractionResult interactLivingEntity(@NotNull ItemStack stack, Player pPlayer, @NotNull LivingEntity target, @NotNull InteractionHand hand) {
        if (pPlayer.isCreative() && target instanceof AbstractBrainMuncher zombie && zombie.getItemBySlot(EquipmentSlot.HEAD).isEmpty()) {
            zombie.equipItemIfPossible(stack);
            return InteractionResult.SUCCESS;
        }
        return super.interactLivingEntity(stack, pPlayer, target, hand);
    }

    @Override
    public @NotNull EquipmentSlot getEquipmentSlot() {
        return slot;
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, @Nullable Level level, List<Component> tooltip, @NotNull TooltipFlag advanced) {
        tooltip.add(Component.translatableWithFallback("item.floral_warafre.zombie_armo_desc", "When zombies wear this, they think it protects them... probably won't work on you though.").withStyle(ChatFormatting.GRAY));
    }

    public SoundEvent getArmorDamageSound(ItemStack stack) {
        return stack.is(FWItemTags.BUCKETS) ? FWSounds.METAL_HIT.get() : FWSounds.PLASTIC_HIT.get();
    }
}

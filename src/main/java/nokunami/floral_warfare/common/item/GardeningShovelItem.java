package nokunami.floral_warfare.common.item;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.ForgeMod;
import net.minecraftforge.common.ToolAction;
import net.minecraftforge.common.ToolActions;
import nokunami.floral_warfare.common.tag.FWEntityTypeTags;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.UUID;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class GardeningShovelItem extends Item {
    protected static final UUID BASE_ATTACK_DAMAGE_UUID = UUID.fromString("CB3F55D3-645C-4F38-A497-9C13A33DB5CF");
    protected static final UUID BASE_ATTACK_SPEED_UUID = UUID.fromString("FA233E1C-4180-4865-B01B-BCCE9785ACA3");
    protected static final UUID BASE_ENTITY_RANGE_UUID = UUID.fromString("fe9a0369-7030-4a4a-a9c3-f7b54f4b1bfc");
    private final Multimap<Attribute, AttributeModifier> defaultModifiers;

    public GardeningShovelItem() {
        super(new Properties().stacksTo(1).defaultDurability(250).fireResistant());
        ImmutableMultimap.Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();
        builder.put(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_UUID, "Damage", 3, AttributeModifier.Operation.ADDITION));
        builder.put(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_UUID, "Speed", -3, AttributeModifier.Operation.ADDITION));
        builder.put(ForgeMod.ENTITY_REACH.get(), new AttributeModifier(BASE_ENTITY_RANGE_UUID, "Range", 1, AttributeModifier.Operation.ADDITION));
        this.defaultModifiers = builder.build();
    }

    @Override
    public Multimap<Attribute, AttributeModifier> getAttributeModifiers(EquipmentSlot slot, ItemStack stack) {
        return slot == EquipmentSlot.MAINHAND ? defaultModifiers : super.getAttributeModifiers(slot, stack);
    }

    @Override
    public boolean isValidRepairItem(ItemStack stack, @NotNull ItemStack itemStack) {
//        return super.isValidRepairItem(stack, itemStack);
        return stack.is(Items.IRON_INGOT);
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag advanced) {
        tooltip.add(Component.translatableWithFallback("item." + FWID + ".gardening_shovel_desc_1", "Lets you dig up a plant to make room for another plant.").withStyle(ChatFormatting.BLUE));
        tooltip.add(Component.translatableWithFallback("item." + FWID + ".gardening_shovel_desc_2", "Does not work on busy or tamed plants.").withStyle(ChatFormatting.RED));
    }

    @Override
    public boolean hurtEnemy(@NotNull ItemStack stack, LivingEntity target, @NotNull LivingEntity attacker) {
        if (target.onGround()) target.addDeltaMovement(target.getDeltaMovement().multiply(0.5, 2, 0.5));
        else target.addDeltaMovement(target.getDeltaMovement().multiply(1.5, 1, 1.5));
        stack.hurtAndBreak(1, attacker, attacker1 -> attacker1.broadcastBreakEvent(attacker1.getUsedItemHand()));
        target.playSound(SoundEvents.ANVIL_LAND, 0.5F, 0.75F);
        return super.hurtEnemy(stack, target, attacker);
    }

    @Override
    public @NotNull InteractionResult interactLivingEntity(@NotNull ItemStack stack, @NotNull Player player, @NotNull LivingEntity target, @NotNull InteractionHand hand) {
        if (!player.level().isClientSide) {
            if (target instanceof BasePlant p) {
                if (!(p.getTarget() != null || p.isPersistentPlant() || p.getOwner() != null)) {
                    p.discard();
                    SoundEvent soundEvent = FWSounds.PLANTING_ALT.get();
                    if (p.getType().is(FWEntityTypeTags.AQUATIC_PLANT)) soundEvent = FWSounds.PLANTING_AQUATIC.get();
                    player.level().playSound(null, player.blockPosition(), soundEvent, SoundSource.PLAYERS, 0.5F, 1.05F / (player.getRandom().nextFloat() * 0.2F + 0.95F));
                    stack.hurtAndBreak(1, player, player1 -> player1.broadcastBreakEvent(player1.getUsedItemHand()));
                    return InteractionResult.SUCCESS;
                } else {
                    player.displayClientMessage(Component.translatableWithFallback("item." + FWID + ".gardening_shovel_fail_reason", "This Plant is permanent").withStyle(ChatFormatting.GOLD), true);
                    player.level().playSound(null, player.blockPosition(), FWSounds.BUZZER.get(), SoundSource.PLAYERS, 0.5F, 1);
                    return InteractionResult.FAIL;
                }
            }
        }
        return super.interactLivingEntity(stack, player, target, hand);
    }

    @Override
    public boolean canPerformAction(ItemStack stack, ToolAction toolAction) {
        return ToolActions.DEFAULT_SHOVEL_ACTIONS.contains(toolAction)/* && ToolActions.DEFAULT_SHIELD_ACTIONS.contains(toolAction)*/;
    }
}

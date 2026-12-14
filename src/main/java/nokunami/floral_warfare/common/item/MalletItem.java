package nokunami.floral_warfare.common.item;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TieredItem;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentCategory;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import nokunami.floral_warfare.FloralWarfare;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.tag.FWEntityTypeTags;
import org.jetbrains.annotations.NotNull;

import java.util.HashSet;
import java.util.Set;
import java.util.function.Consumer;

import static nokunami.floral_warfare.api.util.MobUtil.playerInstaBuild;

public class MalletItem extends TieredItem implements Vanishable {
    private final double attackDamage;
    private final double chargedAttackDamage;
    private final Multimap<Attribute, AttributeModifier> defaultModifiers;

    private int swingTick;
    private int chargeTick;

    public MalletItem(Tier tier, double damage, double chargedDamage, float attackSpeed, Properties properties) {
        super(tier, properties);
        attackDamage = damage + tier.getAttackDamageBonus();
        chargedAttackDamage = chargedDamage;
        ImmutableMultimap.Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();
        builder.put(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_UUID, "Weapon modifier", attackDamage, AttributeModifier.Operation.ADDITION));
        builder.put(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_UUID, "Weapon modifier", attackSpeed, AttributeModifier.Operation.ADDITION));
        defaultModifiers = builder.build();
    }

    @Override
    public void initializeClient(@NotNull Consumer<IClientItemExtensions> consumer) {
        consumer.accept((IClientItemExtensions) FloralWarfare.PROXY.getCustomItemRenderer());
    }

    @Override
    public Multimap<Attribute, AttributeModifier> getAttributeModifiers(EquipmentSlot slot, ItemStack stack) {
        return slot == EquipmentSlot.MAINHAND ? defaultModifiers : super.getAttributeModifiers(slot, stack);
    }

    @Override
    public void releaseUsing(ItemStack stack, Level level, LivingEntity entity, int timeCharged) {
        if (!level.isClientSide()) {

            int i = this.getUseDuration(stack) - timeCharged;
            float f = getPowerForTime(i);
            float damage = (float) chargedAttackDamage;

            if (!((double) f < 0.1D)) {
                damage += stack.getEnchantmentLevel(Enchantments.POWER_ARROWS) * 8;
                damage *= f;
                for(Entity hitTarget : getEntityList(stack, level, entity))
                    if (hitTarget instanceof LivingEntity living) {
                        living.invulnerableTime = 0;
                        if (entity instanceof Player player) {
                            MobUtil.customHurt(living, level.damageSources().playerAttack(player), damage);
                        } else {
                            MobUtil.customHurt(living, level.damageSources().mobAttack(entity), damage);
                        }
                    }

                if (entity instanceof Player player && !playerInstaBuild(player))
                    player.getCooldowns().addCooldown(stack.getItem(), (int) (160 * f));
            }
        }
    }

    public Set<Entity> getEntityList(ItemStack stack, Level level, LivingEntity entity) {
        Vec3 target = entity.getEyePosition().add(Vec3.directionFromRotation(entity.getXRot(), entity.yHeadRot));
        Vec3 source = entity.getEyePosition();
        Vec3 offsetToTarget = target.subtract(source);
        Vec3 normalized = offsetToTarget.normalize();
        Set<Entity> hitSet = new HashSet<>();

        for(int i = 0; i < Mth.floor(offsetToTarget.length()) + 2; ++i) {
            var particle = source.add(normalized.scale(i));
            var blockPos = new BlockPos((int) particle.x, (int) particle.y, (int) particle.z);
//                hitSet.addAll(level.getEntitiesOfClass(LivingEntity.class, (new AABB(new BlockPos((int) particle.x(), (int) particle.y(), (int) particle.z()))).inflate(2.5),
            hitSet.addAll(level.getEntitiesOfClass(LivingEntity.class, new AABB(blockPos).inflate(2.5),
                    e -> allied(entity, e, getFriendlyFire(stack))));
        }
        hitSet.remove(entity);

        return hitSet;
    }

    public static boolean allied(Entity ally, Entity target, boolean friendlyFire) {
//        return !(target instanceof OwnableEntity) && (target.isAlliedTo(ally) && friendlyFire || !target.isAlliedTo(ally)) ||
//                (target instanceof OwnableEntity oE && ((oE.getOwner() != null && (oE.getOwner().is(ally) || oE.getOwner().isAlliedTo(ally)) && friendlyFire) ||
//                        oE.getOwner() == null));
        return !(target.isAlliedTo(ally) || target.getType().is(FWEntityTypeTags.MALLET_BLACKLIST)) || friendlyFire;
    }

    public static boolean getFriendlyFire(ItemStack stack) { return stack.getOrCreateTag().getBoolean("FriendlyFire"); }
    public static void setFriendlyFire(ItemStack stack, boolean b) { stack.getOrCreateTag().putBoolean("FriendlyFire", b); }

    public static float getPowerForTime(int pCharge) {
        float f = (float)pCharge / 20.0F;
        f = (f * f + f * 2.0F) / 3.0F;
        if (f > 1.0F) {
            f = 1.0F;
        }
        return f;
    }

    @Override public int getUseDuration(@NotNull ItemStack stack) { return 72000; }
    @Override public @NotNull UseAnim getUseAnimation(@NotNull ItemStack stack) { return UseAnim.SPEAR; }

    @Override
    public boolean canApplyAtEnchantingTable(ItemStack stack, Enchantment enchantment) {
        return enchantment.category == EnchantmentCategory.WEAPON && (enchantment != Enchantments.SHARPNESS || enchantment == Enchantments.POWER_ARROWS);
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(@NotNull Level level, Player player, @NotNull InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);
        boolean flag = !player.getProjectile(itemstack).isEmpty();

//        InteractionResultHolder<ItemStack> ret = ForgeEventFactory.onArrowNock(itemstack, level, player, hand, flag);
//        if (ret != null) return ret;

//        if (!player.getAbilities().instabuild && !flag) {
//            return InteractionResultHolder.fail(itemstack);
//        } else {
//            player.startUsingItem(hand);
//            return InteractionResultHolder.consume(itemstack);
//        }
        player.startUsingItem(hand);
        return InteractionResultHolder.consume(itemstack);
    }

    @Override
    public boolean overrideOtherStackedOnMe(@NotNull ItemStack stack, @NotNull ItemStack other, @NotNull Slot slot, ClickAction action, @NotNull Player player, @NotNull SlotAccess access) {
        if (action.equals(ClickAction.SECONDARY)) {
            setFriendlyFire(stack, !getFriendlyFire(stack));
            return true;
        }/* else if (other.isEmpty()) {
            access.set(new ItemStack(FWItems.SUN.get(), Mth.clamp(getSun(stack), 0, 64)));
            removeSun(stack, Mth.clamp(getSun(stack), 0, 64));
            return true;
        }*/
        return super.overrideOtherStackedOnMe(stack, other, slot, action, player, access);
    }
}
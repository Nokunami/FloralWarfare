package nokunami.floral_warfare.common.item;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.ForgeMod;
import net.minecraftforge.common.ToolAction;
import net.minecraftforge.common.ToolActions;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.UUID;
import java.util.function.Predicate;

import static nokunami.floral_warfare.FloralWarfare.FWID;
import static nokunami.floral_warfare.common.FWParticleUtil.particleUtil;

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
//        if (target.onGround()) target.addDeltaMovement(target.getDeltaMovement().multiply(0.5, 2, 0.5));
//        else target.addDeltaMovement(target.getDeltaMovement().multiply(1.5, 1, 1.5));
//        stack.hurtAndBreak(1, attacker, attacker1 -> attacker1.broadcastBreakEvent(attacker1.getUsedItemHand()));
//        target.playSound(SoundEvents.ANVIL_LAND, 0.5F, 0.75F);
//        target.hurtDuration = 0;

        if (canSmashAttack(attacker)) {
            ServerLevel level = (ServerLevel) attacker.level();
            attacker.setDeltaMovement(attacker.getDeltaMovement().with(Direction.Axis.Y, 0.01F));
//            attacker.setIgnoreFallDamageFromCurrentImpulse(true, calculateImpactPosition(attacker));
            if (attacker instanceof ServerPlayer player) {
                player.connection.send(new ClientboundSetEntityMotionPacket(player));
            }

            if (target.onGround()) {
                if (attacker instanceof ServerPlayer player) {
//                    player.setSpawnExtraParticlesOnFall(true);
                    spawnExtraParticleOnFall(player);
                }

//                SoundEvent sound = attacker.fallDistance > 5.0 ? SoundEvents.MACE_SMASH_GROUND_HEAVY : SoundEvents.MACE_SMASH_GROUND;
                SoundEvent sound = SoundEvents.ANVIL_LAND;
//                level.playSound(null, attacker.getX(), attacker.getY(), attacker.getZ(), sound, attacker.getSoundSource(), 1.0F, 1.0F);
                level.playSound(null, attacker.getX(), attacker.getY(), attacker.getZ(), sound, attacker.getSoundSource(), 1, attacker.fallDistance > 5 ? 0.5F : 0.75F);
            } else {
//                level.playSound(null, attacker.getX(), attacker.getY(), attacker.getZ(), SoundEvents.MACE_SMASH_AIR, attacker.getSoundSource(), 1.0F, 1.0F);
                level.playSound(null, attacker.getX(), attacker.getY(), attacker.getZ(), SoundEvents.ANVIL_LAND, attacker.getSoundSource(), 1.0F, 1.25F);
            }

            knockback(level, attacker, target);
        }
        return super.hurtEnemy(stack, target, attacker);
    }

    @Override
    public boolean canPerformAction(ItemStack stack, ToolAction toolAction) {
        return ToolActions.DEFAULT_SHOVEL_ACTIONS.contains(toolAction)/* && ToolActions.DEFAULT_SHIELD_ACTIONS.contains(toolAction)*/;
    }

    private void spawnExtraParticleOnFall(Player player) {
        var level = player.level();
        Vec3 centered = player.blockPosition().getCenter().add(0.0, 0.5, 0.0);
        int particles = (int) Mth.clamp(50.0 * player.fallDistance, 0.0, 200.0);
//        this.level().sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, onState), centered.x, centered.y, centered.z, particles, 0.3F, 0.3F, 0.3F, 0.15F);
        particleUtil(level, new BlockParticleOption(ParticleTypes.BLOCK, level.getBlockState(player.getOnPos())), centered).sendParticle(particles, 0.3, 0.3, 0.3);
    }

    private Vec3 calculateImpactPosition(LivingEntity attacker) {
//        return attacker.isIgnoringFallDamageFromCurrentImpulse() && attacker.currentImpulseImpactPos.y <= attacker.position().y
//                ? attacker.currentImpulseImpactPos
//                : attacker.position();
        return attacker.position();
    }

    private static void knockback(Level level, Entity attacker, Entity entity) {
//        level.levelEvent(2013, entity.getOnPos(), 750);
        spawnSmashAttackParticles(level, entity.getOnPos(), 750);
        level.getEntitiesOfClass(LivingEntity.class, entity.getBoundingBox().inflate(3.5), knockbackPredicate(attacker, entity)).forEach(nearby -> {
            Vec3 direction = nearby.position().subtract(entity.position());
            double knockbackPower = getKnockbackPower(attacker, nearby, direction);
            Vec3 knockbackVector = direction.normalize().scale(knockbackPower);
            if (knockbackPower > 0.0) {
                nearby.push(knockbackVector.x, 0.7F, knockbackVector.z);
                if (nearby instanceof ServerPlayer otherPlayer) {
                    otherPlayer.connection.send(new ClientboundSetEntityMotionPacket(otherPlayer));
                }
            }
        });
    }

    public static void spawnSmashAttackParticles(LevelAccessor level, BlockPos pos, int count) {
        Vec3 center = pos.getCenter().add(0.0, 0.5, 0.0);
        BlockParticleOption particle = new BlockParticleOption(ParticleTypes.FALLING_DUST, level.getBlockState(pos));

        for (int i = 0; i < count / 3.0F; i++) {
            double x = center.x + level.getRandom().nextGaussian() / 2.0;
            double y = center.y;
            double z = center.z + level.getRandom().nextGaussian() / 2.0;
            double xd = level.getRandom().nextGaussian() * 0.2F;
            double yd = level.getRandom().nextGaussian() * 0.2F;
            double zd = level.getRandom().nextGaussian() * 0.2F;
            level.addParticle(particle, x, y, z, xd, yd, zd);
        }

        for (int i = 0; i < count / 1.5F; i++) {
            double x = center.x + 3.5 * Math.cos(i) + level.getRandom().nextGaussian() / 2.0;
            double y = center.y;
            double z = center.z + 3.5 * Math.sin(i) + level.getRandom().nextGaussian() / 2.0;
            double xd = level.getRandom().nextGaussian() * 0.05F;
            double yd = level.getRandom().nextGaussian() * 0.05F;
            double zd = level.getRandom().nextGaussian() * 0.05F;
            level.addParticle(particle, x, y, z, xd, yd, zd);
        }
    }

    private static Predicate<LivingEntity> knockbackPredicate(Entity attacker, Entity entity) {
        return nearby -> {
            boolean notSpectator = !nearby.isSpectator();
            boolean notPlayer = nearby != attacker && nearby != entity;
            boolean notAlliedToPlayer = !attacker.isAlliedTo(nearby);
            boolean notTamedByPlayer = !(
                    nearby instanceof TamableAnimal animal && entity instanceof LivingEntity livingAttacker && animal.isTame() && animal.isOwnedBy(livingAttacker)
            );
            boolean notArmorStand = !(nearby instanceof ArmorStand armorStand && armorStand.isMarker());
            boolean withinRange = entity.distanceToSqr(nearby) <= Math.pow(3.5, 2.0);
            boolean notFlyingInCreative = !(nearby instanceof Player player && player.isCreative() && player.getAbilities().flying);
            return notSpectator && notPlayer && notAlliedToPlayer && notTamedByPlayer && notArmorStand && withinRange && notFlyingInCreative;
        };
    }

    private static double getKnockbackPower(Entity attacker, LivingEntity nearby, Vec3 direction) {
        return (3.5 - direction.length()) * 0.7F * (attacker.fallDistance > 5.0 ? 2 : 1) * (1.0 - nearby.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE));
    }

    public static boolean canSmashAttack(LivingEntity attacker) {
        return attacker.fallDistance > 1.5 && !attacker.isFallFlying();
    }
}
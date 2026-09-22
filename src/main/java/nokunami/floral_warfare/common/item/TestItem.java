package nokunami.floral_warfare.common.item;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.gardenOps.rewrite.FWPos;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public class TestItem extends Item {

    public TestItem() { super(new Properties()); }

    @Override
    public @NotNull InteractionResult useOn(@NotNull UseOnContext context) {
        var level = context.getLevel();
        var pos = context.getClickLocation();
        var player = context.getPlayer();
        var itemStack = context.getItemInHand();

        if (player != null) {
//            var particle = new ElectricChainParticleOption(pos, level.random.nextInt(), 4, 120);
//            level.addParticle(particle, player.getX(), player.getEyeY(), player.getZ(), 0.0D, 0.0D, 0.0D);
//            var source = player.position();
//            Vec3 direction = pos.subtract(source);
//            double distance = direction.length();
//            Vec3 unitVector = direction.normalize();
//
//            for (double i = 0; i <= distance; i++) {
//                Vec3 pos1 = source.add(unitVector.scale(i));
//                level.addAlwaysVisibleParticle(ParticleTypes.FLAME, pos1.x, pos1.y, pos1.z, 0.0, 0.0, 0.0);
//            }
            if (player.isSecondaryUseActive())
                savePosToTag(itemStack, new FWPos(pos));
        }

        return super.useOn(context);
    }

    @Override
    public InteractionResult interactLivingEntity(ItemStack pStack, Player pPlayer, LivingEntity pInteractionTarget, InteractionHand pUsedHand) {
//        if (!pPlayer.level().isClientSide() && pPlayer.isSecondaryUseActive()) {
//            saveUUID(pStack, pInteractionTarget);
//            return InteractionResult.SUCCESS;
//        }
        if (pPlayer.isSecondaryUseActive()) {
            saveUUID(pStack, pInteractionTarget);
            return InteractionResult.SUCCESS;
        }
        return super.interactLivingEntity(pStack, pPlayer, pInteractionTarget, pUsedHand);
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(@NotNull Level level, @NotNull Player player, @NotNull InteractionHand hand) {
//        if (!player.isSecondaryUseActive()) {
//        }
        var itemStack = player.getItemInHand(hand);
        if (level instanceof ServerLevel serverLevel) {
//            var testP = new TestProjectile(FWEntityTypes.Misc.TESTP.get(), level);
//            testP.launch(player, getTargetPos(player.getItemInHand(hand)));
//            level.addFreshEntity(testP);
//            var data = new ProjectileData(player);
//            var entity = serverLevel.getEntity(getTargetUUID(itemStack));
//            data.fire(entity);
//            var data = new ProjectileLauncherTest(player, FWEntityTypes.Misc.TESTP);
//            data.setPos(getTargetPos(player.getItemInHand(hand)));
//            data.launch();
        }
        return super.use(level, player, hand);
    }

    public static @NotNull FWPos getTargetPos(ItemStack stack) {
        var tag = stack.getOrCreateTag();
        return new FWPos(tag.getCompound("Position"));
    }

    public static void savePosToTag(ItemStack stack, FWPos pos) {
        var tag = stack.getOrCreateTag();
        tag.put("Position", pos.saveAsTag());
    }

    public static @NotNull UUID getTargetUUID(ItemStack stack) {
        var tag = stack.getOrCreateTag();
        return tag.getUUID("TargetUUID");
    }

    public static void saveUUID(ItemStack stack, Entity entity) {
        var tag = stack.getOrCreateTag();
        tag.putUUID("TargetUUID", entity.getUUID());
    }
}
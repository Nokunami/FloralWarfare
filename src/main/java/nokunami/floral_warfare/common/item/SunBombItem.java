package nokunami.floral_warfare.common.item;

import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.projectile.sunBomb.AbstractSunBombProjectile;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;

import static nokunami.floral_warfare.api.util.MobUtil.playerInstaBuild;

public class SunBombItem extends Item {
    private final Supplier<? extends EntityType<? extends AbstractSunBombProjectile>> sunBomb;

    public SunBombItem(Supplier<? extends EntityType<? extends AbstractSunBombProjectile>> supplier) {
        super(new Properties());
        sunBomb = supplier;
    }

    public @NotNull InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.SNOWBALL_THROW, SoundSource.NEUTRAL, 0.5F, 0.2F / (level.getRandom().nextFloat() * 0.2F + 0.4F));
        if (!level.isClientSide) {
            if (sunBomb != null) {
                var bomb = sunBomb.get().create(level);
                if (bomb != null) bomb.spawnSunBomb(player, level, itemStack);
            } else {
                player.displayClientMessage(Component.literal("Error"), true);
            }
        }

        player.awardStat(Stats.ITEM_USED.get(this));
        if (!playerInstaBuild(player)) itemStack.shrink(1);

        return InteractionResultHolder.sidedSuccess(itemStack, level.isClientSide());
    }
}

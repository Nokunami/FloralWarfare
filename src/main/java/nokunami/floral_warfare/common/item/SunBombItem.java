package nokunami.floral_warfare.common.item;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Snowball;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.projectile.AbstractSunBombProjectile;
import nokunami.floral_warfare.common.entity.projectile.IcySunBombProjectile;
import nokunami.floral_warfare.common.entity.projectile.SunBombProjectile;
import org.jetbrains.annotations.NotNull;

public class SunBombItem extends Item {
    int type;

    public SunBombItem(int type) {
        super(new Properties());
        this.type = type;
    }

    public @NotNull InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);
        level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.SNOWBALL_THROW, SoundSource.NEUTRAL, 0.5F, 0.2F / (level.getRandom().nextFloat() * 0.2F + 0.4F));
        if (!level.isClientSide) {
            if (type == 1) {
                IcySunBombProjectile snowball = new IcySunBombProjectile(player, level);
                snowball.setItem(itemstack);
                snowball.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, 1.5F, 1.0F);
                level.addFreshEntity(snowball);
            } else {
                SunBombProjectile snowball = new SunBombProjectile(player, level);
                snowball.setItem(itemstack);
                snowball.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, 1.5F, 1.0F);
                level.addFreshEntity(snowball);
            }

        }

        player.awardStat(Stats.ITEM_USED.get(this));
        if (!player.getAbilities().instabuild) {
            itemstack.shrink(1);
        }

        return InteractionResultHolder.sidedSuccess(itemstack, level.isClientSide());
    }
}

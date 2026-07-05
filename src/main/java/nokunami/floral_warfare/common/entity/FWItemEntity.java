package nokunami.floral_warfare.common.entity;

import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class FWItemEntity extends ItemEntity {

    public FWItemEntity(EntityType<? extends ItemEntity> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    public FWItemEntity(Level pLevel, double pPosX, double pPosY, double pPosZ, ItemStack pItemStack) {
        super(pLevel, pPosX, pPosY, pPosZ, pItemStack);
    }

    public FWItemEntity(Level pLevel, double pPosX, double pPosY, double pPosZ, ItemStack pItemStack, double pDeltaX, double pDeltaY, double pDeltaZ) {
        super(pLevel, pPosX, pPosY, pPosZ, pItemStack, pDeltaX, pDeltaY, pDeltaZ);
    }

    public static FWItemEntity instance(Level level, Entity entity, ItemStack stack) {
        var item = new FWItemEntity(level, entity.getX(), entity.getY(), entity.getZ(), stack);
        item.setUnlimitedLifetime();
        item.setGlowingTag(true);
        if (entity instanceof ItemEntity itemEntity) {
            if (itemEntity.getOwner() instanceof Player player) {
                item.setPickUpDelay(40);
                item.setThrower(player.getUUID());
                float f7 = 0.3F;
                float f8 = Mth.sin(player.getXRot() * ((float)Math.PI / 180F));
                float f2 = Mth.cos(player.getXRot() * ((float)Math.PI / 180F));
                float f3 = Mth.sin(player.getYRot() * ((float)Math.PI / 180F));
                float f4 = Mth.cos(player.getYRot() * ((float)Math.PI / 180F));
                float f5 = player.getRandom().nextFloat() * ((float)Math.PI * 2F);
                float f6 = 0.02F * player.getRandom().nextFloat();
                item.setDeltaMovement((double)(-f3 * f2 * 0.3F) + Math.cos(f5) * (double)f6, -f8 * 0.3F + 0.1F + (player.getRandom().nextFloat() - player.getRandom().nextFloat()) * 0.1F, (double)(f4 * f2 * 0.3F) + Math.sin((double)f5) * (double)f6);

            }
        }
        return item;
    }

    @Override public boolean hurt(@NotNull DamageSource source, float amount) { return false; }

    @Override public boolean isOnFire() { return false; }
}
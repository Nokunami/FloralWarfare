package nokunami.floral_warfare.common.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;
import nokunami.floral_warfare.common.registries.FWEffects;

public class InvItem extends Item {

    public InvItem() {
        super(new Properties());
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level pLevel, Player pPlayer, InteractionHand pUsedHand) {
        pLevel.getEntities(pPlayer, pPlayer.getBoundingBox().inflate(256), entity -> entity.getType().toString().contains("invmod"))
                .forEach(entity -> {
                    if (entity.getY() < pPlayer.getY()) {
                        entity.teleportTo(entity.getX(), pLevel.getHeight(Heightmap.Types.WORLD_SURFACE, entity.getBlockX(), entity.getBlockZ()), entity.getZ());
                        if (entity instanceof LivingEntity)
                            effectUtil(entity, FWEffects.INV_TP_EFFECT)
                                    .add(100000, 0);
                    }
                });
        return super.use(pLevel, pPlayer, pUsedHand);
    }
}
package nokunami.floral_warfare.common.entity.sunOrb;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

public class SunOrb extends AbstractSunOrb {

    public SunOrb(EntityType<? extends SunOrb> type, Level level) {
        super(type, level);
    }

    public SunOrb(Level level, double x, double y, double z) {
        this(FWEntityTypes.SUN.get(), level);
        setPos(x, y, z);
        setYRot((float)(random.nextDouble() * 360.0D));
        setDeltaMovement((random.nextDouble() * (double)0.2F - (double)0.1F) * 2.0D, random.nextDouble() * 0.2D * 2.0D, (random.nextDouble() * (double)0.2F - (double)0.1F) * 2.0D);
    }

    protected void scanForEntities() {
        if (followingEntity == null || followingEntity.distanceToSqr(this) > 64.0D) followingEntity = level().getNearestPlayer(this, MAX_FOLLOW_DIST);
    }

    public static void spawnSun(ServerLevel level, Vec3 pos) {
        level.addFreshEntity(new SunOrb(level, pos.x(), pos.y(), pos.z()));
    }

    @Override
    public void playerTouch(@NotNull Player player) {
        if (!level().isClientSide) {
            if (player.takeXpDelay == 0 && player.getInventory().add(new ItemStack(FWItems.SUN.get()))) {
                player.takeXpDelay = 2;
                player.take(this, count);
                --count;
                if (count == 0) discard();
                playSound(FWSounds.COLLECT_SUN.get(), 1, 1 + random.nextFloat() * 0.2F);
            }
        }
    }
}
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

public class VioletSunOrb extends AbstractSunOrb {

    public VioletSunOrb(EntityType<? extends VioletSunOrb> type, Level level) {
        super(type, level);
    }

    public static void spawnSun(ServerLevel level, Vec3 pos, int i) {
        VioletSunOrb orb = new VioletSunOrb(FWEntityTypes.Misc.VIOLET_SUN_ORB.get(), level);
        orb.setPos(pos.x(), pos.y(), pos.z());
        orb.setYRot((float)(orb.random.nextDouble() * 360));
        orb.setDeltaMovement((orb.random.nextDouble() * 0.2 - 0.1) * 2, orb.random.nextDouble() * 0.2 * 2, (orb.random.nextDouble() * 0.2 - 0.1) * 2);
        orb.setCount(i);
        level.addFreshEntity(orb);
    }

    // ----- [ ENTITY LOGIC ]

    @Override
    public void tick() {
        super.tick();
    }

    @Override protected void scanForEntities() { }

//    @Override protected void scanForMerge() { }

    @Override public void playerTouch(@NotNull Player player) {
        if (!level().isClientSide) {
            if (player.takeXpDelay == 0 && player.getInventory().add(new ItemStack(FWItems.SUN.get()))) {
                player.takeXpDelay = 2;
                decrement(player);
                playSound(FWSounds.COLLECT_SUN_OLD.get(), 1, 1 + random.nextFloat() * 0.2F);
            }
        }
    }
}
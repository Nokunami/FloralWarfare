package nokunami.floral_warfare.common.entity.sunOrb;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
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

    public SunOrb(EntityType<? extends SunOrb> type, Level level) { super(type, level); }

    public static void spawnSun(ServerLevel level, Entity summoner, int i) {
        spawnSun(level, summoner, summoner.position(), i);
    }

    public static void spawnSun(ServerLevel level, Entity summoner, Vec3 pos, int count) {
        SunOrb orb = new SunOrb(FWEntityTypes.Misc.SUN_ORB.get(), level);
        orb.setOrbProperties(summoner, pos, count);
        orb.launchSun(summoner, false);
        level.addFreshEntity(orb);
    }

    // ----- [ ENTITY LOGIC ]

    @Override protected void scanForEntities() {
        if (followingEntity == null || followingEntity.distanceToSqr(this) > 64) followingEntity = level().getNearestPlayer(this, MAX_FOLLOW_DIST);
    }

    @Override protected boolean canMerge(AbstractSunOrb orb) { return orb.isAlive() && !this.is(orb) && super.canMerge(orb) && canMerge(orb, 0, orb.getCount()); }

    @Override public void playerTouch(@NotNull Player player) {
        if (!level().isClientSide) {
            if (player.takeXpDelay == 0 && player.getInventory().add(new ItemStack(FWItems.SUN.get(), 1))) {
                player.takeXpDelay = 2;
                decrement(player);
//                playSound(FWSounds.COLLECT_SUN_OLD.get(), 1, 1 + random.nextFloat() * 0.2F);
                playSound(FWSounds.COLLECT_SUN.get(), 1, 1 + random.nextFloat() * 0.2F);
            }
        }
    }

    @Override
    public AbstractSunOrb setupOrb(Entity summoner, Vec3 pos, int count) {
        SunOrb orb = new SunOrb(FWEntityTypes.Misc.SUN_ORB.get(), level());
        orb.setOrbProperties(summoner, pos, count);
        orb.launchSun(summoner, false);
//        level().addFreshEntity(orb);
        return orb;
    }
}
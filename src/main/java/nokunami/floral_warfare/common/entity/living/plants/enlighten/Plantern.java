package nokunami.floral_warfare.common.entity.living.plants.enlighten;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import nokunami.floral_warfare.common.registries.FWItems;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class Plantern extends AbstractPlant {

    public Plantern(EntityType<? extends AbstractPlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.plantern);
    }

    @Override
    public void tick() {
        super.tick();

        List<Mob> list = this.level().getEntitiesOfClass(Mob.class, new AABB(blockPosition()).inflate(8));
        for (Mob mob : list) {
            if (mob.isInvisible() && !MobUtil.isGardenerOrOwner(this, mob))
                mob.addEffect(new MobEffectInstance(MobEffects.GLOWING, 200, 0, true, false));
            if (!MobUtil.isGardenerOrOwnerAttacked(this, mob)) {
                if (mob.hasEffect(MobEffects.BLINDNESS))
                    mob.removeEffect(MobEffects.BLINDNESS);
                if (mob.hasEffect(MobEffects.DARKNESS))
                    mob.removeEffect(MobEffects.DARKNESS);
            }
        }
    }

    @Override
    public @NotNull InteractionResult mobInteract(Player player, @NotNull InteractionHand hand) {
        if (player.getItemInHand(hand).is(FWItems.SUN.get())) {
            player.setItemInHand(hand, new ItemStack(FWItems.RADIANT_SUN.get()));
            return InteractionResult.SUCCESS;
        }
        return super.mobInteract(player, hand);
    }
}

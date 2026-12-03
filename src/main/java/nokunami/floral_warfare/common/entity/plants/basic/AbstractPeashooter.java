package nokunami.floral_warfare.common.entity.plants.basic;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.plants.AbstractRangedPlant;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import nokunami.floral_warfare.common.entity.projectile.straight.PeaProjectile;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.api.util.MobUtil.tamedStat;

public abstract class AbstractPeashooter extends AbstractRangedPlant {
    public static float bbWidth = 0.75F, bbHeight = 0.95F;
    public int peaType = 0;

    public AbstractPeashooter(EntityType<? extends AbstractPeashooter> type, Level level) { super(type, level); }

    // ----- [ PEASHOOTER LOGIC ]

    @Override
    public void performAction(double damage) {
        super.performAction(damage);
        PeaProjectile.defaultPea(this, level(), damage);
    }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
                .action(27, 5, 5);
    }

    @Override
    public boolean killedEntity(@NotNull ServerLevel level, @NotNull LivingEntity entity) {
        gainExp(random.nextIntBetweenInclusive(1, 3));
        return super.killedEntity(level, entity);
    }

    // ----- [ DATA ]

    public int getPeaType() { return peaType;}
    public void setPeaType(int peaType) { this.peaType = peaType; }

    @Override
    public PlantInfo plantInfo() {
        return new PlantInfo()
                .maxLevel(100)
                .babyBb(EntityDimensions.scalable(0.45F, 0.8F))
                .sittingHeight(0.8F)
                .eyeHeight(0.8)
                .defaultSleepDelay(35)
                ;
    }

    @Override public ItemLike getSprout() { return FWItems.PEA_SPROUT.get(); }

    // ----- [ ENTITY LOGIC ]

    @Override
    public void tamedAttributes(boolean tamed) {
        super.tamedAttributes(tamed);
        tamedStat(this, Attributes.ATTACK_DAMAGE, 3);
    }

    @Override public void syncedActions(int id) {
        blink(5);
        super.syncedActions(id);
    }

    // ----- [ CLIENT ]

    @Override
    public void playAttackSound() {
        SoundEvent shoot = FWSounds.THROW.get();
        if (getPeaType() >= 1) shoot = FWSounds.FIRE_PEA_SHOOT.get();
        if (getPeaType() <= -1) shoot = FWSounds.SNOW_PEA_SHOOT.get();
        playSound(shoot, 2.0F, (float) ((random.nextFloat() - random.nextFloat()) * 0.2F + getActionSpeed()));
    }
}
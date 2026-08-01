package nokunami.floral_warfare.common.entity.plants.basic.appease;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.PlantPose;
import nokunami.floral_warfare.common.entity.plants.basic.AbstractPeashooter;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.FWConfig.plantPropertiesConfig;

public class Repeater extends AbstractPeashooter {
    protected static final EntityDataAccessor<Boolean> ALT = SynchedEntityData.defineId(Repeater.class, EntityDataSerializers.BOOLEAN);

    public Repeater(EntityType<? extends Repeater> type, Level level) {
        super(type, level);
//        setDefaultAmmoAmount(2);
//        setShootingInterval(3);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(ALT, false);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Alternate", isAlt());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setAlt(tag.getBoolean("Alternate"));
    }

    public boolean isAlt() { return entityData.get(ALT); }
    public void setAlt(boolean b) { entityData.set(ALT, b); }

    @Override
    public void tamedAttributes(boolean tamed) {
        super.tamedAttributes(tamed);
        MobUtil.tamedHealthStat(this, 30);
    }

    @Override
    public PlantProperties plantProperties() {
        return super.plantProperties()
                .setWithConfig(plantPropertiesConfig().repeater)
                ;
    }

    @Override
    public @NotNull InteractionResult mobInteract(@NotNull Player player, @NotNull InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);

        if (itemStack.is(Items.NETHERITE_HELMET)) {
            convertPlant(FWEntityTypes.Plants.GATLING_PEA.get(), true);
            itemStack.shrink(1);
            return InteractionResult.SUCCESS;
        }
        return super.mobInteract(player, hand);
    }

    @Override
    public AbstractPlant extraData(AbstractPlant transformingInto) {
        if (transformingInto instanceof GatlingPea g) {
            g.setAlt(isAlt());
            g.setPlantPose(PlantPose.TRANSFORMED, 50);
        }
        return super.extraData(transformingInto);
    }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
                .repeat(2, true);
    }
}

package nokunami.floral_warfare.common.entity.plants.basic.enlighten;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.capability.solarPower.SolarBank;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.AbstractSunProducer;
import nokunami.floral_warfare.common.item.PlantCosmeticType;
import nokunami.floral_warfare.common.registries.FWAttributes;
import org.jetbrains.annotations.NotNull;

public class Sunflower extends AbstractSunProducer {

    public Sunflower(EntityType<? extends AbstractSunProducer> type, Level level) { super(type, level); }

    @Override
    public @NotNull EntityDimensions getDimensions(@NotNull Pose pose) {
        if (isBaby()) return EntityDimensions.scalable(0.6F, 0.8F);
        return super.getDimensions(pose);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(FWAttributes.SOLAR_BANK.get(), 16)
                .add(FWAttributes.ACCUMULATION_TIME.get())
                ;
    }

    @Override
    public @NotNull InteractionResult mobInteract(@NotNull Player player, @NotNull InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        return super.mobInteract(player, hand);
    }

    @Override public ActionConfig actConfig() {
        return super.actConfig()
                .animDelay(15);
    }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties()
                .packet(PlantSunCost.sunflower, PacketCooldown.sunflower)
                .maxLevel(100)
                .defaultSleepDelay(40)
                .setCosmeticType(PlantCosmeticType.FLOWER_HEAD);
    }

    @Override
    public AbstractPlant extraData(AbstractPlant type) {
        if (type instanceof TwinSunflower twin) {
//            twin.setSolarBank(getSolarBank());
            SolarBank.instance(twin).copyFrom(getBank());
        }
        return super.extraData(type);
    }
}
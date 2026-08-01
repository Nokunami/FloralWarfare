package nokunami.floral_warfare.common.entity.plants.basic.arma;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.FWIds;
import nokunami.floral_warfare.api.common.plantTypes.ISpecialUpgrade;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

public class CobCannon extends BasePlant implements ISpecialUpgrade {

    public CobCannon(EntityType<? extends BasePlant> type, Level level) { super(type, level); }

    @Override
    public EntityType<?> getPreUpgradePlant() {
        return FWEntityTypes.Plants.KERNEL_PULT.get();
    }

    @Override
    public EntityType<?> getUpgradedPlant() {
//        return FWEntityTypes.COB_CANNON.get();
        return null;
    }

    @Override
    public void upgradeFailedMsg(Player player, int i) {
        if (i > 1) {
            player.displayClientMessage(Component.translatableWithFallback(
                            FWIds.Interaction.cobCannonFailedUpgrade,
                            "%s needs to be planted on 2 %s",
                            getUpgradedPlant().getDescription(),
                            getPreUpgradePlant().getDescription()).withStyle(ChatFormatting.RED),
                    true);
        } else ISpecialUpgrade.super.upgradeFailedMsg(player, i);
    }

    @Override
    public boolean extraUpgradeConditions(Player player, AbstractPlant plant) {
        return !plant.getNearbyPlants(1).stream().filter(p -> p.getType() == getPreUpgradePlant()).toList().isEmpty();
    }

    @Override
    public void getDataFromUpgradePacket(AbstractPlant plant) {
        ISpecialUpgrade.super.getDataFromUpgradePacket(plant);
    }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties()
                .packet(PlantSunCost.cobCannon, PacketCooldown.cobCannon);
    }
}

package nokunami.floral_warfare.common.entity.plants.basic.fila;

import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.plants.basic.AbstractPeashooter;
import nokunami.floral_warfare.common.entity.projectile.straight.ElectricPeaProjectile;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

import static nokunami.floral_warfare.FWConfig.plantPropertiesConfig;
import static nokunami.floral_warfare.api.util.MobUtil.tamedHealthStat;
import static nokunami.floral_warfare.api.util.MobUtil.tamedStat;

public class ElectroPea extends AbstractPeashooter {

    public ElectroPea(EntityType<? extends AbstractPeashooter> type, Level level) { super(type, level); }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.FOLLOW_RANGE, 27)
                ;
    }

    @Override
    public void tamedAttributes(boolean tamed) {
        tamedHealthStat(this, 30);
        tamedStat(this, Attributes.ATTACK_DAMAGE, 3);
    }

    @Override
    public PlantProperties plantProperties() {
        return super.plantProperties()
//                .packet(PlantSunCost.electroPea, PacketCooldown.electroPea)
                .setWithConfig(plantPropertiesConfig().electroPea)
                ;
    }

    @Override
    public boolean secondaryInteract(Player player, ItemStack stack) {
        return (isOwnedBy(player) || isGrownBy(player)) && player.isSecondaryUseActive() && stack.is(Items.LIGHTNING_ROD);
    }

    @Override
    public InteractionResult secondaryResult(Player player, ItemStack stack) {
        if (stack.is(Items.LIGHTNING_ROD)) {
            convertPlant(FWEntityTypes.Plants.PEASHOOTER.get(), true);
        }
        return super.secondaryResult(player, stack);
    }

    @Override public boolean playIdleAnim() { return !isAct() && super.playIdleAnim(); }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
                .action(50, 20, 20)
                .actStatus(true)
                ;
    }

    @Override
    public void performAction(double damage) {
        ElectricPeaProjectile pea = ElectricPeaProjectile.instance(this, level());
        pea.setKnockback(0);
        pea.setPierceLevel((byte) 0);
        pea.shootPea(this, 0, 0.3F, damage);
        level().addFreshEntity(pea);
    }
}

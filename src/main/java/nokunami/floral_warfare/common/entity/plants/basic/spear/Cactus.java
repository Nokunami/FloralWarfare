package nokunami.floral_warfare.common.entity.plants.basic.spear;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.PlantRangedAttackGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractRangedPlant;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.projectile.straight.StingerProjectile;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

public class Cactus extends AbstractRangedPlant {

    public Cactus(EntityType<? extends Cactus> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.cactus);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.FOLLOW_RANGE, 32)
                ;
    }

    @Override
    public void attackingGoals() {
        goalSelector.addGoal(0, new PlantRangedAttackGoal<>(this));
    }

    @Override
    public int getDefaultShotAmount() {
        return 1;
    }

    @Override
    public void performAttack(double damage) {
        StingerProjectile stinger = new StingerProjectile(FWEntityTypes.STINGER.get(), this, this.level());
        stinger.setKnockback(0);
        stinger.setPierceLevel((byte) 0);
        stinger.shootStinger(this, false, 1.5F, damage);
        level().addFreshEntity(stinger);
    }

    @Override
    public void postAttack() {

    }

    @Override
    public void playAttackSound() {
        playSound(FWSounds.THROW.get(), 2.0F, (getRandom().nextFloat() - getRandom().nextFloat()) * 0.2F + 1.0F);
    }
}

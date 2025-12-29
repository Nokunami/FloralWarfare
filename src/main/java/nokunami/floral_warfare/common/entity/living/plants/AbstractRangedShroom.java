package nokunami.floral_warfare.common.entity.living.plants;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.PlantRangedAttackGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.StrafeFromDangerGoal;
import nokunami.floral_warfare.common.entity.living.plants.ail.FumeShroom;
import nokunami.floral_warfare.common.entity.living.plants.ail.PuffShroom;
import nokunami.floral_warfare.common.entity.projectile.straight.PuffSporeProjectile;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

public abstract class AbstractRangedShroom extends AbstractRangedPlant {
    private static final EntityDataAccessor<Integer> SPORE_TYPE = SynchedEntityData.defineId(AbstractRangedShroom.class, EntityDataSerializers.INT);

    public AbstractRangedShroom(EntityType<? extends AbstractRangedShroom> type, Level level) {
        super(type, level);
    }

    @Override
    public void attackingGoals() {
        goalSelector.addGoal(0, new PlantRangedAttackGoal<>(this));
        goalSelector.addGoal(1, new StrafeFromDangerGoal(this, 8));
    }

    @Override
    public int getMaxHeadXRot() {
        return 20;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                ;
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(SPORE_TYPE, 0);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("SporeType", getSporeType());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setSporeType(tag.getInt("SporeType"));
    }

    public int getSporeType() { return entityData.get(SPORE_TYPE); }
    public void setSporeType(int type) { entityData.set(SPORE_TYPE, type); }

    @Override
    public @NotNull InteractionResult mobInteract(Player player, @NotNull InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        if (this instanceof PuffShroom || this instanceof FumeShroom) {
            if (itemStack.is(Items.POISONOUS_POTATO) && getSporeType() != 1) {
                setSporeType(1);
                playSound(SoundEvents.ZOMBIE_CONVERTED_TO_DROWNED);
                return InteractionResult.SUCCESS;
            }
        }
        return super.mobInteract(player, hand);
    }

    @Override
    public void performRangedAttack(double damage) {
        PuffSporeProjectile spore = new PuffSporeProjectile(FWEntityTypes.SPORE.get(), this, level());
        spore.setKnockback(0);
        spore.setPierceLevel((byte) 0);
        spore.shootSpore(this, 1F, getSporeType(), damage, -0.25);
        level().addFreshEntity(spore);
    }

    @Override
    public void playAttackSound() {
        playSound(FWSounds.PUFF_SHOOT.get(), 1, (getRandom().nextFloat() - getRandom().nextFloat()) * 0.2F + 1);
    }
}
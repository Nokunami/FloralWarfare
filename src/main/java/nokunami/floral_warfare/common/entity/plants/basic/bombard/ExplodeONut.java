package nokunami.floral_warfare.common.entity.plants.basic.bombard;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.client.ParticleEffects;
import nokunami.floral_warfare.common.entity.PlantInfo;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.AbstractWallPlant;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.WallNut;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

import java.util.List;

import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class ExplodeONut extends WallNut {

    public ExplodeONut(EntityType<? extends AbstractWallPlant> type, Level level) { super(type, level); }

    public static AttributeSupplier.Builder createAttributes() {
        return MobUtil.defaultPlantAttributes()
                .add(Attributes.MAX_HEALTH, 80)
                ;
    }

    @Override
    public void die(@NotNull DamageSource source) {
        if (!level().isClientSide) {
            ParticleEffects.cherryBomb(this);
            playSound(FWSounds.CHERRY_BOMB_EXPLOSION.get(), 5, 1);
            List<Mob> list = level().getEntitiesOfClass(Mob.class, getBoundingBox().inflate(6), c -> MobUtil.isSeenAsEnemy(this, c));
            for (Mob target : list) {
                MobUtil.customHurt(target, FWDamageTypes.BOMBARD, isTamed() ? 360 : 180);
            }
        }
        super.die(source);
        discard();
    }

//    @Override
//    public void syncedActions(int id) {
//        level().addParticle(ParticleTypes.EXPLOSION_EMITTER, getX(), getY(), getZ(), 0, 0, 0);
//        super.syncedActions(id);
//    }

    @Override
    public PlantInfo plantProperties() {
        return super.plantProperties()
                .setWithConfig(plantInfoConfig().explodeONut)
//                .packet(PlantSunCost.explodeONut, PacketCooldown.explodeONut)
                ;
    }
}

package nokunami.floral_warfare.common.entity.projectile;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.registries.FWDamageTypes;

import java.util.ArrayList;
import java.util.List;

public class PotatoMineExplosion extends Projectile {
    private List<LivingEntity> piercingIgnoreEntityIds = new ArrayList<>();
    private List<Entity> piercedAndKilledEntities = new ArrayList<>();

    public PotatoMineExplosion(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
    }

    @Override
    public void tick() {
        if (tickCount > 80) this.discard();
        if (tickCount <= 1) {
            piercingIgnoreEntityIds.addAll(level().getEntitiesOfClass(LivingEntity.class, this.getBoundingBox(), c -> c instanceof Enemy));
            for (Entity target : piercingIgnoreEntityIds) {
                if (target instanceof Mob t && !this.piercedAndKilledEntities.contains(t)) {
                    t.hurt(damageSources().source(FWDamageTypes.BOMBARD, this), 60);
                    t.hurtTime = 0;
                    this.piercedAndKilledEntities.add(t);
                }
            }
        }

        super.tick();
    }

    @Override
    protected void defineSynchedData() {

    }
}

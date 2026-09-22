package nokunami.floral_warfare.common.entity.misc;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEntityTypes;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class ChainInstance {
    Level level;
    Vec3 pos;

    int branchLimit = -1, chainLimit = 1;;
    float damage;
    double radius;

    float rC = 0.43F;
    float gC = 1;
    float bC = 0.88F;

    Entity owner;
    LivingEntity first;

    private final List<Entity> excludedList = new ArrayList<>();
    Entity excluded;
    private DamageSource damageSource;

    int lifetime = 0;
    Predicate<Entity> filter;

    public static ChainInstance chainLightning(Entity owner, Level level, Vec3 pos) {
        return new ChainInstance(level, owner, pos);
    }

    public ChainInstance(Level level, Entity owner, Vec3 pos) {
        this.level = level;
        this.owner = owner;
        this.pos = pos;
        damageSource = level.damageSources().source(FWDamageTypes.PLANT_ELECTRIC, owner);
    }

    public void spawn() {
        ElectricChainEntity chain = new ElectricChainEntity(FWEntityTypes.Misc.ELECTRIC_CHAIN.get(), level);
        chain.setPos(pos);
        chain.setOwner(owner);
        chain.setBranchLimit(branchLimit);
        chain.setDamage(damage);
        chain.setRadius((float) radius);
        chain.setColor(rC, gC, bC);
        chain.setChainLimit(chainLimit);
        if (first != null) chain.setFirstTarget(first);
        if (!excludedList.isEmpty()) excludedList.forEach(chain::addExcluded);
        chain.setDamageSourceRaw(damageSource);
        chain.setLifetime(lifetime);
        if (filter != null)
            chain.setFilterPredicate(filter);
        level.addFreshEntity(chain);
    }

    public ChainInstance setBranchLimit(int i) { branchLimit = i; return this; }
    public ChainInstance setDamage(double d) { damage = (float) d; return this; }
    public ChainInstance setRadius(double r) { radius = r; return this; }

    public ChainInstance setColor(double r, double g, double b) { return setColor((float) r, (float) g, (float) b); }
    public ChainInstance setColor(float r, float g, float b) { rC = r; gC = g; bC = b; return this; }

    public ChainInstance setChainLimit(double r) { radius = r; return this; }

    public ChainInstance firstTarget(LivingEntity entity) { first = entity; return this; }

    public ChainInstance addExcluded(Entity entity) { excluded = entity; return this; }
    public ChainInstance addAllExcluded(List<Entity> entities) { excludedList.addAll(entities); return this; }
    public ChainInstance addAllExcluded(Set<Entity> entities) { excludedList.addAll(entities); return this; }

    public ChainInstance setDamageType(ResourceKey<DamageType> source, Entity entity) {
        damageSource = level.damageSources().source(source, entity, owner); return this;
    }
    public ChainInstance setDamageSourceRaw(DamageSource source) { damageSource = source; return this; }
    public ChainInstance setDelay(int delay) { lifetime = delay; return this; }
    public ChainInstance setFilter(Predicate<Entity> predicate) { filter = predicate; return this; }
}

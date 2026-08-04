package nokunami.floral_warfare.api.common;

import net.minecraft.world.damagesource.DamageSource;

public interface IProtector {

    void divertDamage(DamageSource source, float damage);
}
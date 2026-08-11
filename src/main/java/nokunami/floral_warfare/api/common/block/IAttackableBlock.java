package nokunami.floral_warfare.api.common.block;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.scores.Team;

public interface IAttackableBlock {

    float getHealth();
    void setHealth(float hp);

    float getMaxHealth();
    void setMaxHealth(float hp);

    boolean isAttackable();

    boolean hurtBlock(DamageSource source, float amount);

    default boolean isInvulnerableTo(DamageSource source) { return false; }

    void healBlock(float amount);

    String getScoreboardName();

    Team getTeam();
}

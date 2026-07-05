package nokunami.floral_warfare.api.common;

import net.minecraft.util.Mth;

public interface IHaveCooldown {

    float getCooldownFrame();
    float getCooldownFrameO();

    int getCooldown();
    void setCooldown(int i);

    int getDefaultCooldown();
    void setDefaultCooldown(int i);

    default float getCooldownTick(float partialTick) {
        return Mth.lerp(partialTick, getCooldownFrameO(), getCooldownFrame());
    }
}

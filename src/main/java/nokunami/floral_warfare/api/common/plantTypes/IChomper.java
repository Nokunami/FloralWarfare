package nokunami.floral_warfare.api.common.plantTypes;

import net.minecraft.world.entity.Entity;
import nokunami.floral_warfare.api.common.ai.IFWAction;

public interface IChomper extends IFWAction {

    float getChewingTime();
    void setChewingTime(float chewTime);

    float getDefaultChewingTime();
    void setDefaultChewingTime(float chewTime);

    int getFinishedChewingTime();

    int getChompState();
    void setChompState(int state);

    boolean ateTarget();
    void setEatTarget(boolean state);

    default void onChewingFinish() { }
}

package nokunami.floral_warfare.api.common.plantTypes;

import net.minecraft.world.entity.Entity;
import nokunami.floral_warfare.api.common.IPlantAction;

public interface IChomper extends IPlantAction {

    float getChewingTime();
    void setChewingTime(float chewTime);

    float getDefaultChewingTime();
    void setDefaultChewingTime(float chewTime);

    int getFinishedChewingTime();

    int getChompState();

    void setChompState(int state);

    @Deprecated
    default void chomp(Entity entity) { };

    default void onChewingFinish() { }
}

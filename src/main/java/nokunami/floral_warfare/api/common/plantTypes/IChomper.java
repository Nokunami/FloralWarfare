package nokunami.floral_warfare.api.common.plantTypes;

import net.minecraft.world.entity.Entity;
import nokunami.floral_warfare.api.common.IPlantAction;

public interface IChomper extends IPlantAction {

//    boolean isChomping();
//
//    void setChomp(boolean chomp);
//
//    boolean isChewing();
//
//    void shouldChew(boolean chomp);
//

    float getChewingTime();
    void setChewingTime(float chewTime);

    float getDefaultChewingTime();
    void setDefaultChewingTime(float chewTime);

    int getFinishedChewingTime();

//    @Deprecated default boolean isChomping() { return false; }
//    @Deprecated default void setChomp(boolean chomp) { }

//    @Deprecated default boolean isChewing() { return false; }
//    @Deprecated default void shouldChew(boolean chomp) { }

    int getChompState();

    void setChompState(int state);

    void chomp(Entity entity);

    default void onChewingFinish() { }
}

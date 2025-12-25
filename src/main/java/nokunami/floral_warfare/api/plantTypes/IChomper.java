package nokunami.floral_warfare.api.plantTypes;

import net.minecraft.world.entity.Entity;

public interface IChomper {

    boolean isChomping();

    void setChomp(boolean chomp);

    boolean isChewing();

    void shouldChew(boolean chomp);

    int getChewingTime();

    void setChewingTime(int chewTime);

    void chomp(Entity entity);

    default void tickCHewingTime(boolean chew) {
        if (chew) {
            this.setChewingTime(Math.max(this.getChewingTime() - 1, 0));
            this.shouldChew(this.getChewingTime() > 0);
        }
    }
}

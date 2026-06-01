package nokunami.floral_warfare.common.capability.temperatureStatus;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.tag.FWBiomeTags;

import java.util.UUID;

public class TemperatureStatus {
    LivingEntity living;
    int temperature;

    public TemperatureStatus(LivingEntity entity) {
        living = entity;
    }

    public int getTemperature() { return temperature; }
    public void setTemperature(int value) { temperature = value; }

    public void addTemperature(int value) { setTemperature(getTemperature() + value); }

    public boolean isFrozen() { return getTemperature() < 10; }
    public boolean isCold() { return getTemperature() < 0; }
    public boolean isHot() { return getTemperature() > 0; }
    public boolean isBurning() { return getTemperature() > 10; }
    public boolean isTemperate() { return getTemperature() > 0 && getTemperature() < 10; }

    public boolean is(States state) {
        return state.isCold() ? getTemperature() < state.getTemp() : getTemperature() > state.getTemp();
    }

    public void tickTempStatus(Level level) {
        boolean coldBiome = level.getBiome(living.getOnPos()).is(FWBiomeTags.COLD_BIOMES);
        boolean hotBiome = level.getBiome(living.getOnPos()).is(FWBiomeTags.HOT_BIOMES);
        boolean neither = !(coldBiome || hotBiome);

        if (coldBiome && !is(States.FROZEN)) addTemperature(-1);
        if (hotBiome && !is(States.BURNING)) addTemperature(1);
        if (neither) {
            if (is(States.HOT)) addTemperature(-1);
            else if (is(States.COLD)) addTemperature(1);
        }

        if (is(States.COLD)) {
            AttributeInstance attributeinstance = living.getAttribute(Attributes.MOVEMENT_SPEED);
            if (attributeinstance == null) return;

//            float f = -0.05F * this.getPercentFrozen();
            float f = 0.005F * getTemperature();
            attributeinstance.addTransientModifier(new AttributeModifier(UUID.fromString("fa1f0b90-003a-4ff6-92fb-97b3c49a0976"), "Temperature slowness", f, AttributeModifier.Operation.ADDITION));
        }
    }

    public void save(CompoundTag tag) {
        tag.putInt("Temperature", getTemperature());
    }

    public void load(CompoundTag tag) {
        setTemperature(tag.getInt("Temperature"));
    }

    public static TemperatureStatus instance(Entity entity) {
        if (entity instanceof LivingEntity living) {
            var cap = living.getCapability(TemperatureStatusCap.CAP);
            var opt = cap.resolve();
            if (cap.isPresent()) {
                return opt.orElseGet(() -> new TemperatureStatus(living));
            }
        }
        return null;
    }

    public enum States {
        FROZEN(-20),
        COLD(-10),
        HOT(10),
        BURNING(20),
        ;

        final int temp;
        States(int t) { temp = t; }

        public boolean isHot() {
            return this == HOT || this == BURNING;
        }
        public boolean isCold() {
            return this == COLD || this == FROZEN;
        }

        public int getTemp() { return temp; }
    }
}
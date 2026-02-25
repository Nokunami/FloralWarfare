package nokunami.floral_warfare.common.registries;

import net.minecraft.world.entity.ai.sensing.SensorType;
import net.tslat.smartbrainlib.SBLConstants;
import net.tslat.smartbrainlib.api.core.sensor.ExtendedSensor;
import nokunami.floral_warfare.common.entity.ai.brain.sensor.NearbyPlantSensor;

import java.util.function.Supplier;

public class FWSensors {
    public static final Supplier<SensorType<NearbyPlantSensor<?>>> NEARBY_PLANT = register("nearby_plant", NearbyPlantSensor::new);

    public static void init() { }

    private static <T extends ExtendedSensor<?>> Supplier<SensorType<T>> register(String id, Supplier<T> sensor) {
        return SBLConstants.SBL_LOADER.registerSensorType(id, sensor);
    }
}

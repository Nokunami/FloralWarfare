package nokunami.floral_warfare.common.registries;

import com.mojang.serialization.Codec;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.component.CustomData;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWDataComponents {

    public static final DeferredRegister.DataComponents COMPONENTS = DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, FWID);

    public static DeferredHolder<DataComponentType<?>, DataComponentType<CustomData>> PLANT_PACKET_DATA = COMPONENTS.register("plant_packet_data",
            () -> new DataComponentType<>() {
                @Override
                public @NotNull Codec<CustomData> codec() {
                    return CustomData.CODEC;
                }

                @Override
                public @NotNull StreamCodec<? super RegistryFriendlyByteBuf, CustomData> streamCodec() {
                    return CustomData.STREAM_CODEC;
                }
            });
}
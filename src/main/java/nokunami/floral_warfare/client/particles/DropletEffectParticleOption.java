package nokunami.floral_warfare.client.particles;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import nokunami.floral_warfare.common.registries.FWParticles;
import org.jetbrains.annotations.NotNull;

public class DropletEffectParticleOption implements ParticleOptions {
//    public static final Codec<DropletEffectParticleOption> CODEC = RecordCodecBuilder.create(instance -> instance.group(
//            Codec.FLOAT.fieldOf("red").forGetter(d -> d.red),
//            Codec.FLOAT.fieldOf("green").forGetter(d -> d.green),
//            Codec.FLOAT.fieldOf("blue").forGetter(d -> d.blue),
//            Codec.INT.fieldOf("lifeTime").forGetter(d -> d.lifeTime),
//            Codec.FLOAT.fieldOf("lifeTime").forGetter(d -> d.power)
//    ).apply(instance, DropletEffectParticleOption::new));
//    public static final Deserializer<DropletEffectParticleOption> DESERIALIZER = new Deserializer<>() {
//        public @NotNull DropletEffectParticleOption fromCommand(@NotNull ParticleType<DropletEffectParticleOption> particleType, StringReader reader) throws CommandSyntaxException {
//            reader.expect(' ');
//            float r = reader.readFloat();
//            reader.expect(' ');
//            float g = reader.readFloat();
//            reader.expect(' ');
//            float b = reader.readFloat();
//            reader.expect(' ');
//            int life = reader.readInt();
//            reader.expect(' ');
//            float power = reader.readFloat();
//            return new DropletEffectParticleOption(r, g, b, life, power);
//        }
//
//        public DropletEffectParticleOption fromNetwork(@NotNull ParticleType<DropletEffectParticleOption> pParticleType, FriendlyByteBuf buf) {
//            return new DropletEffectParticleOption(buf.readFloat(), buf.readFloat(), buf.readFloat(), buf.readInt());
//        }
//    };

    public static StreamCodec<? super ByteBuf, DropletEffectParticleOption> STREAM_CODEC = StreamCodec.of((buf, option) -> {
        buf.writeFloat(option.red);
        buf.writeFloat(option.green);
        buf.writeFloat(option.blue);
        buf.writeInt(option.lifeTime);
        buf.writeInt(option.lifeTime);
    }, buf -> new DropletEffectParticleOption(buf.readFloat(), buf.readFloat(), buf.readFloat(), buf.readInt()));

    public static final MapCodec<DropletEffectParticleOption> MAP_CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    Codec.FLOAT.fieldOf("red").forGetter(d -> d.red),
                    Codec.FLOAT.fieldOf("green").forGetter(d -> d.green),
                    Codec.FLOAT.fieldOf("blue").forGetter(d -> d.blue),
                    Codec.INT.fieldOf("lifeTime").forGetter(d -> d.lifeTime),
                    Codec.FLOAT.fieldOf("power").forGetter(d -> d.power)
            ).apply(instance, DropletEffectParticleOption::new));

    private final float red;
    private final float green;
    private final float blue;
    private final int lifeTime;
    private final float power;

    public DropletEffectParticleOption(float r, float g, float b, float powerMultiplier) {
        this(r, g, b, (int) (8 / (Math.random() * 0.8D + 0.2D)), powerMultiplier);
    }

    public DropletEffectParticleOption(float r, float g, float b, int life, float powerMultiplier) {
        red = r;
        green = g;
        blue = b;
        lifeTime = life;
        power = powerMultiplier;
    }

    @Override public ParticleType<?> getType() { return FWParticles.DROPLET_EFFECT.get(); }

//    @Override
//    public void writeToNetwork(FriendlyByteBuf buf) {
//        buf.writeFloat(red);
//        buf.writeFloat(green);
//        buf.writeFloat(blue);
//        buf.writeInt(lifeTime);
//        buf.writeFloat(power);
//    }

//    @Override
//    public @NotNull String writeToString() {
//        return "";
//    }

    public float getRed() { return red; }
    public float getGreen() { return green; }
    public float getBlue() { return blue; }
    public int getLifeTime() { return lifeTime; }
    public float getPower() { return power; }
}
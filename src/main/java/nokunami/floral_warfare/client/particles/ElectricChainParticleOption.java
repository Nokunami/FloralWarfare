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
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.registries.FWParticles;
import org.jetbrains.annotations.NotNull;

public class ElectricChainParticleOption implements ParticleOptions {
    public static final Codec<ElectricChainParticleOption> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.FLOAT.fieldOf("red").forGetter(d -> d.red),
            Codec.FLOAT.fieldOf("green").forGetter(d -> d.green),
            Codec.FLOAT.fieldOf("blue").forGetter(d -> d.blue),
            Codec.DOUBLE.fieldOf("endX").forGetter(d -> d.end.x),
            Codec.DOUBLE.fieldOf("endY").forGetter(d -> d.end.y),
            Codec.DOUBLE.fieldOf("endZ").forGetter(d -> d.end.z),
            Codec.FLOAT.fieldOf("initialWidth").forGetter(d -> d.initialWidth),
            Codec.FLOAT.fieldOf("width").forGetter(d -> d.width),
            Codec.INT.fieldOf("randomOffset").forGetter(d -> d.randomOffset),
            Codec.INT.fieldOf("speed").forGetter(d -> d.speed),
            Codec.INT.fieldOf("life").forGetter(d -> d.life),
            Codec.FLOAT.fieldOf("fade").forGetter(d -> d.fade)
    ).apply(instance, ElectricChainParticleOption::new));
//    public static final Deserializer<ElectricChainParticleOption> DESERIALIZER = new Deserializer<>() {
//        public ElectricChainParticleOption fromCommand(ParticleType<ElectricChainParticleOption> particleType, StringReader reader) throws CommandSyntaxException {
//            reader.expect(' ');
//            double r = reader.readDouble();
//            reader.expect(' ');
//            double g = reader.readDouble();
//            reader.expect(' ');
//            double b = reader.readDouble();
//            reader.expect(' ');
//            double endX = reader.readDouble();
//            reader.expect(' ');
//            double endY = reader.readDouble();
//            reader.expect(' ');
//            double endZ = reader.readDouble();
//            reader.expect(' ');
//            float iW = reader.readFloat();
//            reader.expect(' ');
//            float w = reader.readFloat();
//            reader.expect(' ');
//            int randomOffset = reader.readInt();
//            reader.expect(' ');
//            int speed = reader.readInt();
//            reader.expect(' ');
//            int life = reader.readInt();
//            reader.expect(' ');
//            float fade = reader.readFloat();
//            return new ElectricChainParticleOption(r, g, b, endX, endY, endZ, iW, w, randomOffset, speed, life, fade);
//        }
//
//        public ElectricChainParticleOption fromNetwork(@NotNull ParticleType<ElectricChainParticleOption> pParticleType, FriendlyByteBuf buf) {
//            return new ElectricChainParticleOption(
//                    buf.readDouble(), buf.readDouble(), buf.readDouble(),
//                    buf.readDouble(), buf.readDouble(), buf.readDouble(),
//                    buf.readFloat(), buf.readFloat(),
//                    buf.readInt(), buf.readInt(), buf.readInt(), buf.readFloat());
//        }
//    };

    public static StreamCodec<? super ByteBuf, ElectricChainParticleOption> STREAM_CODEC = StreamCodec.of((buf, option) -> {
        buf.writeFloat(option.red);
        buf.writeFloat(option.green);
        buf.writeFloat(option.blue);
        buf.writeDouble(option.end.x);
        buf.writeDouble(option.end.y);
        buf.writeDouble(option.end.z);
        buf.writeFloat(option.initialWidth);
        buf.writeFloat(option.width);
        buf.writeInt(option.randomOffset);
        buf.writeInt(option.speed);
        buf.writeInt(option.life);
        buf.writeFloat(option.fade);
    }, buf -> new ElectricChainParticleOption(
            buf.readDouble(), buf.readDouble(), buf.readDouble(),
            buf.readDouble(), buf.readDouble(), buf.readDouble(),
            buf.readFloat(), buf.readFloat(),
            buf.readInt(), buf.readInt(), buf.readInt(), buf.readFloat()));

    public static final MapCodec<ElectricChainParticleOption> MAP_CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    Codec.FLOAT.fieldOf("red").forGetter(d -> d.red),
                    Codec.FLOAT.fieldOf("green").forGetter(d -> d.green),
                    Codec.FLOAT.fieldOf("blue").forGetter(d -> d.blue),
                    Codec.DOUBLE.fieldOf("endX").forGetter(d -> d.end.x),
                    Codec.DOUBLE.fieldOf("endY").forGetter(d -> d.end.y),
                    Codec.DOUBLE.fieldOf("endZ").forGetter(d -> d.end.z),
                    Codec.FLOAT.fieldOf("initialWidth").forGetter(d -> d.initialWidth),
                    Codec.FLOAT.fieldOf("width").forGetter(d -> d.width),
                    Codec.INT.fieldOf("randomOffset").forGetter(d -> d.randomOffset),
                    Codec.INT.fieldOf("speed").forGetter(d -> d.speed),
                    Codec.INT.fieldOf("life").forGetter(d -> d.life),
                    Codec.FLOAT.fieldOf("fade").forGetter(d -> d.fade)
            ).apply(instance, ElectricChainParticleOption::new));

    private final float red;
    private final float green;
    private final float blue;
    private final Vec3 end;
    private final float initialWidth;
    private final float width;
    private final int randomOffset;
    private final int speed;
    private final int life;
    private final float fade;

    public ElectricChainParticleOption(Vec3 endPos) {
        this(0.43F, 1, 0.88F, endPos.x, endPos.y, endPos.z, 1, 1, 1, 1, 20, 0.9);
    }

    public ElectricChainParticleOption(Vec3 color, Vec3 endPos, int offset, int speed, int lifeTime) {
        this(color.x, color.y, color.z, endPos.x, endPos.y, endPos.z, 1, 1, offset, speed, lifeTime, 0.9);
    }
    public ElectricChainParticleOption(Vec3 endPos, int offset, int speed, int lifeTime) {
        this(0.43F, 1, 0.88F, endPos.x, endPos.y, endPos.z, 1, 1, offset, speed, lifeTime, 0.9);
    }

    public ElectricChainParticleOption(double redC, double blueC, double greenC,
                                       double endX, double endY, double endZ,
                                       float startingWidth, float endingWidth,
                                       int offset, int particleSpeed, int lifetime, double timeTofade) {
        red = (float) redC;
        green = (float) blueC;
        blue = (float) greenC;
        end = new Vec3(endX, endY, endZ);
        initialWidth = startingWidth;
        width = endingWidth;
        randomOffset = offset;
        speed = particleSpeed;
        life = lifetime;
        fade = (float) timeTofade;
    }

    @Override public @NotNull ParticleType<?> getType() { return FWParticles.ELECTRIC_CHAIN.get(); }

//    @Override
//    public void writeToNetwork(@NotNull FriendlyByteBuf buf) {
//        buf.writeFloat(red);
//        buf.writeFloat(green);
//        buf.writeFloat(blue);
//        buf.writeDouble(end.x);
//        buf.writeDouble(end.y);
//        buf.writeDouble(end.z);
//        buf.writeFloat(initialWidth);
//        buf.writeFloat(width);
//        buf.writeInt(randomOffset);
//        buf.writeInt(speed);
//        buf.writeInt(life);
//        buf.writeFloat(fade);
//    }

//    @Override
//    public @NotNull String writeToString() {
////        return String.format(Locale.ROOT, "%s %.2f %.2f %.2f %.2f %.2f %s %s %s",
////                BuiltInRegistries.PARTICLE_TYPE.getKey(
////                        getType()),
////                red,
////                green,
////                blue,
////                originSize, this.size, this.speed, this.life, this.fade);
//        return "";
//    }

    public float getRed() { return red; }
    public float getGreen() { return green; }
    public float getBlue() { return blue; }

    public Vec3 getEndPos() { return end; }

    public float getInitialWidth() { return initialWidth; }
    public float getWidth() { return width; }

    public int getRandomOffset() { return randomOffset; }
    public int getSpeed() { return speed; }
    public int getLife() { return life; }
    public float getFade() { return fade; }
}
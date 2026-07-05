package nokunami.floral_warfare.client.particles;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.FriendlyByteBuf;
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
            Codec.INT.fieldOf("speed").forGetter(d -> d.speed),
            Codec.INT.fieldOf("life").forGetter(d -> d.life),
            Codec.FLOAT.fieldOf("fade").forGetter(d -> d.fade)
    ).apply(instance, ElectricChainParticleOption::new));
    public static final Deserializer<ElectricChainParticleOption> DESERIALIZER = new Deserializer<>() {
        public ElectricChainParticleOption fromCommand(ParticleType<ElectricChainParticleOption> particleType, StringReader reader) throws CommandSyntaxException {
            reader.expect(' ');
            float r = reader.readFloat();
            reader.expect(' ');
            float g = reader.readFloat();
            reader.expect(' ');
            float b = reader.readFloat();
            reader.expect(' ');
            double endX = reader.readDouble();
            reader.expect(' ');
            double endY = reader.readDouble();
            reader.expect(' ');
            double endZ = reader.readDouble();
            reader.expect(' ');
            float iW = reader.readFloat();
            reader.expect(' ');
            float w = reader.readFloat();
            reader.expect(' ');
            int speed = reader.readInt();
            reader.expect(' ');
            int life = reader.readInt();
            reader.expect(' ');
            float fade = reader.readFloat();
            return new ElectricChainParticleOption(r, g, b, endX, endY, endZ, iW, w, speed, life, fade);
        }

        public ElectricChainParticleOption fromNetwork(@NotNull ParticleType<ElectricChainParticleOption> pParticleType, FriendlyByteBuf buf) {
            return new ElectricChainParticleOption(
                    buf.readFloat(), buf.readFloat(), buf.readFloat(),
                    buf.readDouble(), buf.readDouble(), buf.readDouble(),
                    buf.readFloat(), buf.readFloat(),
                    buf.readInt(), buf.readInt(), buf.readFloat());
        }
    };
    private final float red;
    private final float green;
    private final float blue;
    private final Vec3 end;
    private final float initialWidth;
    private final float width;
    private final int speed;
    private final int life;
    private final float fade;

    public ElectricChainParticleOption(Vec3 endPos) {
        red = 1;
        green = 1;
        blue = 1;
        end = endPos;
        initialWidth = 1;
        width = 1;
        speed = 1;
        life = 20;
        fade = 20;
    }

    public ElectricChainParticleOption(Vec3 endPos, int lifeTime) {
        red = 1;
        green = 1;
        blue = 1;
        end = endPos;
        initialWidth = 1;
        width = 1;
        speed = 1;
        life = lifeTime;
        fade = 20;
    }

    public ElectricChainParticleOption(float redC, float blueC, float greenC,
                                       double endX, double endY, double endZ,
                                       float startingWidth, float endingWidth,
                                       int particleSpeed, int lifetime, float fadeDuration) {
        red = redC;
        green = blueC;
        blue = greenC;
        end = new Vec3(endX, endY, endZ);
        initialWidth = startingWidth;
        width = endingWidth;
        speed = particleSpeed;
        life = lifetime;
        fade = fadeDuration;
    }

    @Override public @NotNull ParticleType<?> getType() { return FWParticles.ELECTRIC_CHAIN.get(); }

    @Override
    public void writeToNetwork(@NotNull FriendlyByteBuf buf) {
        buf.writeFloat(red);
        buf.writeFloat(green);
        buf.writeFloat(blue);
        buf.writeDouble(end.x);
        buf.writeDouble(end.y);
        buf.writeDouble(end.z);
        buf.writeFloat(initialWidth);
        buf.writeFloat(width);
        buf.writeInt(speed);
        buf.writeInt(life);
        buf.writeFloat(fade);
    }

    @Override
    public @NotNull String writeToString() {
//        return String.format(Locale.ROOT, "%s %.2f %.2f %.2f %.2f %.2f %s %s %s",
//                BuiltInRegistries.PARTICLE_TYPE.getKey(
//                        getType()),
//                red,
//                green,
//                blue,
//                originSize, this.size, this.speed, this.life, this.fade);
        return "";
    }

    public float getRed() { return red; }
    public float getGreen() { return green; }
    public float getBlue() { return blue; }

    public Vec3 getEndPos() { return end; }

    public float getInitialWidth() { return initialWidth; }
    public float getWidth() { return width; }

    public int getSpeed() { return speed; }
    public int getLife() { return life; }
    public float getFade() { return fade; }
}
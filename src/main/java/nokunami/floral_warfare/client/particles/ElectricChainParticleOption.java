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

import java.util.Locale;

public class ElectricChainParticleOption implements ParticleOptions {
    public static final Codec<ElectricChainParticleOption> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.FLOAT.fieldOf("red").forGetter(d -> d.red),
            Codec.FLOAT.fieldOf("green").forGetter(d -> d.green),
            Codec.FLOAT.fieldOf("blue").forGetter(d -> d.blue),
            Codec.DOUBLE.fieldOf("endX").forGetter(d -> d.end.x),
            Codec.DOUBLE.fieldOf("endY").forGetter(d -> d.end.y),
            Codec.DOUBLE.fieldOf("endZ").forGetter(d -> d.end.z),
            Codec.INT.fieldOf("randomOffset").forGetter(d -> d.randomOffset),
            Codec.INT.fieldOf("speed").forGetter(d -> d.speed),
            Codec.INT.fieldOf("life").forGetter(d -> d.life),
            Codec.FLOAT.fieldOf("fade").forGetter(d -> d.fade)
    ).apply(instance, ElectricChainParticleOption::new));
    public static final Deserializer<ElectricChainParticleOption> DESERIALIZER = new Deserializer<>() {
        public ElectricChainParticleOption fromCommand(ParticleType<ElectricChainParticleOption> particleType, StringReader reader) throws CommandSyntaxException {
            reader.expect(' ');
            double r = reader.readFloat();
            reader.expect(' ');
            double g = reader.readFloat();
            reader.expect(' ');
            double b = reader.readFloat();
            reader.expect(' ');
            double endX = reader.readFloat();
            reader.expect(' ');
            double endY = reader.readFloat();
            reader.expect(' ');
            double endZ = reader.readFloat();
            reader.expect(' ');
            int randomOffset = reader.readInt();
            reader.expect(' ');
            int speed = reader.readInt();
            reader.expect(' ');
            int life = reader.readInt();
            reader.expect(' ');
            float fade = reader.readFloat();
            return new ElectricChainParticleOption(r, g, b, endX, endY, endZ, randomOffset, speed, life, fade);
        }

        public ElectricChainParticleOption fromNetwork(@NotNull ParticleType<ElectricChainParticleOption> pParticleType, FriendlyByteBuf buf) {
            return new ElectricChainParticleOption(
                    buf.readFloat(), buf.readFloat(), buf.readFloat(),
                    buf.readFloat(), buf.readFloat(), buf.readFloat(),
                    buf.readInt(), buf.readInt(), buf.readInt(), buf.readFloat());
        }
    };
    private final float red, green, blue;
    private final Vec3 end;
    private final int randomOffset;
    private final int speed;
    private final int life;
    private final float fade;

    public ElectricChainParticleOption(Vec3 endPos) {
        this(0.43F, 1, 0.88F, endPos.x, endPos.y, endPos.z, 1, 1, 20, 0.9);
    }

    public ElectricChainParticleOption(Vec3 color, Vec3 endPos, int offset, int speed, int lifeTime) {
        this(color.x, color.y, color.z, endPos.x, endPos.y, endPos.z, offset, speed, lifeTime, 0.9);
    }
    public ElectricChainParticleOption(Vec3 endPos, int offset, int speed, int lifeTime) {
        this(0.43F, 1, 0.88F, endPos.x, endPos.y, endPos.z, offset, speed, lifeTime, 0.9);
    }

    public ElectricChainParticleOption(double redC, double blueC, double greenC,
                                       double endX, double endY, double endZ,
                                       int offset, int particleSpeed, int lifetime, double timeTofade) {
        red = (float) redC;
        green = (float) blueC;
        blue = (float) greenC;
        end = new Vec3(endX, endY, endZ);
        randomOffset = offset;
        speed = particleSpeed;
        life = lifetime;
        fade = (float) timeTofade;
    }

    @Override public @NotNull ParticleType<?> getType() { return FWParticles.ELECTRIC_CHAIN.get(); }

    @Override
    public void writeToNetwork(@NotNull FriendlyByteBuf buf) {
        buf.writeFloat(red);
        buf.writeFloat(green);
        buf.writeFloat(blue);
        buf.writeFloat((float) end.x);
        buf.writeFloat((float) end.y);
        buf.writeFloat((float) end.z);
        buf.writeInt(randomOffset);
        buf.writeInt(speed);
        buf.writeInt(life);
        buf.writeFloat(fade);
    }

    @Override
    public @NotNull String writeToString() {
        return String.format(Locale.ROOT, "%s.2f %.2f %.2f %.2f %.2f %.2f %s %s %s %.2f",
                red, green, blue,
                end.x, end.y, end.z,
                randomOffset, speed,
                life, fade);
    }

    public float getRed() { return red; }
    public float getGreen() { return green; }
    public float getBlue() { return blue; }

    public Vec3 getEndPos() { return end; }

    public int getRandomOffset() { return randomOffset; }
    public int getSpeed() { return speed; }
    public int getLife() { return life; }
    public float getFade() { return fade; }
}
package nokunami.floral_warfare.client.particles;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.FriendlyByteBuf;
import nokunami.floral_warfare.common.registries.FWParticles;
import org.jetbrains.annotations.NotNull;

import java.util.Locale;

public class DropletSpellParticleOption implements ParticleOptions {
    public static final Codec<DropletSpellParticleOption> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.FLOAT.fieldOf("red").forGetter(d -> d.red),
            Codec.FLOAT.fieldOf("green").forGetter(d -> d.green),
            Codec.FLOAT.fieldOf("blue").forGetter(d -> d.blue),
            Codec.INT.fieldOf("lifeTime").forGetter(d -> d.lifeTime),
            Codec.FLOAT.fieldOf("lifeTime").forGetter(d -> d.power)
    ).apply(instance, DropletSpellParticleOption::new));
    public static final Deserializer<DropletSpellParticleOption> DESERIALIZER = new Deserializer<>() {
        public @NotNull DropletSpellParticleOption fromCommand(@NotNull ParticleType<DropletSpellParticleOption> particleType, StringReader reader) throws CommandSyntaxException {
            reader.expect(' ');
            float r = reader.readFloat();
            reader.expect(' ');
            float g = reader.readFloat();
            reader.expect(' ');
            float b = reader.readFloat();
            reader.expect(' ');
            int life = reader.readInt();
            reader.expect(' ');
            float power = reader.readFloat();
            return new DropletSpellParticleOption(r, g, b, life, power);
        }

        public DropletSpellParticleOption fromNetwork(@NotNull ParticleType<DropletSpellParticleOption> pParticleType, FriendlyByteBuf buf) {
            return new DropletSpellParticleOption(buf.readFloat(), buf.readFloat(), buf.readFloat(), buf.readInt(), buf.readFloat());
        }
    };

    private final float red;
    private final float green;
    private final float blue;
    private final int lifeTime;
    private final float power;

    public DropletSpellParticleOption(float r, float g, float b, float powerMultiplier) {
        this(r, g, b, (int) (8 / (Math.random() * 0.8D + 0.2D)), powerMultiplier);
    }

    public DropletSpellParticleOption(float r, float g, float b, int life, float powerMultiplier) {
        red = r;
        green = g;
        blue = b;
        lifeTime = life;
        power = powerMultiplier;
    }

    @Override public @NotNull ParticleType<?> getType() { return FWParticles.DROPLET_SPELL.get(); }

    @Override
    public void writeToNetwork(FriendlyByteBuf buf) {
        buf.writeFloat(red);
        buf.writeFloat(green);
        buf.writeFloat(blue);
        buf.writeInt(lifeTime);
        buf.writeFloat(power);
    }

    @Override
    public @NotNull String writeToString() {
        return String.format(Locale.ROOT, "%s.2f %.2f %.2f %s %.2f",
                red, green, blue,
                lifeTime, power);
    }

    public float getRed() { return red; }
    public float getGreen() { return green; }
    public float getBlue() { return blue; }
    public int getLifeTime() { return lifeTime; }
    public float getPower() { return power; }
}
package nokunami.floral_warfare.common.item;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.client.particles.ElectricChainParticleOption;
import org.jetbrains.annotations.NotNull;

public class TestElectricChainItem extends Item {

    public TestElectricChainItem() { super(new Properties()); }

    @Override
    public @NotNull InteractionResult useOn(@NotNull UseOnContext context) {
        var level = context.getLevel();
        var pos = context.getClickLocation();
        var player = context.getPlayer();

        if (player != null) {
            var particle = new ElectricChainParticleOption(pos, 80);
            level.addParticle(particle, player.getX(), player.getEyeY(), player.getZ(), 0.0D, 0.0D, 0.0D);
            var source = player.position();
            Vec3 direction = pos.subtract(source);
            double distance = direction.length();
            Vec3 unitVector = direction.normalize();

            for (double i = 0; i <= distance; i++) {
                Vec3 pos1 = source.add(unitVector.scale(i));
                // Use addParticle or addAlwaysVisibleParticle if you want it seen from far away
                level.addAlwaysVisibleParticle(ParticleTypes.FLAME, pos1.x, pos1.y, pos1.z, 0.0, 0.0, 0.0);
            }
        }

        return super.useOn(context);
    }
}
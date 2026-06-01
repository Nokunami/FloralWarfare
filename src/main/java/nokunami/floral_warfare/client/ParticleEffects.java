package nokunami.floral_warfare.client;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.network.FWNet;
import nokunami.floral_warfare.common.network.client.ParticleS2CPacket;
import nokunami.floral_warfare.common.registries.FWParticles;

public class ParticleEffects {

    public static void sendTest(LivingEntity living, Level level) {
        if (!level.isClientSide()) {
            double posX = living.getX();
            double posY = living.getY() + 0.3F;
            double posZ = living.getZ();
            float size = 3.0F;
            for (ServerPlayer serverplayer : ((ServerLevel) level).players()) {
                if (serverplayer.distanceToSqr(Vec3.atCenterOf(living.blockPosition())) < 1024.0D) {
                    ParticleS2CPacket packet = new ParticleS2CPacket();
                    for (float i = -size; i <= size; ++i) {
                        for (float j = -size; j <= size; ++j) {
                            for (float k = -size; k <= size; ++k) {
                                double speedX = (double) j + (living.getRandom().nextDouble() - living.getRandom().nextDouble()) * 0.5D;
                                double speedY = (double) i + (living.getRandom().nextDouble() - living.getRandom().nextDouble()) * 0.5D;
                                double speedZ = (double) k + (living.getRandom().nextDouble() - living.getRandom().nextDouble()) * 0.5D;
                                double divide = (double) Mth.sqrt((float) (speedX * speedX + speedY * speedY + speedZ * speedZ)) / 0.5 + living.getRandom().nextGaussian() * 0.05D;
                                speedX = speedX / divide;
                                speedY = speedY / divide;
                                speedZ = speedZ / divide;
                                packet.queueParticle(FWParticles.CHERRY_BOMB_SMOKE_DARK.get(), false, posX, posY, posZ, speedX, speedY, speedZ);
                                if (i != -size && i != size && j != -size && j != size) {
                                    k += size * 2 - 1;
                                }
                            }
                        }
                    }
                    FWNet.sendTo(serverplayer, packet);
//                Cataclysm.NETWORK_WRAPPER.send(PacketDistributor.PLAYER.with(() -> serverplayer), packet);
                }
            }
        }
    }

    public static void sendCherryBombExplosionParticle(LivingEntity living) {
        if (!living.level().isClientSide()) {
            double d0 = living.getX();
            double d1 = living.getY() + 0.3F;
            double d2 = living.getZ();
            float size = 3;
            for (ServerPlayer serverplayer : ((ServerLevel) living.level()).players()) {
                if (serverplayer.distanceToSqr(Vec3.atCenterOf(living.blockPosition())) < Mth.square(32)) {
                    ParticleS2CPacket packet = new ParticleS2CPacket();
                    for (float i = -size; i <= size; ++i) {
                        for (float j = -size; j <= size; ++j) {
                            for (float k = -size; k <= size; ++k) {
                                double scale = 2000000;
                                double d3 = (double) j + (living.getRandom().nextDouble() - living.getRandom().nextDouble()) * scale;
                                double d4 = (double) i + (living.getRandom().nextDouble() - living.getRandom().nextDouble()) * scale;
                                double d5 = (double) k + (living.getRandom().nextDouble() - living.getRandom().nextDouble()) * scale;
                                double d6 = (double) Mth.sqrt((float) (d3 * d3 + d4 * d4 + d5 * d5)) / 2 + living.getRandom().nextGaussian() * 5D;
//                                d3 = j;
//                                d4 = i;
//                                d5 = k;
                                packet.queueParticle(FWParticles.CHERRY_BOMB_SMOKE_DARK.get(), false, d0 , d1, d2, d3 / d6, d4 / d6, d5 / d6);
                                packet.queueParticle(FWParticles.CHERRY_BOMB_SMOKE_LIGHT.get(), false, d0 , d1, d2, d3 / d6, d4 / d6, d5 / d6);
//                                packet.queueParticle(FWParticles.CHERRY_BOMB_SMOKE_DARK.get(), false, d0 , d1, d2, d3, d4, d5);
//                                packet.queueParticle(FWParticles.CHERRY_BOMB_SMOKE_LIGHT.get(), false, d0 , d1, d2, d3, d4, d5);
                                if (i != -size && i != size && j != -size && j != size) {
                                    k += size * 2 - 1;
                                }
                            }
                        }
                    }
                    FWNet.sendTo(serverplayer, packet);
                }
            }
        }
    }

    public static void cherryBomb(LivingEntity living) {
        if (!living.level().isClientSide()) {
            var pos = new Vec3(living.getX(), living.getY() + 0.3, living.getZ());
            var vecSize = new Vec3(8, 2, 8);
            var vecScale = new Vec3(2, 0, 2);
            for (ServerPlayer serverplayer : ((ServerLevel) living.level()).players()) {
                if (serverplayer.distanceToSqr(Vec3.atCenterOf(living.blockPosition())) < Mth.square(32)) {
                    ParticleS2CPacket packet = new ParticleS2CPacket();
                    double size = 2;
                    double sizeH = size / 2;
                    for (double x = -size; x <= size; ++x) {
                        for (double y = -size; y <= size; ++y) {
                            for (double z = -size; z <= size; ++z) {
                                var particle = new Vec3(x, y, z);
                                var speed = speed(particle, living.getRandom(), vecScale);
                                var speed1 = new Vec3(x, 0, z).scale(0.15);
                                double posX = pos.x + x;
                                double posY = pos.y + y;
                                double posZ = pos.z + z;
                                double divide = (double) Mth.sqrt((float) (speed.x * speed.x + speed.y * speed.y + speed.z * speed.z)) / 1.2 + living.getRandom().nextGaussian() * 0.05D;
                                speed = new Vec3(speed.x / divide, speed.y / divide, speed.z / divide);
                                final boolean b = x >= -sizeH && x <= sizeH && z >= -sizeH && z <= sizeH;
                                if (!b) packet.queueParticle(FWParticles.CHERRY_BOMB_SMOKE_DARK.get(), false, pos, speed.multiply(1.15, 0.25, 1.15));
                                packet.queueParticle(FWParticles.CHERRY_BOMB_SMOKE_LIGHT.get(), false, pos, speed.multiply(1, 1.6, 1));
                            }
                        }
                    }
                    FWNet.sendTo(serverplayer, packet);
                }
            }
        }
    }

    public static Vec3 speed(Vec3 pos, RandomSource random, Vec3 scale) {
        return new Vec3(
                pos.x + random.nextDouble() - random.nextDouble() * scale.x,
                pos.y + random.nextDouble() - random.nextDouble() * scale.y,
                pos.z + random.nextDouble() - random.nextDouble() * scale.z
        );
    }
}

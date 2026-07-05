package nokunami.floral_warfare.client.events;

import net.minecraft.network.FriendlyByteBuf;

public class ClientGardenRaidInfo {
    float beaconHealth;
    float timerPercent;
    int time, totalTime;
    int wave, totalWaves;
    int zombies, totalZombies;

    public float getBeaconHealth() { return beaconHealth; }
    public ClientGardenRaidInfo setBeaconHealth(float health) { beaconHealth = health; return this; }

    public float getTimerPercent() { return timerPercent; }
    public ClientGardenRaidInfo setTimerPercent(float time) { timerPercent = time; return this; }

    public float getTime() { return time; }
    public ClientGardenRaidInfo setTime(int i) { time = i; return this; }

    public float getTotalTime() { return totalTime; }
    public ClientGardenRaidInfo setTotalTime(int i) { totalTime = i; return this; }

    public float getWave() { return wave; }
    public ClientGardenRaidInfo setWave(int i) { wave = i; return this; }

    public float getTotalWaves() { return totalWaves; }
    public ClientGardenRaidInfo setTotalWaves(int i) { totalWaves = i; return this; }

    public float getZombies() { return zombies; }
    public ClientGardenRaidInfo setZombies(int i) { zombies = i; return this; }

    public float getTotalZombies() { return totalZombies; }
    public ClientGardenRaidInfo setTotalZombies(int i) { totalZombies = i; return this; }

    public static ClientGardenRaidInfo readBuffer(FriendlyByteBuf buf) {
        return new ClientGardenRaidInfo()
                .setBeaconHealth(buf.readFloat())
                .setTimerPercent(buf.readFloat())
                .setTime(buf.readInt())
                .setTotalTime(buf.readInt())
                .setWave(buf.readInt())
                .setTotalWaves(buf.readInt())
                .setZombies(buf.readInt())
                .setTotalZombies(buf.readInt())
                ;
    }

    public static void toBytes(FriendlyByteBuf buf, ClientGardenRaidInfo info) {
        buf.writeFloat(info.beaconHealth);
        buf.writeFloat(info.timerPercent);
        buf.writeInt(info.time);
        buf.writeInt(info.totalTime);
        buf.writeInt(info.wave);
        buf.writeInt(info.totalWaves);
        buf.writeInt(info.zombies);
        buf.writeInt(info.totalZombies);
    }
}
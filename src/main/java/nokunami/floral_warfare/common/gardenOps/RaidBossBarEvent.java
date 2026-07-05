package nokunami.floral_warfare.common.gardenOps;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.BossEvent;
import nokunami.floral_warfare.client.events.ClientGardenRaidInfo;
import nokunami.floral_warfare.common.network.FWNet;
import nokunami.floral_warfare.common.network.client.RaidBarUpdateS2CPacket;
import org.jetbrains.annotations.NotNull;

import java.util.HashSet;
import java.util.Set;

// Credits: Goety mod
public class RaidBossBarEvent extends ServerBossEvent {
    private final Set<ServerPlayer> players = new HashSet<>();
    protected float beaconHealth;
    protected float timerPercent;
    protected int time, totalTime;
    protected int wave, totalWaves;
    protected int zombies, totalZombies;

    public RaidBossBarEvent(Component component) {
        super(component, BossEvent.BossBarColor.GREEN, BossEvent.BossBarOverlay.PROGRESS);
        beaconHealth = 1;
        timerPercent = 1;
    }

//    public void update() {
//        this.setProgress(this.boss.getHealth() / this.boss.getMaxHealth());
//        Iterator<ServerPlayer> it = this.getPlayers().iterator();
//
//        while(it.hasNext()) {
//            ServerPlayer player = it.next();
//            if (this.boss.getSensing().hasLineOfSight(player)) {
//                super.addPlayer(player);
//                it.remove();
//            }
//        }
//
//    }
    public void update() {
        for (ServerPlayer player : players) {
            FWNet.sendToClient(player, new RaidBarUpdateS2CPacket(getId(), false,
                    new ClientGardenRaidInfo()
                            .setBeaconHealth(getBeaconHealth())
                            .setTimerPercent(getTimerPercent())
                            .setWave(getWave())
                            .setTotalWaves(getTotalWaves())
                            .setZombies(getZombies())
                            .setTotalZombies(getTotalZombies())
            ));
        }
    }

    public float getBeaconHealth() { return beaconHealth; }
    public void setBeaconHealth(float health) { beaconHealth = health; }

    public float getTimerPercent() { return timerPercent; }
    public void setTimerPercent(float time) { timerPercent = time; }

    public int getTime() { return time; }
    public void setTime(int i) { time = i; }

    public int getTotalTime() { return totalTime; }
    public void setTotalTime(int i) { totalTime = i; }

    public int getWave() { return wave; }
    public void setWave(int i) { wave = i; }

    public int getTotalWaves() { return totalWaves; }
    public void setTotalWaves(int i) { totalWaves = i; }

    public int getZombies() { return zombies; }
    public void setZombies(int i) { zombies = i; }

    public int getTotalZombies() { return totalZombies; }
    public void setTotalZombies(int i) { totalZombies = i; }

    public void addPlayer(@NotNull ServerPlayer player) {
        FWNet.sendToClient(player, new RaidBarUpdateS2CPacket(getId(), false,
                new ClientGardenRaidInfo()
                        .setBeaconHealth(beaconHealth)
        ));
        players.add(player);
        super.addPlayer(player);
    }

    public void removePlayer(@NotNull ServerPlayer player) {
        super.removePlayer(player);
        players.remove(player);
        FWNet.sendToClient(player, new RaidBarUpdateS2CPacket(getId(), true,
                new ClientGardenRaidInfo()
                        .setBeaconHealth(beaconHealth)
        ));
    }
}
package nokunami.floral_warfare.common.gardenOps;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerBossEvent;

// Credits: Goety mod
public class RaidBossBarEvent extends ServerBossEvent {

    public RaidBossBarEvent(Component component, BossBarColor barColor, BossBarOverlay barOverlay) {
        super(component, barColor, barOverlay);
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

//    public void addPlayer(ServerPlayer player) {
//        FWNet.sendToClient(player, new RaidBarUpdateS2CPacket(this.getId(), this.boss, false));
//        if (this.boss.getSensing().hasLineOfSight(player)) {
//            super.addPlayer(player);
//        } else {
//            this.getPlayers().add(player);
//        }
//
//    }

//    public void removePlayer(ServerPlayer player) {
//        super.removePlayer(player);
//        getPlayers().remove(player);
//        FWNet.sendToClient(player, new RaidBarUpdateS2CPacket(getId(), this.boss, true));
//    }
}

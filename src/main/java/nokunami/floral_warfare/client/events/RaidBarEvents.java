package nokunami.floral_warfare.client.events;

import net.minecraft.world.entity.Mob;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

// Credits: Polarice3's Goety mod
// https://github.com/Polarice3/Goety-2/blob/1.20/src/main/java/com/Polarice3/Goety/client/events/BossBarEvent.java
public class RaidBarEvents {
    public static Map<UUID, Mob> BOSS_BARS = new HashMap<>();

    public static void addBossBar(UUID id, Mob mob){ BOSS_BARS.put(id, mob); }

    public static void removeBossBar(UUID id, Mob mob){ BOSS_BARS.remove(id, mob); }
}
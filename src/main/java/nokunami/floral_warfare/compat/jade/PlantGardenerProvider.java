package nokunami.floral_warfare.compat.jade;

import net.minecraft.client.Minecraft;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import nokunami.floral_warfare.api.GardenGrown;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import org.jetbrains.annotations.NotNull;
import snownee.jade.api.EntityAccessor;
import snownee.jade.api.IEntityComponentProvider;
import snownee.jade.api.IServerDataProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;
import snownee.jade.util.CommonProxy;

import java.util.UUID;

public enum PlantGardenerProvider implements IEntityComponentProvider, IServerDataProvider<EntityAccessor> {
    INSTANCE;

    public void appendTooltip(ITooltip tooltip, EntityAccessor accessor, IPluginConfig config) {
        String name;
        if (accessor.getServerData().contains("GardenerName")) {
            name = accessor.getServerData().getString("GardenerName");
        } else {
            Entity entity = accessor.getEntity();
            UUID gardenerUUID = null;
            if (entity instanceof GardenGrown grown) {
                gardenerUUID = grown.getOwnerUUID();
            }

            if (gardenerUUID == null) {
                return;
            }

            name = CommonProxy.getLastKnownUsername(gardenerUUID);
            if (name == null) {
                name = "???";
            }
        }
        Player p = Minecraft.getInstance().player;
        boolean pressedShiftKey = p != null && p.isSecondaryUseActive();
        if (accessor.getEntity() instanceof AbstractPlant abstractPlant && !abstractPlant.isTamed() || pressedShiftKey) tooltip.add(Component.translatable("jade.floral_warfare.gardenr", name));
//        if (accessor.getEntity() instanceof AbstractPlant abstractPlant) {
//            if (abstractPlant.getGardenerUUID() != null && abstractPlant.getGardener() != null)
//                tooltip.add(Component.translatable("jade.floral_warfare.gardenr", abstractPlant.getGardener().getName()));
//        }
    }

    @Override
    public void appendServerData(CompoundTag data, @NotNull EntityAccessor accessor) {
        MinecraftServer server = accessor.getLevel().getServer();
        if (server == null || !server.isSingleplayerOwner(accessor.getPlayer().getGameProfile()) || !(accessor.getEntity() instanceof AbstractPlant)) {
            Entity entity = accessor.getEntity();
            UUID gardenerUUID = null;
            if (entity instanceof GardenGrown grown) {
                gardenerUUID = grown.getOwnerUUID();
            }

            if (gardenerUUID != null) {
                String name = CommonProxy.getLastKnownUsername(gardenerUUID);
                if (name != null) {
                    data.putString("GardenerName", name);
                }
            }
        }
    }

    @Override
    public ResourceLocation getUid() { return FWJadeIdentifier.FW_PLANT_GARDENER; }
}
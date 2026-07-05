package nokunami.floral_warfare.common.almanac;

import net.minecraft.Util;
import net.minecraft.network.chat.Component;
import net.minecraftforge.registries.RegistryManager;
import nokunami.floral_warfare.common.registries.FWCustomRegistries;

import javax.annotation.Nullable;

//TODO.
public abstract class AbstractAlmanacEntry {
    @Nullable
    private String descriptionId;
    @Nullable
    private Component description;

    public String getDescriptionId() {
        var makeDescriptionId = RegistryManager.ACTIVE.getRegistry(FWCustomRegistries.ALMANAC_ENTRY).getKey(this);
        return descriptionId == null ? descriptionId = Util.makeDescriptionId("almanac_entry", makeDescriptionId) : descriptionId;
    }

    public Component getDescription() {
        return description == null ? description = Component.translatable(getDescriptionId()) : description;
    }
}

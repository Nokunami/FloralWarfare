package nokunami.floral_warfare.common.block.state.properties;

import net.minecraft.util.StringRepresentable;

public enum ZenBeaconPart implements StringRepresentable {
    BOTTOM("bottom"),
    TOP("top");

    private final String name;

    private ZenBeaconPart(String pName) {
        this.name = pName;
    }

    public String toString() {
        return this.name;
    }

    public String getSerializedName() {
        return this.name;
    }
}

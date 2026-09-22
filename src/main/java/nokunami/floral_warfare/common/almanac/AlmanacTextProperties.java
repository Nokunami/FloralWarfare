package nokunami.floral_warfare.common.almanac;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;

import javax.annotation.Nullable;

public class AlmanacTextProperties {
    private boolean shadow = true;
    private int defaultColor = 16766467;

    public AlmanacTextProperties() { }

    public boolean shadow() { return shadow; }
    public AlmanacTextProperties hideShadow() { shadow = false; return this;}

    public int defaultColor() { return defaultColor; }
    public AlmanacTextProperties setDefaultColor(int color) { defaultColor = color; return this; }
    public AlmanacTextProperties setOptionalDefaultColor(@Nullable Style style) {
        if (style != null && style.getColor() != null) defaultColor = style.getColor().getValue();
        return this; }

    public static AlmanacTextProperties textProperties() { return new AlmanacTextProperties(); }

    public AlmanacTextProperties(FriendlyByteBuf buf) {
        shadow = buf.readBoolean();
        defaultColor = buf.readInt();
    }
    public static void toNetwork(AlmanacTextProperties properties, FriendlyByteBuf buf) {
        buf.writeBoolean(properties.shadow());
        buf.writeInt(properties.defaultColor());
    }
}
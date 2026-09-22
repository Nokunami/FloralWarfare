package nokunami.floral_warfare.common.almanac;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;

public class AlmanacTextHolder {
    Component component;
    AlmanacTextProperties properties;

    public AlmanacTextHolder(Component almanacText, AlmanacTextProperties textProperties) {
        component = almanacText;
        properties = textProperties;
    }

    public Component getComponent() { return component; }
    public int getColor() { return getComponent().getStyle().getColor() != null ? getComponent().getStyle().getColor().getValue() : properties.defaultColor(); }

    public AlmanacTextProperties getProperties() { return properties; }

    public AlmanacTextHolder(FriendlyByteBuf buf) {
        component = buf.readComponent();
        properties = new AlmanacTextProperties(buf);
    }
    public static void toNetwork(FriendlyByteBuf buf, AlmanacTextHolder holder) {
        buf.writeComponent(holder.component);
        AlmanacTextProperties.toNetwork(holder.properties, buf);
    }
}

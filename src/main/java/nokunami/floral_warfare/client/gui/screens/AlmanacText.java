package nokunami.floral_warfare.client.gui.screens;

import net.minecraft.ChatFormatting;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentUtils;

import java.util.List;

public class AlmanacText {
    private Component component;
    private int color = 6898986;
    private boolean hasDropShadow = false;
    private boolean adminOnly = false;
    private boolean shift = false;

    public static AlmanacText component(Component c) {
        return new AlmanacText().setComponent(c);
    }

    public Component getComponent() { return component; }
    public AlmanacText setComponent(Component c) { component = c; return this; }
    public AlmanacText append(Component c, boolean added) {
        if (c != null && added) {
            if (getComponent() != null) {
                var comp = component;
                comp.copy().append(c);
                component = comp;
//                getComponent().copy().append(c);
            } else component = c;
        }
        return this;
    }

    public int getColor() { return color; }
    public AlmanacText setColor(int i) { color = i; return this; }
    public AlmanacText setColor(ChatFormatting chatFormatting) { if (chatFormatting.getColor() != null) color = chatFormatting.getColor(); return this; }

    public boolean hasDropShadow() { return hasDropShadow; }
    public AlmanacText setDropShadow(boolean b) { hasDropShadow = b; return this; }

    public boolean isAdminOnly() { return adminOnly; }
    public AlmanacText setAdminOnly(boolean b) { adminOnly = b; return this; }

    public boolean isSecondaryUsed() { return shift; }
    public AlmanacText requiresShift(boolean b) { shift = b; return this; }

    public static List<AlmanacText> readBuffer(FriendlyByteBuf buf) {
        return buf.readList(list -> {
            Component component = list.readNullable(FriendlyByteBuf::readComponent);
            int color = list.readInt();
            boolean noShadow = list.readBoolean();
            boolean adminOnly = list.readBoolean();
            boolean requiresShift = list.readBoolean();
            return new AlmanacText()
                    .setComponent(component)
                    .setColor(color)
                    .setDropShadow(noShadow)
                    .setAdminOnly(adminOnly)
                    .requiresShift(requiresShift)
                    ;
        });
    }

    public static void writeToBytes(FriendlyByteBuf buf, AlmanacText text) {
        buf.writeNullable(text.getComponent(), (buf2, component) -> buf2.writeComponent(ComponentUtils.fromMessage(component)));
        buf.writeInt(text.getColor());
        buf.writeBoolean(text.hasDropShadow());
        buf.writeBoolean(text.isAdminOnly());
        buf.writeBoolean(text.isSecondaryUsed());
    }
}
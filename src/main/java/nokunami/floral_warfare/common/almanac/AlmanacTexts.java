package nokunami.floral_warfare.common.almanac;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

public class AlmanacTexts {
    private List<AlmanacTextHolder> texts = new ArrayList<>();
    private int defaultColor = 16766467;

    public AlmanacTexts() { }

    public AlmanacTexts(@Nullable Style style) {
        if (style != null && style.getColor() != null)
            defaultColor = style.getColor().getValue();
    }

    public AlmanacTexts(int color) { defaultColor = color; }

    public void add(Component component) { texts.add(new AlmanacTextHolder(component, new AlmanacTextProperties())); }
    public void add(Component component, AlmanacTextProperties properties) {
        texts.add(new AlmanacTextHolder(component, properties.setDefaultColor(defaultColor)));
    }

    public List<AlmanacTextHolder> getTexts() { return texts; }

    public AlmanacTextHolder get(int i) { return texts.get(i); }

    public boolean isEmpty() { return getTexts().isEmpty(); }

    public AlmanacTexts(FriendlyByteBuf buf) {
        texts = buf.readList(AlmanacTextHolder::new);
        defaultColor = buf.readInt();
    }
    public static void writeToBytes(AlmanacTexts texts, FriendlyByteBuf buf) {
        buf.writeCollection(texts.getTexts(), AlmanacTextHolder::toNetwork);
        buf.writeInt(texts.defaultColor);
    }
}
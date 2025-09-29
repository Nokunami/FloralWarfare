package nokunami.floral_warfare.client.render;

public class TextureStateValue {
    public static final int base = 0;
    public static final int baseBlink = 1;
    public static final int sad = 2;
    public static final int sadBlink = 3;
    public static final int downOrDead = 4;
    public static final int sleep = 5;
    public static final int sleepAlt = 6;

    public static String getTextureState(int value) {
        return switch (value) {
            case baseBlink -> "_blink.png";
            case sad -> "_sad.png";
            case sadBlink -> "_sad_blink.png";
            case downOrDead -> "_dying.png";
            case sleep -> "_sleep_0.png";
            case sleepAlt -> "_sleep_1.png";
            default -> ".png";
        };
    }
}

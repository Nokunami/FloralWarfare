package nokunami.floral_warfare.common.entity.ai;

public enum PlantPersonality {
    MOOD("mood", 0),
    CHEERFUL("cheerful", 1),
    COURAGEOUS("courageous", 2),
    DETERMINED("determined", 3),
    INSECURE("insecure", 4),
    NARCISSISTIC("narcissistic", 5),
    NEUROTIC("neurotic", 6),
    SAGE("sage", 7);

    private final String name;
    private final int id;

    PlantPersonality(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String string() {
        return name;
    }
    public int id() {
        return id;
    }
}

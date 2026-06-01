package nokunami.floral_warfare.common.item;

public enum PlantCosmeticType {
    CUSTOM("custom"),
    FLOWER_HEAD("flower_head"),
    PEA_HEAD("pea_head")
    ;

    final String id;
    PlantCosmeticType(String id) { this.id = id; }
    public String getId() { return id; }
}

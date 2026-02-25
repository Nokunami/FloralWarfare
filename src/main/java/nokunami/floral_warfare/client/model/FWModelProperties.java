package nokunami.floral_warfare.client.model;

public class FWModelProperties {
    float partialTick, ageInTicks;
    float limbSwing, limbSwingAmount;
    float bodyRotation, bodyRotationAmount;
    float fall;

    public FWModelProperties ticks(float pTick, float ageTicks) {
        partialTick = pTick;
        ageInTicks = ageTicks;
        return this;
    }

    public FWModelProperties limbSwings(float position, float speed) {
        limbSwing = position;
        limbSwingAmount = speed;
        return this;
    }

    public FWModelProperties bodyRotation(float position, float speed) {
        bodyRotation = position;
        bodyRotationAmount = speed;
        return this;
    }

    public FWModelProperties fall(float amount) {
        fall = amount;
        return this;
    }

    public float partialTick() { return partialTick; }
    public float ageInTicks() { return ageInTicks; }
    public float limbSwing() { return limbSwing; }
    public float limbSwingAmount() { return limbSwingAmount; }
    public float bodyRotation() { return bodyRotation; }
    public float bodyRotationAmount() { return bodyRotationAmount; }
    public float fall() { return fall; }
}

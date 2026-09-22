package nokunami.floral_warfare.client.model;

import net.minecraft.world.entity.WalkAnimationState;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractBrainMuncher;

public class FWModelProperties {
    float partialTick, ageInTicks;
    float limbSwing, limbSwingAmount;
    float leafSwing, leafSwingAmount;
    float bodyRotation, bodyRotationAmount;
    float fall;
    float netHeadYaw, headPitch;

    public FWModelProperties() { }

    public FWModelProperties(AbstractPlant plant, float pTick, float ageTicks, float netHeadYaw, float headPitch) {
        this(plant, pTick, ageTicks);
        setHeadYawPitch(netHeadYaw, headPitch);
    }
    public FWModelProperties(AbstractPlant plant, float pTick, float ageTicks) {
        ticks(pTick, ageTicks);
        setLimbSwings(plant.walkAnimation, plant.isBaby());
        setLeafSwings(plant.customWalkAnim, plant.isBaby());
        setBodyRotation(plant.bodyRotation);
        setFall(plant.fall(partialTick));
    }
    public FWModelProperties(AbstractBrainMuncher brainMuncher, float pTick, float ageTicks) {
        ticks(pTick, ageTicks);
        setLimbSwings(brainMuncher.walkAnimation, brainMuncher.isBaby());
        setLeafSwings(brainMuncher.customWalkAnim, brainMuncher.isBaby());
//        setBodyRotation(brainMuncher.bodyRotation);
//        setFall(brainMuncher.fall(partialTick));
    }

    public FWModelProperties ticks(float pTick, float ageTicks) {
        partialTick = pTick;
        ageInTicks = ageTicks;
        return this;
    }

    public FWModelProperties setLimbSwings(WalkAnimationState state, boolean isBaby) {
        limbSwing = state.position(partialTick) * (isBaby ? 3 : 1);
        limbSwingAmount = state.speed(partialTick);
        return this;
    }

    public FWModelProperties setLimbSwings(float position, float speed) {
        limbSwing = position;
        limbSwingAmount = speed;
        return this;
    }

    public FWModelProperties setLeafSwings(WalkAnimationState state, boolean isBaby) {
        leafSwing = state.position(partialTick) * (isBaby ? 3 : 1);
        leafSwingAmount = state.speed(partialTick);
        return this;
    }

    public FWModelProperties setLeafSwings(float position, float speed) {
        leafSwing = position;
        leafSwingAmount = speed;
        return this;
    }

    public FWModelProperties setBodyRotation(WalkAnimationState state) {
        bodyRotation = state.position(partialTick);
        bodyRotationAmount = state.speed(partialTick);
        return this;
    }

    public FWModelProperties setBodyRotation(float position, float speed) {
        bodyRotation = position;
        bodyRotationAmount = speed;
        return this;
    }

    public FWModelProperties setFall(float amount) {
        fall = amount;
        return this;
    }

    public FWModelProperties setHeadYawPitch(float netHeadYaw, float headPitch) {
        this.netHeadYaw = netHeadYaw;
        this.headPitch = headPitch;
        return this;
    }

    public float partialTick() { return partialTick; }
    public float ageInTicks() { return ageInTicks; }
    public float limbSwing() { return limbSwing; }
    public float limbSwingAmount() { return limbSwingAmount; }
    public float leafSwing() { return leafSwing; }
    public float leafSwingAmount() { return leafSwingAmount; }
    public float bodyRotation() { return bodyRotation; }
    public float bodyRotationAmount() { return bodyRotationAmount; }
    public float fall() { return fall; }
}

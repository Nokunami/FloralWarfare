package nokunami.floral_warfare.api;

public interface IHopNavigation {

    float getJumpCompletion(float partialTicks);

    void setSpeedModifier(double mod);

    void startJumping();

    void facePoint(double pX, double pZ);

    void enableJumpControl();

    void disableJumpControl();

    void setJumpControl(boolean state);

    void setLandingDelay();

    default void checkLandingDelay() {
        this.setLandingDelay();
        this.disableJumpControl();
    }
}

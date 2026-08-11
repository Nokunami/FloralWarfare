package nokunami.floral_warfare.common.entity.zombies.entity;

public enum MoveSpeed {
//    CREEPER(0.25), STIFF(0.3), BASIC(0.5), HUNGRY(0.75), SPEEDY(1), FLIGHTY(1.25);
    CREEPER(0.25), STIFF(0.3), BASIC(0.5), HUNGRY(0.75), SPEEDY(1), FLIGHTY(1.25);

    private final double speed;

    MoveSpeed(double speed) {
        this.speed = speed;
    }

    public double getSpeed() {
        return speed;
    }
}

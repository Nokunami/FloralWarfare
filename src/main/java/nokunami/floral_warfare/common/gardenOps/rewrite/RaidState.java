package nokunami.floral_warfare.common.gardenOps.rewrite;

public enum RaidState {
    IDLE, STARTING, ONGOING, STOPPING, VICTORY, LOSS, RESUMING; // resuming is used for during world start up

    public boolean isOnGoing() { return is(ONGOING) || is(STARTING) || isResuming(); }

    public boolean started() { return !is(IDLE); }

    public boolean stopped() { return is(STOPPING); }

    public boolean isOver() { return is(VICTORY) || is(LOSS); }

    public boolean isResuming() { return is(RESUMING); }

    public boolean is(RaidState state) { return this == state; }
}

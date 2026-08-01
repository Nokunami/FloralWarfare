package nokunami.floral_warfare.api;

public enum ActionState {
    NONE, START, PRE_ACTION, PERFORM_ACTION, POST_ACTION, RESETTING, STOP;

    public boolean is(ActionState state) { return this == state; }
}

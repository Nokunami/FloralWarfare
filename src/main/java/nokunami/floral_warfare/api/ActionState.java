package nokunami.floral_warfare.api;

public enum ActionState {
    NONE, STARTING, INTERVAL, PRE_ACTION, PERFORM_ACTION, POST_ACTION, RESETTING;

    public boolean pre() { return this == PRE_ACTION; }
    public boolean perform() { return this == PERFORM_ACTION; }
    public boolean post() { return this == POST_ACTION; }

    public boolean isPerforming() { return pre() || perform() || post(); }

    public boolean is(ActionState state) { return this == state; }
}

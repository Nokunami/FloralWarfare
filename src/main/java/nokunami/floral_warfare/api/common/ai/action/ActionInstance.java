package nokunami.floral_warfare.api.common.ai.action;

import net.minecraft.nbt.CompoundTag;

public class ActionInstance {
    int tick;
    int postTick;
    int totalTick;
    int repeat;
    int state;
    boolean shouldTick;

    public ActionInstance(ActionProperties properties) { this(0, properties.getActionDuration(), 0, 0, properties.getRepeats(), properties.alwaysTick()); }

    public ActionInstance(int ticks, int totalTicks, int postTicks, int states, int repeats, boolean ticking) {
        tick = ticks;
        totalTick = totalTicks;
        postTick = postTicks;
        state = states;
        repeat = repeats;
        shouldTick = ticking;
    }
    public ActionInstance(int ticks, int totalTicks, int postTicks, int states) {
        tick = ticks;
        totalTick = totalTicks;
        postTick = postTicks;
        state = states;
    }
    public ActionInstance(int ticks, int totalTicks, int states) {
        tick = ticks;
        totalTick = totalTicks;
        state = states;
    }
    public ActionInstance(int ticks, int totalTicks) {
        tick = ticks;
        totalTick = totalTicks;
    }

    public ActionInstance incrementTick(int i) { tick += i; return this; }
    public ActionInstance setTick(int i) { tick = i; return this; }
    public int getTick() { return tick; }

    public ActionInstance incrementPostTick(int i) { postTick += i; return this; }
    public ActionInstance setPostTick(int i) { postTick = i; return this; }
    public int getPostTick() { return postTick; }

    public int getTotalTick() { return totalTick; }

//    public void setState(int i) { state = i; }
    public ActionInstance setState(int i) { state = i; return this; }
    public int getState() { return state; }

    public ActionInstance setTicking(boolean tick) { shouldTick = tick; return this; }
    public boolean shouldTick() { return shouldTick; }

    public ActionInstance decrementRepeat(int i) {
        if (repeat > 0) {
            repeat -= i;
            tick = 0;
            state = 0;
        }
        return this; }
    public ActionInstance setRepeat(int i) { repeat = i; return this; }
    public int getRepeat() { return repeat; }

    public boolean isTicking(int i) {
        if (shouldTick()) {
            incrementTick(i);
            if (getPostTick() > 0) incrementPostTick(-1);
            else if (getPostTick() <= 0 && getState() == 2) setState(3);
        }
        return tick >= totalTick;
    }

    public void save(CompoundTag tag) {
        tag.putInt("tick", getTick());
        tag.putInt("postTick", getPostTick());
        tag.putInt("totalTick", getTotalTick());
        tag.putInt("repeat", getRepeat());
        tag.putInt("state", getState());
        tag.putBoolean("shouldTick", shouldTick());
    }

    public static ActionInstance load(CompoundTag tag) {
        var tick = 0;
        var postTick = 0;
        var totalTick = 0;
        var repeat = 0;
        var state = 0;
        var shouldTick = true;
        if (tag.contains("tick")) tick = tag.getInt("tick");
        if (tag.contains("postTick")) postTick = tag.getInt("postTick");
        if (tag.contains("totalTick")) totalTick = tag.getInt("totalTick");
        if (tag.contains("repeat")) repeat = tag.getInt("repeat");
        if (tag.contains("state")) state = tag.getInt("state");
        if (tag.contains("shouldTick")) shouldTick = tag.getBoolean("shouldTick");
        return new ActionInstance(tick, totalTick, postTick, state, repeat, shouldTick);
    }
}

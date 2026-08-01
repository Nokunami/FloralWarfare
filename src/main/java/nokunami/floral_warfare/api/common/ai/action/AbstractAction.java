package nokunami.floral_warfare.api.common.ai.action;

import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.api.common.ai.IFWAction;
import nokunami.floral_warfare.api.util.SyncAction;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public abstract class AbstractAction<T extends Mob & IFWAction> {
    private final T mob;
    private ActionProperties properties = new ActionProperties(40, 10, 10);
    private final String actionId;
    private final List<String> actionIdList = new ArrayList<>();

    public AbstractAction(T actingMob, String actionId) {
        mob = actingMob;
        this.actionId = actionId;
    }

    public ActionProperties getProperties() { return properties; }
    public AbstractAction<T> setProperties(ActionProperties actionProperties) { properties = actionProperties; return this; }
    public AbstractAction<T> modifyProperties(SyncAction<ActionProperties> actionProperties) { actionProperties.tick(properties); return this; }

    public AbstractAction<T> add(String id) { actionIdList.add(id); return this; }

    public String getId() { return actionId; }
    public boolean matchId(String id) { return actionId.equals(id); }

    protected T mob() { return mob; }
    protected Level level() { return mob.level(); }
    protected RandomSource random() { return mob.getRandom(); }
    protected Vec3 pos() { return mob.position(); }
    protected Vec3 getEyePosition() { return mob.getEyePosition(); }

    public void tick(@Nullable ActionInstance instance) { }

    public abstract void onAnimationStart(ActionInstance instance);
    public ActionInstance onPerformAction(ActionInstance instance) {
        return instance
                .decrementRepeat(1)
                .setState(properties.shouldTickPost() ? 2 : 3)
                .setPostTick(properties.shouldTickPost() ? properties.getPostTick() : 0)
                ;
    }
    public void onPostAction() { }

    public boolean shouldTick(ActionInstanceManager cooldownManager, @Nullable ActionInstance instance) {
        return properties.testPredicate(mob);
    }
}
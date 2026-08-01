package nokunami.floral_warfare.api.common.ai.action;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;

import java.util.EnumSet;

public class LookAction {

    public static void lookAt(Entity entity, Entity target) { lookAt(entity, target, false); }
    public static void lookAt(Entity entity, Entity target, boolean aimAlt) {
        if (entity instanceof Mob mob && target != null) {
            setLookAtEntity(mob, target, aimAlt);
        }
    }

    public static void setLookAtEntity(Mob entity, Entity target, boolean aimAtLocInstead) {
        double y = aimAtLocInstead ? target.getY() : target.onGround() ? target.getEyeY() : (target.getBoundingBox().minY + target.getBoundingBox().maxY) / 2;
        var verticalOffset = 180;
        entity.getLookControl().setLookAt(target.getX(), y, target.getZ(), 180, (float) verticalOffset);
    }
}

package nokunami.floral_warfare.client.render.entity;

import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import nokunami.floral_warfare.common.entity.projectile.AbstractPlantProjectile;

public abstract class PlantProjectileRenderer<T extends AbstractPlantProjectile> extends EntityRenderer<T> {

    public PlantProjectileRenderer(EntityRendererProvider.Context context) { super(context); }

    public boolean renderProjectile(T entity) {
//        double dist = entity.getOwner().distanceTo(entity);
//        return (/*entity.tickCount >= 1 || */!(entity.getOwner() == null || dist < 0.5));

//        var owner = entity.getOwner();
//        return owner == null || owner.distanceTo(entity) > owner.getBbWidth();
        var owner = entity.getOwner();
        if (owner != null) {
            return owner.distanceTo(entity) > owner.getBbWidth();
        } else return true;
    }
}
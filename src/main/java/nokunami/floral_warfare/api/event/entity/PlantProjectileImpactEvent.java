package nokunami.floral_warfare.api.event.entity;

import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.phys.HitResult;
import net.minecraftforge.event.entity.EntityEvent;
import net.minecraftforge.event.entity.ProjectileImpactEvent;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public class PlantProjectileImpactEvent extends EntityEvent {
    private final HitResult ray;
    private final Projectile projectile;

    private ProjectileImpactEvent.ImpactResult result = ProjectileImpactEvent.ImpactResult.DEFAULT;

    public PlantProjectileImpactEvent(Projectile projectile, HitResult result) {
        super(projectile);
        this.ray = result;
        this.projectile = projectile;
    }

    public HitResult getRayTraceResult() { return ray; }

    public Projectile getProjectile() { return projectile; }

    public void setImpactResult(@NotNull ProjectileImpactEvent.ImpactResult newResult) {
        result = Objects.requireNonNull(newResult, "ImpactResult cannot be null");
    }

    public ProjectileImpactEvent.ImpactResult getImpactResult() { return result; }
}

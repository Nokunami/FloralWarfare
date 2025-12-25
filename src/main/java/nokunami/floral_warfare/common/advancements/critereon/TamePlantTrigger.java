package nokunami.floral_warfare.common.advancements.critereon;

import com.google.gson.JsonObject;
import net.minecraft.advancements.critereon.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.storage.loot.LootContext;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import org.jetbrains.annotations.NotNull;

public class TamePlantTrigger  extends SimpleCriterionTrigger<TamePlantTrigger.TriggerInstance> {
    static final ResourceLocation ID = new ResourceLocation("tame_plant");

    public @NotNull ResourceLocation getId() {
        return ID;
    }

    public TamePlantTrigger.@NotNull TriggerInstance createInstance(@NotNull JsonObject json, @NotNull ContextAwarePredicate predicate, @NotNull DeserializationContext context) {
        ContextAwarePredicate contextawarepredicate = EntityPredicate.fromJson(json, "entity", context);
        return new TamePlantTrigger.TriggerInstance(predicate, contextawarepredicate);
    }

    public void trigger(ServerPlayer player, AbstractPlant entity) {
        LootContext lootcontext = EntityPredicate.createContext(player, entity);
        this.trigger(player, (instance) -> instance.matches(lootcontext));
    }

    public static class TriggerInstance extends AbstractCriterionTriggerInstance {
        private final ContextAwarePredicate entity;

        public TriggerInstance(ContextAwarePredicate player, ContextAwarePredicate entity) {
            super(TamePlantTrigger.ID, player);
            this.entity = entity;
        }

        public static TamePlantTrigger.TriggerInstance tamedAnimal() {
            return new TamePlantTrigger.TriggerInstance(ContextAwarePredicate.ANY, ContextAwarePredicate.ANY);
        }

        public static TamePlantTrigger.TriggerInstance tamedAnimal(EntityPredicate predicate) {
            return new TamePlantTrigger.TriggerInstance(ContextAwarePredicate.ANY, EntityPredicate.wrap(predicate));
        }

        public boolean matches(LootContext context) {
            return this.entity.matches(context);
        }

        public @NotNull JsonObject serializeToJson(@NotNull SerializationContext context) {
            JsonObject jsonobject = super.serializeToJson(context);
            jsonobject.add("entity", this.entity.toJson(context));
            return jsonobject;
        }
    }
}
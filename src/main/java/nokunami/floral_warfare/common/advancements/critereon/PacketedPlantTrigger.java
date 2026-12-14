package nokunami.floral_warfare.common.advancements.critereon;

import com.google.gson.JsonObject;
import net.minecraft.advancements.critereon.ContextAwarePredicate;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.advancements.critereon.SimpleCriterionTrigger;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.FloralWarfare.fwId;

public class PacketedPlantTrigger extends SimpleCriterionTrigger<PacketedPlantTrigger.TriggerInstance> {
    static final ResourceLocation ID = fwId("packeted_plant");

    public @NotNull ResourceLocation getId() {
        return ID;
    }

    public PacketedPlantTrigger.@NotNull TriggerInstance createInstance(JsonObject json, @NotNull ContextAwarePredicate predicate, @NotNull DeserializationContext context) {
        ItemPredicate itemPredicate = ItemPredicate.fromJson(json.get("item"));
        return new PacketedPlantTrigger.TriggerInstance(predicate, itemPredicate);
    }

    public void trigger(ServerPlayer player, ItemStack stack) {
        this.trigger(player, (p_38777_) -> p_38777_.matches(stack));
    }

    public static class TriggerInstance extends AbstractCriterionTriggerInstance {
        private final ItemPredicate item;

        public TriggerInstance(ContextAwarePredicate player, ItemPredicate itemPredicate) {
            super(PacketedPlantTrigger.ID, player);
            this.item = itemPredicate;
        }

        public static PacketedPlantTrigger.TriggerInstance filledBucket(ItemPredicate itemPredicate) {
            return new PacketedPlantTrigger.TriggerInstance(ContextAwarePredicate.ANY, itemPredicate);
        }

        public boolean matches(ItemStack itemStack) {
            return this.item.matches(itemStack);
        }

        public @NotNull JsonObject serializeToJson(@NotNull SerializationContext context) {
            JsonObject jsonobject = super.serializeToJson(context);
            jsonobject.add("item", this.item.serializeToJson());
            return jsonobject;
        }
    }
}
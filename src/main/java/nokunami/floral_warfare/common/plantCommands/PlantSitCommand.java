package nokunami.floral_warfare.common.plantCommands;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;

import java.util.List;

import static nokunami.floral_warfare.api.util.MobUtil.levelPlaySound;

public class PlantSitCommand extends PlantCommand {
    private boolean sit;

    @Override
    public void onUse(Level level, Player player, InteractionHand hand, ItemStack stack) {
        List<AbstractPlant> list = level.getEntitiesOfClass(AbstractPlant.class, new AABB(player.blockPosition()).inflate(16));

        levelPlaySound(level, player.blockPosition(), SoundEvents.NOTE_BLOCK_BANJO, SoundSource.PLAYERS, 1, 1);
        for (AbstractPlant plant : list) {
            if (!plant.isPlantSleeping() && plant.isTamed() && plant.isOwnedBy(player)) {
                plant.sit(player, !sit, false);
                sit = !sit;
            }
        }
    }

    @Override
    public void save(CompoundTag tag) {
        super.save(tag);
        tag.putBoolean("Sit", sit);
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        sit = tag.getBoolean("Sit");
    }
}
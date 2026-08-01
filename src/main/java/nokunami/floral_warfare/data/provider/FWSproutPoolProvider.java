package nokunami.floral_warfare.data.provider;

import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.ExistingFileHelper;
import nokunami.floral_warfare.common.entity.plants.sprout.SproutPoolList;
import nokunami.floral_warfare.common.registries.FWEntityTypes.Plants;

public class FWSproutPoolProvider extends SproutPoolProvider {

    public FWSproutPoolProvider(PackOutput output, ExistingFileHelper helper) { super(output, helper); }

    @Override
    protected void addPools() {
        pool(SproutPoolList.NORMAL_SPROUT_POOL)
                .add(Plants.PEASHOOTER.get())
                .add(Plants.SUNFLOWER.get())
                .add(Plants.CHERRY_BOMB.get())
                .add(Plants.WALL_NUT.get())
                .add(Plants.POTATO_MINE.get())
                .add(Plants.SNOW_PEA.get())
                .add(Plants.CHOMPER.get())
                .add(Plants.REPEATER.get());

        pool(SproutPoolList.PEA_SPROUT_POOL)
                .add(Plants.PEASHOOTER.get())
                .add(Plants.SNOW_PEA.get())
                .add(Plants.REPEATER.get());

        pool(SproutPoolList.SHROOM_SPROUT_POOL)
                .add(Plants.PUFF_SHROOM.get())
                .add(Plants.SUN_SHROOM.get())
                .add(Plants.FUME_SHROOM.get())
                .add(Plants.SCAREDY_SHROOM.get())
                .add(Plants.ICE_SHROOM.get())
                .add(Plants.DOOM_SHROOM.get());
    }
}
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
                .add(Plants.PEASHOOTER)
                .add(Plants.SUNFLOWER)
                .add(Plants.CHERRY_BOMB)
                .add(Plants.WALL_NUT)
                .add(Plants.POTATO_MINE)
                .add(Plants.SNOW_PEA)
                .add(Plants.CHOMPER)
                .add(Plants.REPEATER)
        ;

        pool(SproutPoolList.PEA_SPROUT_POOL)
                .add(Plants.PEASHOOTER)
                .add(Plants.SNOW_PEA)
                .add(Plants.REPEATER)
                .add(Plants.THREEPEATER)
                .add(Plants.SPLIT_PEA)
        ;

        pool(SproutPoolList.SHROOM_SPROUT_POOL)
                .add(Plants.PUFF_SHROOM)
                .add(Plants.SUN_SHROOM)
                .add(Plants.FUME_SHROOM)
                .add(Plants.SCAREDY_SHROOM)
                .add(Plants.ICE_SHROOM)
                .add(Plants.DOOM_SHROOM);
    }
}
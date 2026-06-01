package nokunami.floral_warfare.data;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import nokunami.floral_warfare.data.loot.FWGlobalLootModifier;
import nokunami.floral_warfare.data.provider.*;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

import static nokunami.floral_warfare.FloralWarfare.FWID;

@Mod.EventBusSubscriber(modid = FWID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class FWDataGen {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator gen = event.getGenerator();
        PackOutput packOutput = gen.getPackOutput();
        ExistingFileHelper helper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();
        String modId = FWID;

        gen.addProvider(event.includeClient(), new FWItemModelGen(packOutput, modId, helper));
        gen.addProvider(event.includeClient(), new FWBlockstateGen(packOutput, modId, helper));
        gen.addProvider(event.includeClient(), new FWLangGen(packOutput, modId, "en_us"));
        gen.addProvider(event.includeClient(), new FWSoundsGen(packOutput, modId, helper));

        gen.addProvider(event.includeServer(), new FWGlobalLootModifier(packOutput, modId));
        gen.addProvider(event.includeServer(), new FWRecipeGen(packOutput));
        FWBlockTagsGen blockTagGenerator = gen.addProvider(event.includeServer(), new FWBlockTagsGen(packOutput, lookupProvider, modId, helper));
        gen.addProvider(event.includeServer(), new FWItemTagsGen(packOutput, lookupProvider, blockTagGenerator.contentsGetter(), modId, helper));
        gen.addProvider(event.includeServer(), new FWFluidTagsGen(packOutput, lookupProvider, FWID, helper));
        gen.addProvider(event.includeServer(), new FWEntityTypeTagsGen(packOutput, lookupProvider, modId, helper));
        gen.addProvider(event.includeServer(), new FWDamageTypesTagGen(packOutput, lookupProvider, modId, helper));
        gen.addProvider(event.includeServer(), new FWPoiTypeTagsGen(packOutput, lookupProvider, modId, helper));
        gen.addProvider(event.includeServer(), new FWBiomeTagsGen(packOutput, lookupProvider, modId, helper));


        gen.addProvider(event.includeServer(), new DatapackEntriesBuilder(packOutput, lookupProvider, Set.of(modId)));
    }
}

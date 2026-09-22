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
        PackOutput output = gen.getPackOutput();
        ExistingFileHelper helper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();
        String modId = FWID;

        gen.addProvider(event.includeClient(), new FWBlockstateGen(output, modId, helper));
        gen.addProvider(event.includeClient(), new FWItemModelGen(output, modId, helper));
        gen.addProvider(event.includeClient(), new FWLangGen(output, modId, "en_us"));
        gen.addProvider(event.includeClient(), new FWSoundsGen(output, modId, helper));

        gen.addProvider(event.includeServer(), new FWSproutPoolProvider(output, helper));

        gen.addProvider(event.includeServer(), new FWGlobalLootModifier(output, modId));
        gen.addProvider(event.includeServer(), new FWRecipeGen(output));
        gen.addProvider(event.includeServer(), FWLootTableProviders.create(output));
        FWBlockTagsGen blockTagGenerator = gen.addProvider(event.includeServer(), new FWBlockTagsGen(output, lookupProvider, modId, helper));
        gen.addProvider(event.includeServer(), new FWItemTagsGen(output, lookupProvider, blockTagGenerator.contentsGetter(), modId, helper));
        gen.addProvider(event.includeServer(), new FWFluidTagsGen(output, lookupProvider, modId, helper));
        gen.addProvider(event.includeServer(), new FWEntityTypeTagsGen(output, lookupProvider, modId, helper));
        gen.addProvider(event.includeServer(), new FWDamageTypesTagGen(output, lookupProvider, modId, helper));
        gen.addProvider(event.includeServer(), new FWPoiTypeTagsGen(output, lookupProvider, modId, helper));
        gen.addProvider(event.includeServer(), new FWBiomeTagsGen(output, lookupProvider, modId, helper));
        gen.addProvider(event.includeServer(), new FWEffectTagsProvider(output, lookupProvider, modId, helper));


        gen.addProvider(event.includeServer(), new DatapackEntriesBuilder(output, lookupProvider, Set.of(modId)));
    }
}

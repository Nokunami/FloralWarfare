package nokunami.floral_warfare.config;

import me.fzzyhmstrs.fzzy_config.api.ConfigApiJava;
import me.fzzyhmstrs.fzzy_config.api.RegisterType;
import nokunami.floral_warfare.config.client.FWClientConfig;
import nokunami.floral_warfare.config.common.PlantInfoConfig;

public class FWConfig {

    public static void init() { }

    public static final FWClientConfig client = ConfigApiJava.registerAndLoadConfig(FWClientConfig::new, RegisterType.CLIENT);
    public static FWClientConfig client() { return client; }

    public static final PlantInfoConfig plantProperties = ConfigApiJava.registerAndLoadConfig(PlantInfoConfig::new);

    public static PlantInfoConfig plantInfoConfig() { return plantProperties; }
}
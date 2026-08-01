package nokunami.floral_warfare;

import me.fzzyhmstrs.fzzy_config.api.ConfigApiJava;
import me.fzzyhmstrs.fzzy_config.api.RegisterType;
import nokunami.floral_warfare.client.FWClientConfig;
import nokunami.floral_warfare.common.config.FWCommonConfig;
import nokunami.floral_warfare.common.config.FWPlantProperties;

public class FWConfig {

    public static void init() { }

    public static final FWClientConfig client = ConfigApiJava.registerAndLoadConfig(FWClientConfig::new, RegisterType.CLIENT);
    public static FWClientConfig client() { return client; }

    public static final FWPlantProperties plantProperties = ConfigApiJava.registerAndLoadConfig(FWPlantProperties::new);

    public static FWPlantProperties plantPropertiesConfig() { return plantProperties; }
}
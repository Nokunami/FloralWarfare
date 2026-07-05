package nokunami.floral_warfare;

import me.fzzyhmstrs.fzzy_config.api.ConfigApiJava;
import me.fzzyhmstrs.fzzy_config.api.RegisterType;
import nokunami.floral_warfare.client.FWClientConfig;

public class FWConfig {

    public static void init() { }

    public static final FWClientConfig client = ConfigApiJava.registerAndLoadConfig(FWClientConfig::new, RegisterType.CLIENT);
}
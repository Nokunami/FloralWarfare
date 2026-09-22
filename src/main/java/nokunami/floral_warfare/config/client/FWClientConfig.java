package nokunami.floral_warfare.config.client;

import me.fzzyhmstrs.fzzy_config.annotations.Translation;
import me.fzzyhmstrs.fzzy_config.config.Config;
import me.fzzyhmstrs.fzzy_config.config.ConfigSection;
import me.fzzyhmstrs.fzzy_config.validation.number.ValidatedInt;
import nokunami.floral_warfare.FloralWarfare;
import nokunami.floral_warfare.compat.ryoamicLights.SunLightQuality;

import static nokunami.floral_warfare.FloralWarfare.FWID;

@Translation(prefix = "config." + FWID)
public class FWClientConfig extends Config {

    public FWClientConfig() { super(FloralWarfare.fwId("client")); }

    public dynamicLightsConfig dynamicLightsConfig = new dynamicLightsConfig();
    public debugRenderers debugRenderers = new debugRenderers();

    public static class dynamicLightsConfig extends ConfigSection {
        public SunLightQuality sunLightQuality = SunLightQuality.FANCY;
        public ValidatedInt sunProducingBrightness = new ValidatedInt(15, 15, 0);
    }

    public static class debugRenderers extends ConfigSection {
        public boolean goalSelectorRenderer = false;
    }
}
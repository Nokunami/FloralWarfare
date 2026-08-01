package nokunami.floral_warfare.common.tag;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffect;

import static nokunami.floral_warfare.FloralWarfare.FWID;
import static nokunami.floral_warfare.FloralWarfare.fwId;

public class FWEffectTags {

    public static final TagKey<MobEffect> CURENDULA_ALWAYS_CURE = FWEffect("curendula_always_cure");

    public static TagKey<MobEffect> FWEffect(String path) { return baseEffectTag(FWID, path); }

    public static TagKey<MobEffect> baseEffectTag(String id, String path) {
        return TagKey.create(Registries.MOB_EFFECT, fwId(id, path));
    }
}

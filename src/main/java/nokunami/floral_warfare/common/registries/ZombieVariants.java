package nokunami.floral_warfare.common.registries;

import com.mojang.datafixers.util.Pair;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Items;
import nokunami.floral_warfare.common.entity.zombies.IZombieSpawner;
import nokunami.floral_warfare.common.entity.zombies.VariantHolder;
import nokunami.floral_warfare.common.entity.zombies.ZombieHolder;

import java.util.List;

public class ZombieVariants {
//    public static final ZombieHolder browncoat = new ZombieHolder(FWEntityTypes.Zombies.BROWN_COAT);
//    public static final ZombieHolder coneHead = new ZombieHolder(FWEntityTypes.Zombies.BROWN_COAT, List.of(Pair.of(EquipmentSlot.HEAD, FWItems.ZombieItems.SAFETY_CONE)));
//    public static final ZombieHolder bucketHead = new ZombieHolder(FWEntityTypes.Zombies.BROWN_COAT, List.of(Pair.of(EquipmentSlot.HEAD, FWItems.ZombieItems.STAINED_BUCKET)));
//    public static final ZombieHolder testShield = new ZombieHolder(FWEntityTypes.Zombies.BROWN_COAT, List.of(Pair.of(EquipmentSlot.OFFHAND, () -> Items.SHIELD)));
    public static final IZombieSpawner browncoat = new ZombieHolder(FWEntityTypes.Zombies.BROWN_COAT);
    public static final IZombieSpawner coneHead = new VariantHolder(browncoat, List.of(Pair.of(EquipmentSlot.HEAD, FWItems.ZombieItems.SAFETY_CONE)));
    public static final IZombieSpawner bucketHead = new VariantHolder(browncoat, List.of(Pair.of(EquipmentSlot.HEAD, FWItems.ZombieItems.STAINED_BUCKET)));
    public static final IZombieSpawner testShield = new VariantHolder(browncoat, List.of(Pair.of(EquipmentSlot.OFFHAND, () -> Items.SHIELD)));

    public static final IZombieSpawner imp = new ZombieHolder(FWEntityTypes.Zombies.IMP);

    public static final IZombieSpawner browncoatPeashooter = new ZombieHolder(FWEntityTypes.Zombies.BROWN_COAT_PEASHOOTER);
}

package nokunami.floral_warfare.common.item;

//public class VariantGravePacketItem extends LegacyGravePacketItem {
//    private final List<VariantHolder> variants;
//
//    public VariantGravePacketItem(Supplier<? extends EntityType<? extends AbstractBrainMuncher>> zombie, Properties properties, VariantHolder... supplier) {
//        super(zombie, properties);
//        variants = new ArrayList<>();
//        variants.addAll(Arrays.asList(supplier));
//    }
//
//    @Override
//    public @NotNull InteractionResultHolder<ItemStack> use(@NotNull Level level, Player player, @NotNull InteractionHand hand) {
//        var itemStack = player.getItemInHand(hand);
//        if (player.isSecondaryUseActive()) {
//
//            return InteractionResultHolder.success(itemStack);
//        }
//        return super.use(level, player, hand);
//    }
//
//    public static void setVariant(ItemStack stack) {
//    }
//    public static String getVariant(ItemStack stack) {
//    }
//
//    public static class VariantHolder {
//        Supplier<? extends Item> itemSup;
//        String name;
//
//        public VariantHolder(Supplier<? extends Item> supplier, String id) {
//            itemSup = supplier;
//            name = id;
//        }
//    }
//}
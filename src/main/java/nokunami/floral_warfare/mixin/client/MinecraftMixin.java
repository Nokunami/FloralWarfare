package nokunami.floral_warfare.mixin.client;

//@Mixin(Minecraft.class)
//public class MinecraftMixin {
//
//    @Shadow
//    @Nullable
//    public LocalPlayer player;
//
//    @Inject(method = "shouldEntityAppearGlowing", at = @At("HEAD"), cancellable = true)
//    public void FW$shouldEntityAppearGlowing(EntityInteractIds entity, CallbackInfoReturnable<Boolean> cir) {
//        if (player != null && entity instanceof AbstractPlant plant && FW$shouldPlantGlow(plant, player)) {
//            cir.setReturnValue(true);
//        }
//    }
//
//    @Unique
//    private boolean FW$shouldPlantGlow(AbstractPlant plant, Player player) {
//        return plant.isTame() && !plant.isPlantAlive() && plant.getOwner() == player;
//    }
//}
package nokunami.floral_warfare.mixin;

//@SuppressWarnings("ConstantConditions")
//@Mixin(LivingEntity.class)
//public abstract class LivingEntityMixin extends EntityInteractIds {
//
//    public LivingEntityMixin(EntityType<?> pEntityType, Level pLevel) {
//        super(pEntityType, pLevel);
//    }
//
//    @Shadow public abstract boolean hasEffect(MobEffect pEffect);
//
//    @Inject(method = "getJumpBoostPower", at = @At("RETURN"), cancellable = true)
//    private void Elementus$getJumpBoostPower(CallbackInfoReturnable<Float> cir) {
//        if (this.hasEffect(FWEffects.FREEZE_EFFECT.get()))
//            cir.setReturnValue(-1F);
//    }
//}
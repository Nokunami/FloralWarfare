package nokunami.floral_warfare.common.entity.actions.attack;

//public class FireBreathAction<T extends AbstractPlant> extends AbstractAction<T> {
//
//    public FireBreathAction(T actingMob, String actionId) {
//        super(actingMob, actionId);
//        setProperties(actionProperties(45, 15, 25)
//                .setGoalPredicate(DefaultActionPredicates.attackingPlant)
//                .postAction(20)
//        );
//    }
//
//    @Override
//    public void onAnimationStart(ActionInstance instance) {
//        mob().broadcastAnimEvent(1, false);
//    }
//
//    @Override
//    public ActionInstance onPerformAction(ActionInstance instance) {
//        Vec3 target = getEyePosition().add(Vec3.directionFromRotation(mob().getXRot(), mob().yHeadRot).scale(4));
//        Vec3 source = getEyePosition();
//        Vec3 offsetToTarget = target.subtract(source);
//        Vec3 normalized = offsetToTarget.normalize();
//        Set<EntityInteractIds> hitSet = new HashSet<>();
//
//        for(int particleIndex = 0; particleIndex < Mth.floor(offsetToTarget.length()) + 2; ++particleIndex) {
//            Vec3 particle = source.add(normalized.scale(particleIndex));
//            hitSet.addAll(level().getEntitiesOfClass(LivingEntity.class, (new AABB(new BlockPos((int) particle.x(), (int) particle.y(), (int) particle.z()))).inflate(2.5),
//                    e -> MobUtil.canHitTarget(mob(), e)
//            ));
//        }
//        hitSet.remove(mob());
//
//        for(EntityInteractIds hitTarget : hitSet) if (hitTarget instanceof LivingEntity living) MobUtil.customHurt(living, FWDamageTypes.PEPPER, mob(), (float) mob().getAttackDamage());
//        mob().playAttackSound();
//        return super.onPerformAction(instance);
//    }
//
//    @Override
//    public void onPostAction() {
//        mob().broadcastSyncedAction(plant -> particles());
//    }
//
//    public void particles() {
//        Vec3 eyePosition = getEyePosition().add(Vec3.directionFromRotation(mob().getViewXRot(1), mob().getViewYRot(1)).scale(0.55)).add(0, -0.4, 0);
//        Vec3 viewVector = mob().getViewVector(1);
//        Vec3 targetPosition = eyePosition.add(viewVector);
//        Vec3 correctedDirection = targetPosition.subtract(eyePosition).normalize();
//
//        // Apply random spreadHeight
//        double spreadHeight = 0.25; // Adjust spreadHeight intensity
//        double spreadWidth = 2;
//        RandomSource random = random();
//        double spreadX = (random.nextDouble() - 0.5) * spreadWidth;
//        double spreadY = (random.nextDouble() - 0.5) * spreadHeight;
//        double spreadZ = (random.nextDouble() - 0.5) * spreadWidth;
//
//        Vec3 spreadVector = new Vec3(spreadX, spreadY, spreadZ);
//        var randomStartPos = eyePosition.add(spreadVector.scale(0.25));
//        correctedDirection = correctedDirection.add(spreadVector).normalize();
//
//        particleUtil(level(), FWParticles.FLAME.get(), randomStartPos).addParticle(correctedDirection);
//    }
//
//    @Override
//    public boolean shouldTick(ActionInstanceManager cooldownManager, @Nullable ActionInstance instance) {
//        return super.shouldTick(cooldownManager, instance) || instance != null;
//    }
//}
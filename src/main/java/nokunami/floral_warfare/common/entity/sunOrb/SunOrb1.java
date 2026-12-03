package nokunami.floral_warfare.common.entity.sunOrb;

//public class SunOrb1 extends EntityInteractIds {
//    private static final int LIFETIME = 200;
//    private static final int ENTITY_SCAN_PERIOD = 20;
//    private static final int MAX_FOLLOW_DIST = 16;
//    private int age;
//    private int health = 5;
//    private int count = 1;
//    private boolean healingSun = false;
//    private LivingEntity followingEntity;
//
//    public SunOrb1(EntityType<? extends SunOrb1> type, Level level) {
//        super(type, level);
//    }
//
//    public SunOrb1(Level level, double x, double y, double z, boolean healingSun) {
//        this(FWEntityTypes.SUN.get(), level);
//        setPos(x, y, z);
//        setYRot((float)(random.nextDouble() * 360.0D));
//        setDeltaMovement((random.nextDouble() * (double)0.2F - (double)0.1F) * 2.0D, random.nextDouble() * 0.2D * 2.0D, (random.nextDouble() * (double)0.2F - (double)0.1F) * 2.0D);
//        this.healingSun = healingSun;
//    }
//
//    @Override
//    protected @NotNull MovementEmission getMovementEmission() {
//        return MovementEmission.NONE;
//    }
//
//    @Override
//    protected void defineSynchedData() {
//    }
//
//    @Override
//    public void tick() {
//        super.tick();
//        xo = getX();
//        yo = getY();
//        zo = getZ();
//        setDeltaMovement(getDeltaMovement().add(0.0D, -0.03D, 0.0D));
//
//        if (!level().noCollision(getBoundingBox())) {
//            moveTowardsClosestSpace(getX(), (getBoundingBox().minY + getBoundingBox().maxY) / 2.0D, getZ());
//        }
//
//        if (tickCount % ENTITY_SCAN_PERIOD == 1) scanForEntities();
//        if (followingEntity != null && (followingEntity.isSpectator() || followingEntity.isDeadOrDying())) followingEntity = null;
//
//        if (followingEntity != null) {
//            Vec3 vec3 = new Vec3(followingEntity.getX() - getX(), followingEntity.getY() + (double)followingEntity.getEyeHeight() / 2.0D - getY(), followingEntity.getZ() - getZ());
//            double d0 = vec3.lengthSqr();
//            if (d0 < 64.0D) {
//                double d1 = 1.0D - Math.sqrt(d0) / MAX_FOLLOW_DIST;
//                setDeltaMovement(getDeltaMovement().add(vec3.normalize().scale(d1 * d1 * 0.1D)));
//            }
//        }
//
//        move(MoverType.SELF, getDeltaMovement());
//        float f = 0.98F;
//        if (onGround()) {
//            BlockPos pos = getBlockPosBelowThatAffectsMyMovement();
//            f = level().getBlockState(pos).getFriction(level(), pos, this) * /*0.98F*/ 0.25F;
//        }
//
//        setDeltaMovement(getDeltaMovement().multiply(f, 0.98D, f));
//        if (onGround()) setDeltaMovement(getDeltaMovement().multiply(1.0D, -0.95D, 1.0D));
//
//        ++age;
//        if (age >= LIFETIME) discard();
//    }
//
//    protected @NotNull BlockPos getBlockPosBelowThatAffectsMyMovement() {
//        return getOnPos(/*0.999999F*/ 0.5F);
//    }
//
//    private void scanForEntities() {
//        if (followingEntity == null || followingEntity.distanceToSqr(this) > 64.0D) {
//            if (isHealingSun()) followingEntity = getNearestInjuredPlant(this, MAX_FOLLOW_DIST);
//            else followingEntity = level().getNearestPlayer(this, MAX_FOLLOW_DIST);
//        }
//    }
//
//    public AbstractPlant getNearestInjuredPlant(EntityInteractIds entity, double dist) {
//        Predicate<LivingEntity> predicate = p -> p.getHealth() < p.getMaxHealth();
//        List<AbstractPlant> plantList = level().getEntitiesOfClass(AbstractPlant.class, new AABB(blockPosition()).inflate(MAX_FOLLOW_DIST), predicate);
//        AbstractPlant plant = null;
//        double d0 = -1.0D;
//        for(AbstractPlant abstractPlant : plantList) {
//            double d1 = abstractPlant.distanceToSqr(entity.getX(), entity.getY(), entity.getZ());
//            if ((dist < 0.0D || d1 < dist * dist) && (d0 == -1.0D || d1 < d0)) {
//                d0 = d1;
//                plant = abstractPlant;
//            }
//        }
//        return plant;
//    }
//
//    public boolean isHealingSun() { return healingSun; }
//
//    public static void spawnSun(ServerLevel level, Vec3 pos, boolean healingSun) {
//        level.addFreshEntity(new SunOrb1(level, pos.x(), pos.y(), pos.z(), healingSun));
//    }
//
//    @Override
//    protected void doWaterSplashEffect() {
//    }
//
//    @Override
//    public boolean hurt(@NotNull DamageSource source, float pAmount) { return false; }
//
//    @Override
//    protected void readAdditionalSaveData(CompoundTag tag) {
//        tag.putShort("Health", (short) health);
//        tag.putShort("Age", (short) age);
//        tag.putInt("Count", count);
//        tag.putBoolean("HealingSun", healingSun);
//    }
//
//    @Override
//    protected void addAdditionalSaveData(CompoundTag tag) {
//        health = tag.getShort("Health");
//        age = tag.getShort("Age");
//        count = Math.max(tag.getInt("Count"), 1);
//        healingSun = tag.getBoolean("HealingSun");
//    }
//
//    @Override
//    public void playerTouch(@NotNull Player player) {
//        if (!level().isClientSide) {
//            if (!isHealingSun()) {
//                if (player.takeXpDelay == 0 && player.getInventory().add(new ItemStack(FWItems.SUN.get()))) {
//                    player.takeXpDelay = 2;
//                    player.take(this, count);
//                    --count;
//                    if (count == 0) discard();
//                    playSound(FWSounds.COLLECT_SUN.get(), 1, 1 + random.nextFloat() * 0.2F);
//                }
//            }
//        }
//    }
//
//    public void plantTouch(@NotNull AbstractPlant plant) {
//        if (!level().isClientSide) {
//            if (plant.takeSunDelay == 0 && isHealingSun() && plant.getHealth() < plant.getMaxHealth()) {
//                plant.heal(plant.getMaxHealth() / Math.max(plant.getSunCost(), 1));
//                plant.takeSunDelay = 2;
//                plant.take(this, count);
//                --count;
//                if (count == 0) discard();
//                playSound(FWSounds.COLLECT_SUN.get(), 1, 1 + random.nextFloat() * 0.2F);
//            }
//        }
//    }
//
//    @Override
//    public boolean isAttackable() {
//        return false;
//    }
//
//    @Override
//    public @NotNull SoundSource getSoundSource() {
//        return SoundSource.AMBIENT;
//    }
//}

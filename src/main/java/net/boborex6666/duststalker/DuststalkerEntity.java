package net.boborex6666.duststalker;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

public final class DuststalkerEntity extends Monster {
    private static final EntityDataAccessor<Integer> REVEAL_TICKS = SynchedEntityData.defineId(DuststalkerEntity.class, EntityDataSerializers.INT);
    private int leapCooldown;

    public DuststalkerEntity(EntityType<? extends DuststalkerEntity> type, Level level) {
        super(type, level);
        this.xpReward = 12;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 60.0)
                .add(Attributes.ATTACK_DAMAGE, 10.0)
                .add(Attributes.ARMOR, 6.0)
                .add(Attributes.MOVEMENT_SPEED, 0.31)
                .add(Attributes.FOLLOW_RANGE, 32.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.35);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(REVEAL_TICKS, 0);
    }

    public boolean isRevealed() {
        return this.entityData.get(REVEAL_TICKS) > 0;
    }

    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
        boolean hurt = super.hurtServer(level, source, amount);
        if (hurt) this.entityData.set(REVEAL_TICKS, 200);
        return hurt;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.25, false));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.9));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 12.0F));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    protected void dropCustomDeathLoot(ServerLevel level, DamageSource source, boolean recentlyHit) {
        super.dropCustomDeathLoot(level, source, recentlyHit);
        var candidates = BuiltInRegistries.ITEM.stream()
                .filter(item -> item != Items.COMMAND_BLOCK && item != Items.AIR)
                .toList();
        if (!candidates.isEmpty()) {
            Item chosen = candidates.get(this.random.nextInt(candidates.size()));
            this.spawnAtLocation(level, new ItemStack(chosen));
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide() && this.entityData.get(REVEAL_TICKS) > 0) {
            this.entityData.set(REVEAL_TICKS, this.entityData.get(REVEAL_TICKS) - 1);
        }
        if (this.leapCooldown > 0) this.leapCooldown--;

        if (!this.level().isClientSide() && this.getTarget() != null
                && this.onGround() && this.leapCooldown <= 0
                && this.distanceToSqr(this.getTarget()) > 9.0
                && this.distanceToSqr(this.getTarget()) < 100.0) {
            double dx = this.getTarget().getX() - this.getX();
            double dz = this.getTarget().getZ() - this.getZ();
            double length = Math.sqrt(dx * dx + dz * dz);
            if (length > 0.001) {
                this.setDeltaMovement(dx / length * 0.85, 0.62, dz / length * 0.85);
                this.hasImpulse = true;
                this.leapCooldown = 60;
            }
        }
    }
}

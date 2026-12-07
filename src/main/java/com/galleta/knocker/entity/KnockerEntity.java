package com.galleta.knocker.entity;

import com.galleta.knocker.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.item.Items;

import java.util.EnumSet;
import java.util.UUID;

public class KnockerEntity extends PathfinderMob {
    private UUID companionOwner;
    private int affection = 0;
    private int giftCooldown = 0;

    public KnockerEntity(EntityType<? extends PathfinderMob> type, Level level) { super(type, level); }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 32.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.29D).add(Attributes.ATTACK_DAMAGE, 5.0D)
                .add(Attributes.FOLLOW_RANGE, 24.0D).add(Attributes.ARMOR, 4.0D);
    }

    @Override protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.15D, true));
        goalSelector.addGoal(2, new FollowCompanionGoal(this, 1.12D, 8.0F, 2.0F));
        goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.8D));
        goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 12.0F));
        goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Monster.class, 10, true, false,
                monster -> { Player owner = companionOwner == null ? null : level().getPlayerByUUID(companionOwner); return owner != null && owner.distanceToSqr(monster) < 256.0D; }));
    }

    @Override public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack held = player.getItemInHand(hand);
        if (held.is(ModItems.WHISPER.get())) {
            if (!level().isClientSide) {
                if (companionOwner == null) {
                    companionOwner = player.getUUID();
                    affection = 10;
                    player.displayClientMessage(Component.literal("Knocker: «¿Me llamaste...? Supongo que puedo quedarme.»"), false);
                    playSound(SoundEvents.AMETHYST_BLOCK_CHIME, 0.8F, 0.8F);
                } else if (companionOwner.equals(player.getUUID())) {
                    affection = Math.min(100, affection + 10);
                    String line = affection >= 80 ? "«Siempre vuelvo a ti.» ♡" : affection >= 40 ? "«Me gusta cuando me buscas.»" : "«¿Me extrañaste?»";
                    player.displayClientMessage(Component.literal("Knocker: " + line + "  [Afecto: " + affection + "/100]"), false);
                    playSound(SoundEvents.AMETHYST_BLOCK_CHIME, 0.8F, 1.0F);
                    if (affection >= 30 && giftCooldown <= 0 && random.nextFloat() < 0.30F) {
                        spawnAtLocation(new ItemStack(random.nextBoolean() ? Items.AMETHYST_SHARD : Items.POPPY, 1));
                        player.displayClientMessage(Component.literal("Knocker te dejó un regalo."), false);
                        giftCooldown = 2400;
                    }
                } else {
                    player.displayClientMessage(Component.literal("Knocker te observa en silencio..."), false);
                }
            }
            return InteractionResult.sidedSuccess(level().isClientSide);
        }
        return super.mobInteract(player, hand);
    }

    @Override public void tick() {
        super.tick();
        if (giftCooldown > 0) giftCooldown--;
    }

    @Override public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("Affection", affection);
        tag.putInt("GiftCooldown", giftCooldown);
        if (companionOwner != null) tag.putUUID("CompanionOwner", companionOwner);
    }

    @Override public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        affection = tag.getInt("Affection");
        giftCooldown = tag.getInt("GiftCooldown");
        if (tag.hasUUID("CompanionOwner")) companionOwner = tag.getUUID("CompanionOwner");
    }

    public void bindOwner(Player player) { this.companionOwner = player.getUUID(); this.affection = Math.max(this.affection, 10); }
    public UUID getCompanionOwner() { return companionOwner; }
    public int getAffection() { return affection; }

    private static class FollowCompanionGoal extends Goal {
        private final KnockerEntity knocker;
        private final double speed;
        private final float startDistance;
        private final float stopDistance;
        private Player owner;
        private int recalc;
        FollowCompanionGoal(KnockerEntity knocker, double speed, float startDistance, float stopDistance) {
            this.knocker = knocker; this.speed = speed; this.startDistance = startDistance; this.stopDistance = stopDistance;
            setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }
        @Override public boolean canUse() {
            if (knocker.companionOwner == null || knocker.level().isClientSide) return false;
            owner = knocker.level().getPlayerByUUID(knocker.companionOwner);
            return owner != null && knocker.distanceToSqr(owner) > startDistance * startDistance;
        }
        @Override public boolean canContinueToUse() {
            return owner != null && owner.isAlive() && knocker.distanceToSqr(owner) > stopDistance * stopDistance;
        }
        @Override public void start() { recalc = 0; }
        @Override public void tick() {
            if (owner == null) return;
            knocker.getLookControl().setLookAt(owner, 10.0F, knocker.getMaxHeadXRot());
            if (--recalc <= 0) { recalc = 10; knocker.getNavigation().moveTo(owner, speed); }
        }
        @Override public void stop() { owner = null; knocker.getNavigation().stop(); }
    }
}

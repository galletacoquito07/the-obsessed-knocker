package com.galleta.knocker.item;

import com.galleta.knocker.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import com.galleta.knocker.entity.KnockerEntity;

public class WhisperItem extends Item {
    public WhisperItem(Properties properties) { super(properties); }

    @Override public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide) {
            Vec3 look = player.getLookAngle();
            Vec3 spawn = player.position().add(look.scale(1.8D));
            BlockPos pos = BlockPos.containing(spawn.x, player.getY(), spawn.z);
            KnockerEntity knocker = ModEntities.KNOCKER.get().create(level);
            if (knocker != null) {
                knocker.moveTo(pos, player.getYRot(), 0.0F);
                knocker.bindOwner(player);
                level.addFreshEntity(knocker);
                player.displayClientMessage(Component.literal("The Whisper susurra... Knocker ha llegado. ♡"), true);
            }
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
}

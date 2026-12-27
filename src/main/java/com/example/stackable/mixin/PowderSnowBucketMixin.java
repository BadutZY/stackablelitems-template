package com.example.stackable.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Prediction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SolidBucketItem;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// Catatan: di nama Mojang, PowderSnowBucketItem (Yarn) bernama SolidBucketItem.
@Mixin(SolidBucketItem.class)
public class PowderSnowBucketMixin {

    @Inject(method = "useOn", at = @At("HEAD"), cancellable = true)
    private void fixStackedPowderSnowBucketUsage(UseOnContext context,
                                                 CallbackInfoReturnable<InteractionResult> cir) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Player player = context.getPlayer();
        ItemStack stack = context.getItemInHand();

        if (player == null) {
            return;
        }

        // Hanya proses jika item ini adalah POWDER_SNOW_BUCKET dan stacknya lebih dari 1
        if (stack.getItem() == Items.POWDER_SNOW_BUCKET && stack.getCount() > 1) {
            BlockPos targetPos = pos.relative(context.getClickedFace());

            // Cek apakah posisi valid untuk menempatkan powder snow
            if (level.getBlockState(targetPos).isAir() || level.getBlockState(targetPos).canBeReplaced()) {
                if (!level.isClientSide()) {
                    // Tempatkan powder snow block
                    level.setBlockAndUpdate(targetPos, Blocks.POWDER_SNOW.defaultBlockState());

                    // Play sound
                    level.playSound(null, targetPos, SoundEvents.BUCKET_EMPTY_POWDER_SNOW,
                            SoundSource.BLOCKS, 1.0F, 1.0F);
                }

                // Hanya kurangi stack dan berikan bucket kosong jika player TIDAK dalam mode creative
                if (!player.hasInfiniteMaterials()) {
                    // Kurangi stack count sebanyak 1 saja
                    stack.shrink(1);

                    // Berikan empty bucket ke player (akan stack otomatis)
                    ItemStack emptyBucket = new ItemStack(Items.BUCKET);
                    if (!player.getInventory().add(emptyBucket)) {
                        // 26.3: LivingEntity#drop sekarang butuh parameter Prediction (hanya server yang spawn item)
                        player.drop(emptyBucket, false, Prediction.SERVER_ONLY);
                    }
                }

                cir.setReturnValue(InteractionResult.SUCCESS);
            } else {
                cir.setReturnValue(InteractionResult.FAIL);
            }
        }
    }
}
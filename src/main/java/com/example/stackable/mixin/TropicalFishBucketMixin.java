package com.example.stackable.mixin;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.MobBucketItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.concurrent.ThreadLocalRandom;

/**
 * Perbaikan Tropical Fish saat bucket sudah di-stack.
 *
 * - Bucket satuan (count == 1)  : jenis ikan tetap sama seperti yang diambil.
 * - Bucket dalam stack (count > 1): setiap kali dilepas, jenis ikan di-random
 *   (pola + warna badan + warna pola), jadi 1 stack tidak jadi satu jenis saja.
 *
 * Stack asli tidak diubah; hanya salinan yang dipakai untuk spawn ikan yang di-random.
 */
@Mixin(MobBucketItem.class)
public class TropicalFishBucketMixin {

    @ModifyVariable(method = "checkExtraContent", at = @At("HEAD"), argsOnly = true)
    private ItemStack stackable$randomizeTropicalFish(ItemStack stack) {
        if (stack.getItem() != Items.TROPICAL_FISH_BUCKET || stack.getCount() <= 1) {
            return stack;
        }

        ThreadLocalRandom random = ThreadLocalRandom.current();
        ItemStack copy = stack.copy();

        // Pola ikan: ambil semua nilai enum dari tipe pola yang sedang tersimpan di bucket
        var currentPattern = copy.get(DataComponents.TROPICAL_FISH_PATTERN);
        if (currentPattern != null) {
            var patterns = currentPattern.getDeclaringClass().getEnumConstants();
            copy.set(DataComponents.TROPICAL_FISH_PATTERN, patterns[random.nextInt(patterns.length)]);
        }

        // Warna badan dan warna pola
        DyeColor[] colors = DyeColor.values();
        copy.set(DataComponents.TROPICAL_FISH_BASE_COLOR, colors[random.nextInt(colors.length)]);
        copy.set(DataComponents.TROPICAL_FISH_PATTERN_COLOR, colors[random.nextInt(colors.length)]);

        return copy;
    }
}
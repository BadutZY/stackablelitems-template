package com.example.stackable.mixin;

import com.example.stackable.StackableTotem;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class)
public class ItemStackMixin {

    /**
     * Di Minecraft 26.1, getMaxStackSize() tidak lagi dideklarasikan di ItemStack,
     * tetapi menjadi default method di interface ItemInstance (yang di-implement ItemStack).
     * Karena itu @Inject ke ItemStack.getMaxStackSize tidak bisa menemukan target.
     *
     * Solusinya: Mixin menambahkan method ini ke ItemStack sehingga meng-override
     * default method dari ItemInstance. Logikanya sama dengan versi lama:
     * jika item ada di STACKABLE_ITEMS pakai nilai kita, selain itu pakai nilai vanilla.
     */
    public int getMaxStackSize() {
        ItemStack stack = (ItemStack)(Object)this;

        // Check if this item is in our stackable items map
        Integer newMaxCount = StackableTotem.getStackableItems().get(stack.getItem());
        if (newMaxCount != null) {
            return newMaxCount;
        }

        // Nilai vanilla (sama seperti implementasi default ItemInstance)
        return stack.getOrDefault(DataComponents.MAX_STACK_SIZE, 1);
    }

    @Inject(method = "isStackable", at = @At("HEAD"), cancellable = true)
    private void makeItemsStackableCheck(CallbackInfoReturnable<Boolean> cir) {
        ItemStack stack = (ItemStack)(Object)this;

        // Check if this item is in our stackable items map
        if (StackableTotem.getStackableItems().containsKey(stack.getItem())) {
            cir.setReturnValue(true);
        }
    }

    // Fix untuk fish bucket & sulfur cube bucket stacking - ignore NBT/component differences
    // (bucket yang diambil dari dunia membawa data entity sehingga komponennya beda dan tidak bisa merge)
    @Inject(method = "isSameItemSameComponents", at = @At("HEAD"), cancellable = true)
    private static void allowFishBucketComponentsEqual(ItemStack stack, ItemStack otherStack,
                                                       CallbackInfoReturnable<Boolean> cir) {
        // Jika kedua item adalah bucket mob (fish/sulfur cube) yang stackable, izinkan combine
        if (stack.getItem() == otherStack.getItem() &&
                isFishBucketStatic(stack) &&
                StackableTotem.getStackableItems().containsKey(stack.getItem())) {
            cir.setReturnValue(true);
        }
    }

    private static boolean isFishBucketStatic(ItemStack stack) {
        var item = stack.getItem();
        return item == Items.PUFFERFISH_BUCKET ||
                item == Items.AXOLOTL_BUCKET ||
                item == Items.COD_BUCKET ||
                item == Items.SALMON_BUCKET ||
                item == Items.TADPOLE_BUCKET ||
                item == Items.TROPICAL_FISH_BUCKET ||
                item == Items.SULFUR_CUBE_BUCKET;
    }
}
package com.example.stackable;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;

public class StackableTotem implements ModInitializer {
    public static final String MOD_ID = "stackable-totem";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static final Map<Item, Integer> STACKABLE_ITEMS = new HashMap<>();

    /**
     * 16 warna dye vanilla (ID item = "<warna>_<jenis>", contoh: "red_bed").
     * Sejak Minecraft 26.2 field Items.RED_BED, Items.BLUE_BANNER, Items.WHITE_HARNESS, dst.
     * sudah dihapus karena digabung menjadi satu ColorCollection, sehingga item berwarna
     * diambil lewat registry menggunakan ID-nya (ID item sendiri tidak berubah).
     */
    private static final String[] DYE_COLORS = {
            "white", "gray", "light_gray", "black", "brown", "red", "orange", "yellow",
            "green", "lime", "cyan", "blue", "light_blue", "magenta", "pink", "purple"
    };

    /** Daftarkan item "<warna>_<suffix>" untuk semua 16 warna dengan max stack yang sama. */
    private static void putAllColors(String suffix, int maxCount) {
        for (String color : DYE_COLORS) {
            Identifier id = Identifier.fromNamespaceAndPath("minecraft", color + "_" + suffix);
            Item item = BuiltInRegistries.ITEM.getValue(id);
            if (item == Items.AIR) {
                LOGGER.warn("Item {} tidak ditemukan di registry, dilewati.", id);
                continue;
            }
            STACKABLE_ITEMS.put(item, maxCount);
        }
    }

    static {
        // RANDOM
        STACKABLE_ITEMS.put(Items.TOTEM_OF_UNDYING, 64);
        STACKABLE_ITEMS.put(Items.ENDER_PEARL, 64);
        STACKABLE_ITEMS.put(Items.EGG, 64);
        STACKABLE_ITEMS.put(Items.BLUE_EGG, 64);
        STACKABLE_ITEMS.put(Items.BROWN_EGG, 64);
        STACKABLE_ITEMS.put(Items.SNOWBALL, 64);
        STACKABLE_ITEMS.put(Items.ELYTRA, 16);
        STACKABLE_ITEMS.put(Items.CAKE, 16);

        // MINECART
        STACKABLE_ITEMS.put(Items.MINECART, 16);
        STACKABLE_ITEMS.put(Items.CHEST_MINECART, 16);
        STACKABLE_ITEMS.put(Items.FURNACE_MINECART, 16);
        STACKABLE_ITEMS.put(Items.HOPPER_MINECART, 16);
        STACKABLE_ITEMS.put(Items.TNT_MINECART, 16);
        STACKABLE_ITEMS.put(Items.COMMAND_BLOCK_MINECART, 16);

        // BUCKET
        STACKABLE_ITEMS.put(Items.BUCKET, 64);
        STACKABLE_ITEMS.put(Items.PUFFERFISH_BUCKET, 64);
        STACKABLE_ITEMS.put(Items.AXOLOTL_BUCKET, 64);
        STACKABLE_ITEMS.put(Items.COD_BUCKET, 64);
        STACKABLE_ITEMS.put(Items.SALMON_BUCKET, 64);
        STACKABLE_ITEMS.put(Items.TADPOLE_BUCKET, 64);
        STACKABLE_ITEMS.put(Items.TROPICAL_FISH_BUCKET, 64);
        STACKABLE_ITEMS.put(Items.MILK_BUCKET, 64);
        STACKABLE_ITEMS.put(Items.LAVA_BUCKET, 64);
        STACKABLE_ITEMS.put(Items.WATER_BUCKET, 64);
        STACKABLE_ITEMS.put(Items.POWDER_SNOW_BUCKET, 64);
        STACKABLE_ITEMS.put(Items.SULFUR_CUBE_BUCKET, 64);

        //NAUTILUS ARMOR
        STACKABLE_ITEMS.put(Items.IRON_NAUTILUS_ARMOR, 16);
        STACKABLE_ITEMS.put(Items.GOLDEN_NAUTILUS_ARMOR, 16);
        STACKABLE_ITEMS.put(Items.DIAMOND_NAUTILUS_ARMOR, 16);
        STACKABLE_ITEMS.put(Items.COPPER_NAUTILUS_ARMOR, 16);
        STACKABLE_ITEMS.put(Items.NETHERITE_NAUTILUS_ARMOR, 16);

        //NAUTILUS ARMOR
        STACKABLE_ITEMS.put(Items.IRON_NAUTILUS_ARMOR, 16);
        STACKABLE_ITEMS.put(Items.GOLDEN_NAUTILUS_ARMOR, 16);
        STACKABLE_ITEMS.put(Items.DIAMOND_NAUTILUS_ARMOR, 16);
        STACKABLE_ITEMS.put(Items.COPPER_NAUTILUS_ARMOR, 16);
        STACKABLE_ITEMS.put(Items.NETHERITE_NAUTILUS_ARMOR, 16);

        //HORSE ARMOR
        STACKABLE_ITEMS.put(Items.SADDLE, 16);
        STACKABLE_ITEMS.put(Items.LEATHER_HORSE_ARMOR, 16);
        STACKABLE_ITEMS.put(Items.IRON_HORSE_ARMOR, 16);
        STACKABLE_ITEMS.put(Items.GOLDEN_HORSE_ARMOR, 16);
        STACKABLE_ITEMS.put(Items.DIAMOND_HORSE_ARMOR, 16);
        STACKABLE_ITEMS.put(Items.COPPER_HORSE_ARMOR, 16);
        STACKABLE_ITEMS.put(Items.NETHERITE_HORSE_ARMOR, 16);

        //HARNESS
        // Di 26.2 item berwarna digabung jadi ColorCollection (Items.HARNESS), jadi diambil via registry
        putAllColors("harness", 16);

        //BED
        putAllColors("bed", 64);

        //BANNER
        putAllColors("banner", 64);

        //BOAT
        STACKABLE_ITEMS.put(Items.OAK_BOAT, 16);
        STACKABLE_ITEMS.put(Items.SPRUCE_BOAT, 16);
        STACKABLE_ITEMS.put(Items.BIRCH_BOAT, 16);
        STACKABLE_ITEMS.put(Items.JUNGLE_BOAT, 16);
        STACKABLE_ITEMS.put(Items.ACACIA_BOAT, 16);
        STACKABLE_ITEMS.put(Items.DARK_OAK_BOAT, 16);
        STACKABLE_ITEMS.put(Items.MANGROVE_BOAT, 16);
        STACKABLE_ITEMS.put(Items.CHERRY_BOAT, 16);
        STACKABLE_ITEMS.put(Items.PALE_OAK_BOAT, 16);
        STACKABLE_ITEMS.put(Items.POPLAR_BOAT, 16);
        STACKABLE_ITEMS.put(Items.BAMBOO_RAFT, 16);

        STACKABLE_ITEMS.put(Items.OAK_CHEST_BOAT, 16);
        STACKABLE_ITEMS.put(Items.SPRUCE_CHEST_BOAT, 16);
        STACKABLE_ITEMS.put(Items.BIRCH_CHEST_BOAT, 16);
        STACKABLE_ITEMS.put(Items.JUNGLE_CHEST_BOAT, 16);
        STACKABLE_ITEMS.put(Items.ACACIA_CHEST_BOAT, 16);
        STACKABLE_ITEMS.put(Items.DARK_OAK_CHEST_BOAT, 16);
        STACKABLE_ITEMS.put(Items.MANGROVE_CHEST_BOAT, 16);
        STACKABLE_ITEMS.put(Items.CHERRY_CHEST_BOAT, 16);
        STACKABLE_ITEMS.put(Items.PALE_OAK_CHEST_BOAT, 16);
        STACKABLE_ITEMS.put(Items.POPLAR_CHEST_BOAT, 16);
        STACKABLE_ITEMS.put(Items.BAMBOO_CHEST_RAFT, 16);

        //POTION
        STACKABLE_ITEMS.put(Items.POTION, 64);
        STACKABLE_ITEMS.put(Items.LINGERING_POTION, 64);
        STACKABLE_ITEMS.put(Items.SPLASH_POTION, 64);
    }

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing Stackable Items mod...");

        // Catatan Lava Bucket + Furnace/Blast Furnace/Smoker:
        // Sejak Minecraft 26.3 vanilla sendiri yang menjatuhkan bucket kosong di samping furnace
        // saat bahan bakar yang punya sisa (lava bucket) terpakai dan stack-nya masih ada sisa.
        // Karena itu mod tidak lagi men-drop bucket kosong secara manual (dulu menyebabkan drop 2x).

        LOGGER.info("Stackable Items mod initialized! Modified {} items.", STACKABLE_ITEMS.size());
    }

    public static Map<Item, Integer> getStackableItems() {
        return STACKABLE_ITEMS;
    }

    public static void addStackableItem(Item item, int maxCount) {
        STACKABLE_ITEMS.put(item, maxCount);
    }
}

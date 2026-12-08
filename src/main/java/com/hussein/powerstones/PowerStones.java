
package com.hussein.powerstones;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

public final class PowerStones implements ModInitializer {

    public static final String MOD_ID = "powerstones";

    public static final Item RED_STONE = register("red_stone");
    public static final Item YELLOW_STONE = register("yellow_stone");
    public static final Item GREEN_STONE = register("green_stone");
    public static final Item BLUE_STONE = register("blue_stone");
    public static final Item BLACK_STONE = register("black_stone");
    public static final Item PINK_STONE = register("pink_stone");
    public static final Item WHITE_STONE = register("white_stone");

    private static Item register(String name) {
        ResourceKey<Item> key = ResourceKey.create(
            Registries.ITEM,
            Identifier.fromNamespaceAndPath(MOD_ID, name)
        );

        Item item = new Item(new Item.Properties().setId(key));
        Registry.register(BuiltInRegistries.ITEM, key, item);
        return item;
    }

    @Override
    public void onInitialize() {
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS)
            .register(group -> {
                group.accept(RED_STONE);
                group.accept(YELLOW_STONE);
                group.accept(GREEN_STONE);
                group.accept(BLUE_STONE);
                group.accept(BLACK_STONE);
                group.accept(PINK_STONE);
                group.accept(WHITE_STONE);
            });
    }
}

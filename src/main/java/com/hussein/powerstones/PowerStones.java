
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

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class PowerStones implements ModInitializer {

    public static final String MOD_ID = "powerstones";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final Item RED_STONE = register("red_stone");
    public static final Item GREEN_STONE = register("green_stone");
    public static final Item YELLOW_STONE = register("yellow_stone");
    public static final Item BLUE_STONE = register("blue_stone");
    public static final Item BLACK_STONE = register("black_stone");
    public static final Item WHITE_STONE = register("white_stone");
    public static final Item ORANGE_STONE = register("orange_stone");

    private static Item register(String name) {
        ResourceKey<Item> key = ResourceKey.create(
            Registries.ITEM,
            Identifier.fromNamespaceAndPath(MOD_ID, name)
        );

        Item item = new Item(new Item.Properties().setId(key));

        return Registry.register(BuiltInRegistries.ITEM, key, item);
    }

    @Override
    public void onInitialize() {

        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS)
            .register(entries -> {
                entries.accept(RED_STONE);
                entries.accept(GREEN_STONE);
                entries.accept(YELLOW_STONE);
                entries.accept(BLUE_STONE);
                entries.accept(BLACK_STONE);
                entries.accept(WHITE_STONE);
                entries.accept(ORANGE_STONE);
            });

        LOGGER.info("Power Stones: Seven stones registered!");
    }
}

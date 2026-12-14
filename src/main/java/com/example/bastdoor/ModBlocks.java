package com.example.bastdoor;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;

public final class ModBlocks {
    private static Block blockKeyPlaceholder;

    public static final Block BAST_DOOR = registerBlock("bast_door", properties -> new DoorBlock(
            BlockSetType.OAK,
            BlockBehaviour.Properties.of()
                    .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(BastDoorMod.MOD_ID, "bast_door")))
                    .sound(SoundType.WOOD)
                    .strength(3.0F)
                    .noOcclusion()));

    private ModBlocks() {
    }

    private interface BlockFactory {
        Block create(ResourceKey<Block> key);
    }

    private static Block registerBlock(String name, BlockFactory factory) {
        ResourceKey<Block> blockKey =
                ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(BastDoorMod.MOD_ID, name));
        Block block = factory.create(blockKey);
        Block registered = Registry.register(BuiltInRegistries.BLOCK, blockKey, block);

        ResourceKey<Item> itemKey =
                ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(BastDoorMod.MOD_ID, name));
        Registry.register(BuiltInRegistries.ITEM, itemKey,
                new BlockItem(registered, new Item.Properties().setId(itemKey)));

        return registered;
    }

    public static void init() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register(output -> output.accept(BAST_DOOR));
    }
}

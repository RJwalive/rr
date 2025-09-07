package net.rj.block;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.MapColor;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.rj.RjsClimbingMod;
import net.rj.block.custom.Corpse;

public class RjBlocks {

    public static final Block CORPSE = registerBlock("corpse",
            new Corpse(AbstractBlock.Settings.create()
                    .mapColor(MapColor.BROWN)
                    .strength(2.0f, 6.0f)
                    .sounds(BlockSoundGroup.BONE)
                    .nonOpaque()
                    .notSolid()
            ));

    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, Identifier.of(RjsClimbingMod.MOD_ID, name), block);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(Registries.ITEM, Identifier.of(RjsClimbingMod.MOD_ID, name),
                new BlockItem(block, new Item.Settings()));
    }

    public static void registerModBlocks() {
        RjsClimbingMod.LOGGER.info("Registering Mod Blocks for " + RjsClimbingMod.MOD_ID);


        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {
            entries.add(CORPSE);
        });
    }
}
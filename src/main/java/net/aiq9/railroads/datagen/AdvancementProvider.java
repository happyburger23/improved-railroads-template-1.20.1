package net.aiq9.railroads.datagen;

import net.aiq9.railroads.ImprovedRailroads;
import net.aiq9.railroads.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.minecraft.advancement.Advancement;
import net.minecraft.advancement.AdvancementEntry;
import net.minecraft.advancement.AdvancementFrame;
import net.minecraft.advancement.criterion.InventoryChangedCriterion;
import net.minecraft.block.Blocks;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.function.Consumer;

public class AdvancementProvider extends FabricAdvancementProvider {
    public AdvancementProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateAdvancement(Consumer<AdvancementEntry> consumer) {
        AdvancementEntry rootAdvancement = Advancement.Builder.create()
                .display(
                        ModBlocks.BALLAST_BLOCK, //display icon
                        Text.literal("Laying the Groundwork"),//the title
                        Text.literal("Craft some Ballast"), //the description
                        new Identifier(ImprovedRailroads.MOD_ID, "textures/block/ballast.png"), //the background texture
                        AdvancementFrame.TASK,
                        true, //show toast in top right of screen
                        true, //announce in chat
                        false //hidden in advancement tab. DEFAULT: TRUE
                )
                //The first string used in criterion is the name referenced by other advancements when they want to have 'requirements'
                .criterion("got_ballast", InventoryChangedCriterion.Conditions.items(ModBlocks.BALLAST_BLOCK))
                .build(consumer, ImprovedRailroads.MOD_ID + "/root");

        //regular rail advancements
        AdvancementEntry craftWoodenRail = Advancement.Builder.create().parent(rootAdvancement)
                .display(
                        ModBlocks.WOODEN_RAIL,
                        Text.literal("Make Tracks"),
                        Text.literal("Craft Wooden Rails"),
                        null,
                        AdvancementFrame.TASK,
                        true,
                        true,
                        false
                )
                .criterion("got_wooden_rails", InventoryChangedCriterion.Conditions.items(ModBlocks.WOODEN_RAIL))
                .build(consumer, ImprovedRailroads.MOD_ID + "/craft_wooden_rails");

        AdvancementEntry craftIronRail = Advancement.Builder.create().parent(rootAdvancement)
                .display(
                        Blocks.RAIL,
                        Text.literal("Lay the Iron Road"),
                        Text.literal("Craft (Iron) Rails"),
                        null,
                        AdvancementFrame.TASK,
                        true,
                        true,
                        false
                )
                .criterion("got_iron_rails", InventoryChangedCriterion.Conditions.items(Blocks.RAIL))
                .build(consumer, ImprovedRailroads.MOD_ID + "/craft_iron_rails");

        AdvancementEntry craftCopperRail = Advancement.Builder.create().parent(rootAdvancement)
                .display(
                        ModBlocks.COPPER_RAIL,
                        Text.literal("Copper Connections"),
                        Text.literal("Craft Copper Rails"),
                        null,
                        AdvancementFrame.TASK,
                        true,
                        true,
                        false
                )
                .criterion("got_copper_rails", InventoryChangedCriterion.Conditions.items(ModBlocks.COPPER_RAIL))
                .build(consumer, ImprovedRailroads.MOD_ID + "/craft_copper_rails");

        //tieless rail advancements
        AdvancementEntry craftWoodenTielessRail = Advancement.Builder.create().parent(craftWoodenRail)
                .display(
                        ModBlocks.WOODEN_TIELESS_RAIL,
                        Text.literal("Look Mom! No ties!"),
                        Text.literal("Craft Tieless Wooden Rails"),
                        null,
                        AdvancementFrame.TASK,
                        true,
                        true,
                        false
                )
                .criterion("got_wooden_tieless_rails", InventoryChangedCriterion.Conditions.items(ModBlocks.WOODEN_TIELESS_RAIL))
                .build(consumer, ImprovedRailroads.MOD_ID + "/craft_wooden_tieless_rails");

        AdvancementEntry craftIronTielessRail = Advancement.Builder.create().parent(craftIronRail)
                .display(
                        ModBlocks.TIELESS_RAIL,
                        Text.literal("Nothing's Tying Me to You"),
                        Text.literal("Craft Tieless (Iron) Rails"),
                        null,
                        AdvancementFrame.TASK,
                        true,
                        true,
                        false
                )
                .criterion("got_tieless_rails", InventoryChangedCriterion.Conditions.items(ModBlocks.TIELESS_RAIL))
                .build(consumer, ImprovedRailroads.MOD_ID + "/craft_tieless_rails");

        //custom crafting table advancements
        AdvancementEntry craftRailCrafter = Advancement.Builder.create().parent(rootAdvancement)
                .display(
                        ModBlocks.RAIL_CRAFTING_TABLE,
                        Text.literal("Get This Minecart Rolling"),
                        Text.literal("Craft Rail Crafting Table"),
                        null,
                        AdvancementFrame.TASK,
                        true,
                        true,
                        false
                )
                .criterion("got_rail_crafting_table", InventoryChangedCriterion.Conditions.items(ModBlocks.RAIL_CRAFTING_TABLE))
                .build(consumer, ImprovedRailroads.MOD_ID + "/craft_rail_crafting_table");

        AdvancementEntry craftMinecartCrafter = Advancement.Builder.create().parent(rootAdvancement)
                .display(
                        ModBlocks.MINECART_CRAFTING_TABLE,
                        Text.literal("Minecarts For Days"),
                        Text.literal("Craft Minecart Crafting Table"),
                        null,
                        AdvancementFrame.TASK,
                        true,
                        true,
                        false
                )
                .criterion("got_minecart_crafting_table", InventoryChangedCriterion.Conditions.items(ModBlocks.MINECART_CRAFTING_TABLE))
                .build(consumer, ImprovedRailroads.MOD_ID + "/craft_minecart_crafting_table");

        //noteblock rail
        AdvancementEntry craftNoteBlockRail = Advancement.Builder.create().parent(craftIronRail)
                .display(
                        ModBlocks.NOTE_BLOCK_RAIL,
                        Text.literal("Musical Minecarts"),
                        Text.literal("Craft Note Block Rails"),
                        null,
                        AdvancementFrame.TASK,
                        true,
                        true,
                        false
                )
                .criterion("got_note_block_rails", InventoryChangedCriterion.Conditions.items(ModBlocks.NOTE_BLOCK_RAIL))
                .build(consumer, ImprovedRailroads.MOD_ID + "/craft_note_block_rails");

        //rail intersection
        AdvancementEntry craftIronRailIntersection = Advancement.Builder.create().parent(craftIronRail)
                .display(
                        ModBlocks.INTERSECTION_RAIL,
                        Text.literal("Crossed Lines"),
                        Text.literal("Craft Intersection Rail"),
                        null,
                        AdvancementFrame.TASK,
                        true,
                        true,
                        false
                )
                .criterion("got_rail_intersection", InventoryChangedCriterion.Conditions.items(ModBlocks.INTERSECTION_RAIL))
                .build(consumer, ImprovedRailroads.MOD_ID + "/craft_rail_intersection");
    }
}

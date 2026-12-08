package com.workshopcraft.simplebarrels.item;

import com.workshopcraft.simplebarrels.block.ModdedBarrelBlock;
//? if >=26.1 {
import com.workshopcraft.simplebarrels.registry.ModContent;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.block.Block;

import java.util.function.Consumer;
//?} else if >=1.21 && <26.1 {
/*import com.workshopcraft.simplebarrels.registry.ModContent;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.block.Block;

import java.util.List;
*///?} else if <1.21 {
/*import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

import java.util.List;
*///?}

public class ModdedBarrelItem extends BlockItem {
    public ModdedBarrelItem(Block block, Properties props) {
        super(block, props);
    }

    @Override
    public Component getName(ItemStack stack) {
        //? if >=26.1 {
        return ModdedBarrelBlock.name(stack.get(ModContent.WOOD));
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext ctx, TooltipDisplay display, Consumer<Component> lines, TooltipFlag flag) {
        Identifier wood = stack.get(ModContent.WOOD);
        if (wood == null) return;
        Component mod = ModdedBarrelBlock.modName(wood);
        if (!BuiltInRegistries.BLOCK.containsKey(wood)) mod = Component.translatable("tooltip.simplebarrels.missing_mod", mod);
        lines.accept(mod.copy().withStyle(ChatFormatting.GRAY));
        //?} else if >=1.21 && <26.1 {
        /*return ModdedBarrelBlock.name(stack.get(ModContent.WOOD));
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext ctx, List<Component> lines, TooltipFlag flag) {
        ResourceLocation wood = stack.get(ModContent.WOOD);
        if (wood == null) return;
        Component mod = ModdedBarrelBlock.modName(wood);
        if (!BuiltInRegistries.BLOCK.containsKey(wood)) mod = Component.translatable("tooltip.simplebarrels.missing_mod", mod);
        lines.add(mod.copy().withStyle(ChatFormatting.GRAY));
        *///?} else if <1.21 {
        /*return ModdedBarrelBlock.name(ModdedBarrelBlock.woodOf(stack));
    }

    @Override
    public void appendHoverText(ItemStack stack, Level level, List<Component> lines, TooltipFlag flag) {
        ResourceLocation wood = ModdedBarrelBlock.woodOf(stack);
        if (wood == null) return;
        Component mod = ModdedBarrelBlock.modName(wood);
        if (!BuiltInRegistries.BLOCK.containsKey(wood)) mod = Component.translatable("tooltip.simplebarrels.missing_mod", mod);
        lines.add(mod.copy().withStyle(ChatFormatting.GRAY));
        *///?}
    }
}

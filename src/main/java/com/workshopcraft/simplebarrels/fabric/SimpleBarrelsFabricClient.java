package com.workshopcraft.simplebarrels.fabric;
//? if fabric {

//?}
//? if fabric && >=26.1 {
import com.workshopcraft.simplebarrels.SimpleBarrels;
import com.workshopcraft.simplebarrels.client.BarrelRenderer;
import com.workshopcraft.simplebarrels.client.FluidBarrelRenderer;
import com.workshopcraft.simplebarrels.client.ModdedBarrelItemRenderer;
import com.workshopcraft.simplebarrels.registry.ModContent;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.special.SpecialModelRenderers;
//?} else if fabric && <26.1 {
/*import com.workshopcraft.simplebarrels.client.BarrelRenderer;
import com.workshopcraft.simplebarrels.client.ModdedBarrelModel;
import net.fabricmc.fabric.api.client.rendering.v1.BuiltinItemRendererRegistry;
import com.workshopcraft.simplebarrels.registry.ModContent;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
*///?}
//? if fabric {

public class SimpleBarrelsFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BlockEntityRenderers.register(ModContent.BARREL_BE, BarrelRenderer::new);
//?}
        //? if fabric && >=26.1 {
        BlockEntityRenderers.register(ModContent.FLUID_BARREL_BE, FluidBarrelRenderer::new);
        SpecialModelRenderers.ID_MAPPER.put(SimpleBarrels.id("modded_barrel"), ModdedBarrelItemRenderer.Unbaked.MAP_CODEC);
        //?} else if fabric && <26.1 {
        /*BuiltinItemRendererRegistry.INSTANCE.register(ModContent.MODDED_BARREL_ITEM, (stack, mode, pose, buffers, light, overlay) -> ModdedBarrelModel.renderItem(stack, pose, buffers, light, overlay));
        *///?}
    //? if fabric {
    }
}
    //?}

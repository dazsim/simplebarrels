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
//? if >=26.4 {
/*import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.core.Registry;
import net.minecraft.world.level.block.entity.BlockEntity;
*///?} else {
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.special.SpecialModelRenderers;
//?}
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
    //? if >=26.4 {
    /*// 26.4 renderers live in client registries (Fabric keeps them open during client init), keyed by the block entity type id
    private static <T extends BlockEntity, S extends BlockEntityRenderState> void be(String id, BlockEntityRendererProvider<T, S> p) {
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, SimpleBarrels.id(id), p);
    }

    @Override
    public void onInitializeClient() {
        be("barrel", BarrelRenderer::new);
        be("fluid_barrel", FluidBarrelRenderer::new);
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, SimpleBarrels.id("modded_barrel"), ModdedBarrelItemRenderer.Unbaked.MAP_CODEC);
    *///?} else {
    @Override
    public void onInitializeClient() {
        BlockEntityRenderers.register(ModContent.BARREL_BE, BarrelRenderer::new);
    //?}
//?}
        //? if fabric && >=26.1 && <26.4 {
        BlockEntityRenderers.register(ModContent.FLUID_BARREL_BE, FluidBarrelRenderer::new);
        SpecialModelRenderers.ID_MAPPER.put(SimpleBarrels.id("modded_barrel"), ModdedBarrelItemRenderer.Unbaked.MAP_CODEC);
        //?} else if fabric && <26.1 {
        /*BuiltinItemRendererRegistry.INSTANCE.register(ModContent.MODDED_BARREL_ITEM, (stack, mode, pose, buffers, light, overlay) -> ModdedBarrelModel.renderItem(stack, pose, buffers, light, overlay));
        *///?}
    //? if fabric {
    }
}
    //?}

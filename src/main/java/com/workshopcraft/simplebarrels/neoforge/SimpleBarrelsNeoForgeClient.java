package com.workshopcraft.simplebarrels.neoforge;
//? if neoforge {
/*
*///?}
//? if neoforge && >=26.4 {
/*import com.workshopcraft.simplebarrels.SimpleBarrels;
import com.workshopcraft.simplebarrels.client.BarrelRenderer;
import com.workshopcraft.simplebarrels.client.FluidBarrelRenderer;
import com.workshopcraft.simplebarrels.client.ModdedBarrelItemRenderer;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.RegisterEvent;

// 26.4 renderers live in client registries, keyed by the block entity type id
@Mod(value = SimpleBarrels.MOD_ID, dist = Dist.CLIENT)
public class SimpleBarrelsNeoForgeClient {
    private static <T extends BlockEntity, S extends BlockEntityRenderState> BlockEntityRendererProvider<?, ?> be(BlockEntityRendererProvider<T, S> p) {
        return p;
    }

    public SimpleBarrelsNeoForgeClient(IEventBus modBus) {
        modBus.addListener((RegisterEvent e) -> {
            e.register(ClientRegistries.BLOCK_ENTITY_RENDERER, SimpleBarrels.id("barrel"), () -> be(BarrelRenderer::new));
            e.register(ClientRegistries.BLOCK_ENTITY_RENDERER, SimpleBarrels.id("fluid_barrel"), () -> be(FluidBarrelRenderer::new));
            e.register(ClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, SimpleBarrels.id("modded_barrel"), () -> ModdedBarrelItemRenderer.Unbaked.MAP_CODEC);
        });
*///?} else if neoforge && >=26.1 {
/*import com.workshopcraft.simplebarrels.SimpleBarrels;
import com.workshopcraft.simplebarrels.client.BarrelRenderer;
import com.workshopcraft.simplebarrels.client.FluidBarrelRenderer;
import com.workshopcraft.simplebarrels.client.ModdedBarrelItemRenderer;
import com.workshopcraft.simplebarrels.registry.ModContent;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterSpecialModelRendererEvent;

@Mod(value = SimpleBarrels.MOD_ID, dist = Dist.CLIENT)
public class SimpleBarrelsNeoForgeClient {
    public SimpleBarrelsNeoForgeClient(IEventBus modBus) {
        modBus.addListener((EntityRenderersEvent.RegisterRenderers e) -> {
            e.registerBlockEntityRenderer(ModContent.BARREL_BE, BarrelRenderer::new);
            e.registerBlockEntityRenderer(ModContent.FLUID_BARREL_BE, FluidBarrelRenderer::new);
        });
        modBus.addListener((RegisterSpecialModelRendererEvent e) -> {
            e.register(SimpleBarrels.id("modded_barrel"), ModdedBarrelItemRenderer.Unbaked.MAP_CODEC);
        });
*///?} else if neoforge && <26.1 {
/*import com.workshopcraft.simplebarrels.client.BarrelRenderer;
import com.workshopcraft.simplebarrels.client.ModdedBarrelModel;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import com.workshopcraft.simplebarrels.registry.ModContent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

public final class SimpleBarrelsNeoForgeClient {
    private SimpleBarrelsNeoForgeClient() {}

    interface ItemDraw {
        void render(ItemStack stack, PoseStack pose, MultiBufferSource buffers, int light, int overlay);
    }

    private static IClientItemExtensions extension(ItemDraw draw) {
        return new IClientItemExtensions() {
            private BlockEntityWithoutLevelRenderer renderer;

            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                if (renderer == null) {
                    Minecraft mc = Minecraft.getInstance();
                    renderer = new BlockEntityWithoutLevelRenderer(mc.getBlockEntityRenderDispatcher(), mc.getEntityModels()) {
                        @Override
                        public void renderByItem(ItemStack stack, ItemDisplayContext ctx, PoseStack pose, MultiBufferSource buffers, int light, int overlay) {
                            draw.render(stack, pose, buffers, light, overlay);
                        }
                    };
                }
                return renderer;
            }
        };
    }

    static void init(IEventBus modBus) {
        modBus.addListener((RegisterClientExtensionsEvent e) -> {
            e.registerItem(extension(ModdedBarrelModel::renderItem), ModContent.MODDED_BARREL_ITEM);
        });
        modBus.addListener((EntityRenderersEvent.RegisterRenderers e) -> e.registerBlockEntityRenderer(ModContent.BARREL_BE, BarrelRenderer::new));
*///?}
    //? if neoforge {
    /*}
}
    *///?}

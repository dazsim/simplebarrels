plugins {
    id("dev.kikugie.stonecutter")
}

stonecutter active "26.1.2-fabric"

stonecutter parameters {
    val (version, loader) = current.project.split('-', limit = 2)

    properties {
        tags(version, loader)
    }

    constants {
        match(loader, "fabric", "neoforge", "forge")
    }

    // 26.2 moved block light lookup and dropped the block sheets; these are the render types 26.1's Sheets used
    replacements.string(current.parsed >= "26.2") {
        replace("LevelRenderer.getLightCoords(", "net.minecraft.util.LightCoordsUtil.getLightCoords(")
        replace("Sheets.cutoutBlockSheet()", "net.minecraft.client.renderer.rendertype.RenderTypes.entityCutoutCull(net.minecraft.client.renderer.texture.TextureAtlas.LOCATION_BLOCKS)")
    }

    replacements.string(current.parsed >= "26.2" && current.parsed < "26.3") {
        replace("Sheets.translucentBlockSheet()", "net.minecraft.client.renderer.rendertype.RenderTypes.entityTranslucentCullItemTarget(net.minecraft.client.renderer.texture.TextureAtlas.LOCATION_BLOCKS)")
    }

    // 26.3 has no item-target translucent type and renamed PoseStack.mulPose(Quaternionf) to rotate
    replacements.string(current.parsed >= "26.3") {
        replace("Sheets.translucentBlockSheet()", "net.minecraft.client.renderer.rendertype.RenderTypes.entityTranslucentCull(net.minecraft.client.renderer.texture.TextureAtlas.LOCATION_BLOCKS)")
        replace("pose.mulPose(Axis.", "pose.rotate(Axis.")
        replace("PushReaction.BLOCK", "PushReaction.IMMOVEABLE")
        // 26.3 marks unshaded quads with a shade direction override (UP) instead of a flag
        replace("q.materialInfo().shade() ? shade(q.direction()) : 1F", "shade(q.materialInfo().shadeDirectionOverride() != null ? q.materialInfo().shadeDirectionOverride() : q.direction())")
    }
}

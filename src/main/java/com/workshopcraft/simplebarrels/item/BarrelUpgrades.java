package com.workshopcraft.simplebarrels.item;

//? if >=1.21 {
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.workshopcraft.simplebarrels.block.BarrelBlockEntity;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
//?} else if <1.21 {
/*import com.workshopcraft.simplebarrels.block.BarrelBlockEntity;
import net.minecraft.nbt.CompoundTag;
*///?}

public record BarrelUpgrades(boolean showCount, boolean showItem, int capacity) {
    public static final BarrelUpgrades NONE = new BarrelUpgrades(false, false, BarrelBlockEntity.BASE_CAPACITY);

    //? if >=1.21 {
    public static final Codec<BarrelUpgrades> CODEC = RecordCodecBuilder.create(i -> i.group(
            Codec.BOOL.optionalFieldOf("show_count", false).forGetter(BarrelUpgrades::showCount),
            Codec.BOOL.optionalFieldOf("show_item", false).forGetter(BarrelUpgrades::showItem),
            Codec.INT.optionalFieldOf("capacity", BarrelBlockEntity.BASE_CAPACITY).forGetter(BarrelUpgrades::capacity)
    ).apply(i, BarrelUpgrades::new));

    public static final StreamCodec<ByteBuf, BarrelUpgrades> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL, BarrelUpgrades::showCount,
            ByteBufCodecs.BOOL, BarrelUpgrades::showItem,
            ByteBufCodecs.VAR_INT, BarrelUpgrades::capacity,
            BarrelUpgrades::new);

    public boolean isNone() { return equals(NONE); }
    //?} else if <1.21 {
    /*public void save(CompoundTag tag) {
        if (showCount) tag.putBoolean("ShowCount", true);
        if (showItem) tag.putBoolean("ShowItem", true);
        if (capacity != BarrelBlockEntity.BASE_CAPACITY) tag.putInt("Capacity", capacity);
    }

    public static BarrelUpgrades load(CompoundTag tag) {
        int cap = tag.contains("Capacity") ? tag.getInt("Capacity") : BarrelBlockEntity.BASE_CAPACITY;
        return new BarrelUpgrades(tag.getBoolean("ShowCount"), tag.getBoolean("ShowItem"), cap);
    }
    *///?}
}

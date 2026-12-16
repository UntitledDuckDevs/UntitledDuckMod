package net.untitledduckmod.common.item;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.inventory.tooltip.TooltipComponent;

public record SackTooltipComponent(SackItem.Type type, CompoundTag data, String title) implements TooltipComponent {
    public SackTooltipComponent {
        data = data.copy();
    }
}

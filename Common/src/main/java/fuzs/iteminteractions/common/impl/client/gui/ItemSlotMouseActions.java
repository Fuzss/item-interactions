package fuzs.iteminteractions.common.impl.client.gui;

import net.minecraft.client.gui.ItemSlotMouseAction;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;

import java.util.List;

/**
 * Support multiple {@code ItemSlotMouseActions} once again as was the case for Minecraft 26.3.
 *
 * @see net.minecraft.client.gui.screens.inventory.AbstractContainerScreen
 */
public final class ItemSlotMouseActions implements ItemSlotMouseAction {
    private final List<ItemSlotMouseAction> mouseActions;
    @Nullable
    private Slot lastSlot;

    public ItemSlotMouseActions(List<ItemSlotMouseAction> mouseActions) {
        this.mouseActions = List.copyOf(mouseActions);
    }

    public List<ItemSlotMouseAction> getMouseActions() {
        return this.mouseActions;
    }

    @Override
    public boolean matches(Slot slot) {
        // We must preserve this, so that onMouseScrolled can check which action it actually applies to.
        this.lastSlot = slot;
        for (ItemSlotMouseAction mouseAction : this.mouseActions) {
            if (mouseAction.matches(slot)) {
                return true;
            }
        }

        return false;
    }

    @Override
    public boolean onMouseScrolled(double scrollX, double scrollY, int slotIndex, ItemStack itemStack) {
        for (ItemSlotMouseAction mouseAction : this.mouseActions) {
            if (this.lastSlot != null && mouseAction.matches(this.lastSlot) && mouseAction.onMouseScrolled(scrollX,
                    scrollY,
                    slotIndex,
                    itemStack)) {
                return true;
            }
        }

        return false;
    }

    @Override
    public void onStopHovering(Slot hoveredSlot) {
        for (ItemSlotMouseAction mouseAction : this.mouseActions) {
            if (mouseAction.matches(hoveredSlot)) {
                mouseAction.onStopHovering(hoveredSlot);
            }
        }
    }

    @Override
    public void onSlotClicked(Slot slot, ContainerInput containerInput) {
        for (ItemSlotMouseAction mouseAction : this.mouseActions) {
            if (mouseAction.matches(slot)) {
                mouseAction.onSlotClicked(slot, containerInput);
            }
        }
    }
}

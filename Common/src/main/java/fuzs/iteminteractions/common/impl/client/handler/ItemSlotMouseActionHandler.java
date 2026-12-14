package fuzs.iteminteractions.common.impl.client.handler;

import fuzs.iteminteractions.common.impl.client.gui.CustomItemSlotMouseAction;
import fuzs.iteminteractions.common.impl.client.gui.ItemStorageScreen;
import fuzs.puzzleslib.common.api.event.v1.core.EventResult;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.ItemSlotMouseAction;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

import java.util.List;
import java.util.OptionalInt;

public class ItemSlotMouseActionHandler {

    public static void onAfterBackground(AbstractContainerScreen<?> screen, GuiGraphicsExtractor guiGraphics) {
        for (ItemSlotMouseAction mouseAction : getItemSlotMouseActions(screen)) {
            if (mouseAction instanceof CustomItemSlotMouseAction customMouseAction) {
                customMouseAction.onExtractBackground(guiGraphics);
            }
        }
    }

    public static void onAfterForeground(AbstractContainerScreen<?> screen, GuiGraphicsExtractor guiGraphics) {
        for (ItemSlotMouseAction mouseAction : getItemSlotMouseActions(screen)) {
            if (mouseAction instanceof CustomItemSlotMouseAction customMouseAction) {
                customMouseAction.onExtractForeground(guiGraphics);
            }
        }
    }

    public static EventResult onBeforeMouseClicked(AbstractContainerScreen<?> screen, MouseButtonEvent event) {
        ItemStack itemHeldByCursor = screen.getMenu().getCarried();
        if (!itemHeldByCursor.isEmpty()) {
            for (ItemSlotMouseAction mouseAction : getItemSlotMouseActions(screen)) {
                if (mouseAction instanceof CustomItemSlotMouseAction customMouseAction && customMouseAction.matches(
                        itemHeldByCursor) && customMouseAction.onMouseClicked(event,
                        OptionalInt.empty(),
                        itemHeldByCursor)) {
                    return EventResult.INTERRUPT;
                }
            }
        }

        SlotWidget slotWidget = screen.getHoveredSlot();
        Slot slot = slotWidget != null ? slotWidget.slot() : null;
        if (slot != null && slot.hasItem()) {
            for (ItemSlotMouseAction mouseAction : getItemSlotMouseActions(screen)) {
                if (mouseAction.matches(slot) && mouseAction instanceof CustomItemSlotMouseAction customMouseAction
                        && customMouseAction.onMouseClicked(event, OptionalInt.of(slot.index), slot.getItem())) {
                    return EventResult.INTERRUPT;
                }
            }
        }

        return EventResult.PASS;
    }

    public static EventResult onBeforeMouseRelease(AbstractContainerScreen<?> screen, MouseButtonEvent event) {
        ItemStack itemHeldByCursor = screen.getMenu().getCarried();
        if (!itemHeldByCursor.isEmpty()) {
            for (ItemSlotMouseAction mouseAction : getItemSlotMouseActions(screen)) {
                if (mouseAction instanceof CustomItemSlotMouseAction customMouseAction && customMouseAction.matches(
                        itemHeldByCursor) && customMouseAction.onMouseReleased(event,
                        OptionalInt.empty(),
                        itemHeldByCursor)) {
                    return EventResult.INTERRUPT;
                }
            }
        }

        SlotWidget slotWidget = screen.getHoveredSlot();
        Slot slot = slotWidget != null ? slotWidget.slot() : null;
        if (slot != null && slot.hasItem()) {
            for (ItemSlotMouseAction mouseAction : getItemSlotMouseActions(screen)) {
                if (mouseAction.matches(slot) && mouseAction instanceof CustomItemSlotMouseAction customMouseAction
                        && customMouseAction.onMouseReleased(event, OptionalInt.of(slot.index), slot.getItem())) {
                    return EventResult.INTERRUPT;
                }
            }
        }

        return EventResult.PASS;
    }

    public static EventResult onBeforeMouseDragged(AbstractContainerScreen<?> screen, MouseButtonEvent event, double dragX, double dragY) {
        ItemStack itemHeldByCursor = screen.getMenu().getCarried();
        if (!itemHeldByCursor.isEmpty()) {
            for (ItemSlotMouseAction mouseAction : getItemSlotMouseActions(screen)) {
                if (mouseAction instanceof CustomItemSlotMouseAction customMouseAction && customMouseAction.matches(
                        itemHeldByCursor) && customMouseAction.onMouseDragged(event,
                        dragX,
                        dragY,
                        OptionalInt.empty(),
                        itemHeldByCursor)) {
                    return EventResult.INTERRUPT;
                }
            }
        }

        SlotWidget slotWidget = screen.getHoveredSlot();
        Slot slot = slotWidget != null ? slotWidget.slot() : null;
        if (slot != null && slot.hasItem()) {
            for (ItemSlotMouseAction mouseAction : getItemSlotMouseActions(screen)) {
                if (mouseAction.matches(slot) && mouseAction instanceof CustomItemSlotMouseAction customMouseAction
                        && customMouseAction.onMouseDragged(event,
                        dragX,
                        dragY,
                        OptionalInt.of(slot.index),
                        slot.getItem())) {
                    return EventResult.INTERRUPT;
                }
            }
        }

        return EventResult.PASS;
    }

    public static EventResult onBeforeMouseScroll(AbstractContainerScreen<?> screen, double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        // The hovered slot case for this event is already handled by vanilla.
        ItemStack itemHeldByCursor = screen.getMenu().getCarried();
        if (!itemHeldByCursor.isEmpty()) {
            for (ItemSlotMouseAction mouseAction : getItemSlotMouseActions(screen)) {
                if (mouseAction instanceof CustomItemSlotMouseAction customMouseAction && customMouseAction.matches(
                        itemHeldByCursor)) {
                    customMouseAction.onMouseScrolled(horizontalAmount,
                            verticalAmount,
                            OptionalInt.empty(),
                            itemHeldByCursor);
                    return EventResult.INTERRUPT;
                }
            }
        }

        return EventResult.PASS;
    }

    public static EventResult onBeforeKeyPress(AbstractContainerScreen<?> screen, KeyEvent keyEvent) {
        ItemStack itemHeldByCursor = screen.getMenu().getCarried();
        if (!itemHeldByCursor.isEmpty()) {
            for (ItemSlotMouseAction mouseAction : getItemSlotMouseActions(screen)) {
                if (mouseAction instanceof CustomItemSlotMouseAction customMouseAction && customMouseAction.matches(
                        itemHeldByCursor) && customMouseAction.onBeforeKeyPressed(keyEvent,
                        OptionalInt.empty(),
                        itemHeldByCursor)) {
                    return EventResult.INTERRUPT;
                }
            }
        }

        SlotWidget slotWidget = screen.getSlotWidgetToMove();
        Slot slot = slotWidget != null ? slotWidget.slot() : null;
        if (slot != null && slot.hasItem()) {
            for (ItemSlotMouseAction mouseAction : getItemSlotMouseActions(screen)) {
                if (mouseAction.matches(slot) && mouseAction instanceof CustomItemSlotMouseAction customMouseAction
                        && customMouseAction.onBeforeKeyPressed(keyEvent, OptionalInt.of(slot.index), slot.getItem())) {
                    return EventResult.INTERRUPT;
                }
            }
        }

        return EventResult.PASS;
    }

    public static void onAfterKeyPress(AbstractContainerScreen<?> screen, KeyEvent keyEvent) {
        // The item held by the cursor is never a slot widget.
        SlotWidget slotWidget = screen.getSlotWidgetToMove();
        Slot slot = slotWidget != null ? slotWidget.slot() : null;
        if (slot != null && slot.hasItem()) {
            for (ItemSlotMouseAction mouseAction : getItemSlotMouseActions(screen)) {
                if (mouseAction.matches(slot) && mouseAction instanceof CustomItemSlotMouseAction customMouseAction) {
                    customMouseAction.onAfterKeyPressed(keyEvent, OptionalInt.of(slot.index), slot.getItem());
                }
            }
        }
    }

    public static List<ItemSlotMouseAction> getItemSlotMouseActions(AbstractContainerScreen<?> screen) {
        return ((ItemStorageScreen) screen).iteminteractions$getItemSlotMouseActions().getAll();
    }
}

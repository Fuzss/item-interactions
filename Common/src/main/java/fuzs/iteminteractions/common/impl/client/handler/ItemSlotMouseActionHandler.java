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
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.OptionalInt;

public class ItemSlotMouseActionHandler {

    public static void onAfterBackground(AbstractContainerScreen<?> screen, GuiGraphicsExtractor guiGraphics) {
        for (ItemSlotMouseAction itemMouseAction : getItemSlotMouseActions(screen)) {
            if (itemMouseAction instanceof CustomItemSlotMouseAction customMouseAction) {
                customMouseAction.onExtractBackground(guiGraphics,
                        guiGraphics.mouseX(),
                        guiGraphics.mouseY(),
                        guiGraphics.partialTicks());
            }
        }
    }

    public static void onAfterForeground(AbstractContainerScreen<?> screen, GuiGraphicsExtractor guiGraphics) {
        for (ItemSlotMouseAction itemMouseAction : getItemSlotMouseActions(screen)) {
            if (itemMouseAction instanceof CustomItemSlotMouseAction customMouseAction) {
                customMouseAction.onExtractForeground(guiGraphics,
                        guiGraphics.mouseX(),
                        guiGraphics.mouseY(),
                        guiGraphics.partialTicks());
            }
        }
    }

    public static EventResult onBeforeMouseClicked(AbstractContainerScreen<?> screen, MouseButtonEvent event) {
        ItemStack itemHeldByCursor = screen.getMenu().getCarried();
        if (!itemHeldByCursor.isEmpty()) {
            for (ItemSlotMouseAction itemMouseAction : getItemSlotMouseActions(screen)) {
                if (itemMouseAction instanceof CustomItemSlotMouseAction customMouseAction && customMouseAction.matches(
                        itemHeldByCursor) && customMouseAction.onMouseClicked(event,
                        OptionalInt.empty(),
                        itemHeldByCursor)) {
                    return EventResult.INTERRUPT;
                }
            }
        }

        Slot hoveredSlot = getHoveredSlot(screen);
        if (hoveredSlot != null && hoveredSlot.hasItem()) {
            for (ItemSlotMouseAction itemMouseAction : getItemSlotMouseActions(screen)) {
                if (itemMouseAction.matches(hoveredSlot)
                        && itemMouseAction instanceof CustomItemSlotMouseAction customMouseAction
                        && customMouseAction.onMouseClicked(event,
                        OptionalInt.of(hoveredSlot.index),
                        hoveredSlot.getItem())) {
                    return EventResult.INTERRUPT;
                }
            }
        }

        return EventResult.PASS;
    }

    public static EventResult onBeforeMouseRelease(AbstractContainerScreen<?> screen, MouseButtonEvent event) {
        ItemStack itemHeldByCursor = screen.getMenu().getCarried();
        if (!itemHeldByCursor.isEmpty()) {
            for (ItemSlotMouseAction itemMouseAction : getItemSlotMouseActions(screen)) {
                if (itemMouseAction instanceof CustomItemSlotMouseAction customMouseAction && customMouseAction.matches(
                        itemHeldByCursor) && customMouseAction.onMouseReleased(event,
                        OptionalInt.empty(),
                        itemHeldByCursor)) {
                    return EventResult.INTERRUPT;
                }
            }
        }

        Slot hoveredSlot = getHoveredSlot(screen);
        if (hoveredSlot != null && hoveredSlot.hasItem()) {
            for (ItemSlotMouseAction itemMouseAction : getItemSlotMouseActions(screen)) {
                if (itemMouseAction.matches(hoveredSlot)
                        && itemMouseAction instanceof CustomItemSlotMouseAction customMouseAction
                        && customMouseAction.onMouseReleased(event,
                        OptionalInt.of(hoveredSlot.index),
                        hoveredSlot.getItem())) {
                    return EventResult.INTERRUPT;
                }
            }
        }

        return EventResult.PASS;
    }

    public static EventResult onBeforeMouseDragged(AbstractContainerScreen<?> screen, MouseButtonEvent event, double dragX, double dragY) {
        ItemStack itemHeldByCursor = screen.getMenu().getCarried();
        if (!itemHeldByCursor.isEmpty()) {
            for (ItemSlotMouseAction itemMouseAction : getItemSlotMouseActions(screen)) {
                if (itemMouseAction instanceof CustomItemSlotMouseAction customMouseAction && customMouseAction.matches(
                        itemHeldByCursor) && customMouseAction.onMouseDragged(event,
                        dragX,
                        dragY,
                        OptionalInt.empty(),
                        itemHeldByCursor)) {
                    return EventResult.INTERRUPT;
                }
            }
        }

        Slot hoveredSlot = getHoveredSlot(screen);
        if (hoveredSlot != null && hoveredSlot.hasItem()) {
            for (ItemSlotMouseAction itemMouseAction : getItemSlotMouseActions(screen)) {
                if (itemMouseAction.matches(hoveredSlot)
                        && itemMouseAction instanceof CustomItemSlotMouseAction customMouseAction
                        && customMouseAction.onMouseDragged(event,
                        dragX,
                        dragY,
                        OptionalInt.of(hoveredSlot.index),
                        hoveredSlot.getItem())) {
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
            for (ItemSlotMouseAction itemMouseAction : getItemSlotMouseActions(screen)) {
                if (itemMouseAction instanceof CustomItemSlotMouseAction customMouseAction && customMouseAction.matches(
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
            for (ItemSlotMouseAction itemMouseAction : getItemSlotMouseActions(screen)) {
                if (itemMouseAction instanceof CustomItemSlotMouseAction customMouseAction && customMouseAction.matches(
                        itemHeldByCursor) && customMouseAction.onKeyPressed(keyEvent,
                        OptionalInt.empty(),
                        itemHeldByCursor)) {
                    return EventResult.INTERRUPT;
                }
            }
        }

        Slot hoveredSlot = getHoveredSlot(screen);
        if (hoveredSlot != null && hoveredSlot.hasItem()) {
            for (ItemSlotMouseAction itemMouseAction : getItemSlotMouseActions(screen)) {
                if (itemMouseAction.matches(hoveredSlot)
                        && itemMouseAction instanceof CustomItemSlotMouseAction customMouseAction
                        && customMouseAction.onKeyPressed(keyEvent,
                        OptionalInt.of(hoveredSlot.index),
                        hoveredSlot.getItem())) {
                    return EventResult.INTERRUPT;
                }
            }
        }

        return EventResult.PASS;
    }

    public static List<ItemSlotMouseAction> getItemSlotMouseActions(AbstractContainerScreen<?> screen) {
        return ((ItemStorageScreen) screen).iteminteractions$getItemSlotMouseActions().getAll();
    }

    private static @Nullable Slot getHoveredSlot(AbstractContainerScreen<?> screen) {
        SlotWidget hoveredSlot = screen.getHoveredSlot();
        return hoveredSlot != null ? hoveredSlot.slot() : null;
    }
}

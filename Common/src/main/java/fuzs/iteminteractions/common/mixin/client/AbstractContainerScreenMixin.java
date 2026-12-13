package fuzs.iteminteractions.common.mixin.client;

import fuzs.iteminteractions.common.impl.client.gui.ItemSlotMouseActions;
import fuzs.iteminteractions.common.impl.client.gui.ItemStorageMouseActions;
import fuzs.iteminteractions.common.impl.client.gui.ItemStorageScreen;
import net.minecraft.client.gui.BundleMouseActions;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(AbstractContainerScreen.class)
abstract class AbstractContainerScreenMixin extends Screen implements ItemStorageScreen {
    @Unique
    private ItemSlotMouseActions iteminteractions$mouseActions;

    protected AbstractContainerScreenMixin(Component title) {
        super(title);
    }

    @Override
    public ItemSlotMouseActions iteminteractions$getItemSlotMouseActions() {
        return this.iteminteractions$mouseActions;
    }

    @Inject(method = "setSlotWidgets", at = @At("TAIL"))
    private void setSlotWidgets$0(List<SlotWidget> widgets, CallbackInfo callback) {
        if (this.iteminteractions$mouseActions == null) {
            this.iteminteractions$mouseActions = new ItemSlotMouseActions(List.of(new ItemStorageMouseActions((AbstractContainerScreen<?>) (Object) this),
                    new BundleMouseActions(this.minecraft)));
        }

        for (SlotWidget slotWidget : widgets) {
            slotWidget.itemSlotMouseAction = this.iteminteractions$mouseActions;
        }
    }
}

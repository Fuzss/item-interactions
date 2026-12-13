package fuzs.iteminteractions.common.mixin.client;

import fuzs.iteminteractions.common.impl.client.helper.ItemDecorationsHelper;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SlotWidget.class)
abstract class SlotWidgetMixin extends AbstractWidget {
    @Shadow
    @Final
    private Slot slot;

    public SlotWidgetMixin(int x, int y, int width, int height, Component message) {
        super(x, y, width, height, message);
    }

    @Inject(method = "extractWidgetRenderState",
            at = @At(value = "INVOKE",
                     target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;itemDecorations(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;IILjava/lang/String;)V"))
    protected void extractWidgetRenderState$beforeItemDecorations(GuiGraphicsExtractor graphics, CallbackInfo callback) {
        ItemDecorationsHelper.setSlotBeingRendered(this.slot);
    }

    @Inject(method = "extractWidgetRenderState",
            at = @At(value = "INVOKE",
                     target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;itemDecorations(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;IILjava/lang/String;)V",
                     shift = At.Shift.AFTER))
    protected void afterItemDecorations(GuiGraphicsExtractor graphics, CallbackInfo callback) {
        ItemDecorationsHelper.setSlotBeingRendered(null);
    }
}

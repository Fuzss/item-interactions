package fuzs.iteminteractions.common.impl.client;

import fuzs.iteminteractions.common.api.v2.client.gui.screens.inventory.tooltip.ClientBundleContentsTooltip;
import fuzs.iteminteractions.common.api.v2.client.gui.screens.inventory.tooltip.ClientItemContentsTooltip;
import fuzs.iteminteractions.common.api.v2.world.inventory.tooltip.BundleContentsTooltip;
import fuzs.iteminteractions.common.api.v2.world.inventory.tooltip.ItemContentsTooltip;
import fuzs.iteminteractions.common.impl.client.gui.ItemStorageMouseActions;
import fuzs.iteminteractions.common.impl.client.gui.screens.inventory.tooltip.DynamicClientTooltipComponent;
import fuzs.iteminteractions.common.impl.client.handler.ClientEventHandler;
import fuzs.iteminteractions.common.impl.client.handler.ItemSlotMouseActionHandler;
import fuzs.iteminteractions.common.impl.config.ItemHeldByCursorTooltip;
import fuzs.iteminteractions.common.impl.config.ItemStorageTooltip;
import fuzs.puzzleslib.common.api.client.core.v1.ClientModConstructor;
import fuzs.puzzleslib.common.api.client.core.v1.context.ClientTooltipComponentsContext;
import fuzs.puzzleslib.common.api.client.core.v1.context.KeyMappingsContext;
import fuzs.puzzleslib.common.api.client.event.v1.entity.player.ClientPlayerNetworkEvents;
import fuzs.puzzleslib.common.api.client.event.v1.gui.ItemTooltipCallback;
import fuzs.puzzleslib.common.api.client.event.v1.gui.ScreenEvents;
import fuzs.puzzleslib.common.api.client.event.v1.gui.ScreenKeyboardEvents;
import fuzs.puzzleslib.common.api.client.event.v1.gui.ScreenMouseEvents;
import fuzs.puzzleslib.common.api.client.key.v1.KeyActivationContext;
import fuzs.puzzleslib.common.api.event.v1.core.EventPhase;
import fuzs.puzzleslib.common.api.event.v1.level.PlaySoundEvents;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;

public class ItemInteractionsClient implements ClientModConstructor {

    @Override
    public void onConstructMod() {
        registerEventHandlers();
    }

    private static void registerEventHandlers() {
        ScreenKeyboardEvents.beforeKeyPress(AbstractContainerScreen.class)
                .register(ItemHeldByCursorTooltip::onBeforeKeyPressed);
        ScreenKeyboardEvents.beforeKeyPress(AbstractContainerScreen.class)
                .register(ItemStorageTooltip::onBeforeKeyPressed);
        ScreenEvents.beforeInit(AbstractContainerScreen.class)
                .register(ClientEventHandler::onBeforeInit);
        ScreenEvents.afterBackground(AbstractContainerScreen.class)
                .register(ItemSlotMouseActionHandler::onAfterBackground);
        ScreenEvents.afterForeground(AbstractContainerScreen.class)
                .register(ItemSlotMouseActionHandler::onAfterForeground);
        ScreenMouseEvents.beforeMouseClick(AbstractContainerScreen.class)
                .register(EventPhase.BEFORE, ItemSlotMouseActionHandler::onBeforeMouseClicked);
        ScreenMouseEvents.beforeMouseRelease(AbstractContainerScreen.class)
                .register(EventPhase.BEFORE, ItemSlotMouseActionHandler::onBeforeMouseRelease);
        ScreenMouseEvents.beforeMouseDrag(AbstractContainerScreen.class)
                .register(EventPhase.BEFORE, ItemSlotMouseActionHandler::onBeforeMouseDragged);
        ScreenMouseEvents.beforeMouseScroll(AbstractContainerScreen.class)
                .register(ItemSlotMouseActionHandler::onBeforeMouseScroll);
        ScreenKeyboardEvents.beforeKeyPress(AbstractContainerScreen.class)
                .register(ItemSlotMouseActionHandler::onBeforeKeyPress);
        ScreenKeyboardEvents.afterKeyPress(AbstractContainerScreen.class)
                .register(ItemSlotMouseActionHandler::onAfterKeyPress);
        PlaySoundEvents.AT_ENTITY.register(ClientEventHandler::onPlaySoundAtEntity);
        ItemTooltipCallback.EVENT.register(ClientEventHandler::onItemTooltip);
        ClientPlayerNetworkEvents.LEAVE.register(ClientEventHandler::onPlayerLeave);
    }

    @Override
    public void onRegisterKeyMappings(KeyMappingsContext context) {
        context.registerKeyMapping(ItemStorageTooltip.KEY_MAPPING, KeyActivationContext.SCREEN);
        context.registerKeyMapping(ItemHeldByCursorTooltip.KEY_MAPPING, KeyActivationContext.SCREEN);
        context.registerKeyMapping(ItemStorageMouseActions.SCROLL_CONTENTS_UP_KEY_MAPPING, KeyActivationContext.SCREEN);
        context.registerKeyMapping(ItemStorageMouseActions.SCROLL_CONTENTS_DOWN_KEY_MAPPING, KeyActivationContext.SCREEN);
        context.registerKeyMapping(ItemStorageMouseActions.SCROLL_CONTENTS_LEFT_KEY_MAPPING, KeyActivationContext.SCREEN);
        context.registerKeyMapping(ItemStorageMouseActions.SCROLL_CONTENTS_RIGHT_KEY_MAPPING, KeyActivationContext.SCREEN);
        context.registerKeyMapping(ItemStorageMouseActions.PUSH_NESTED_ITEM_KEY_MAPPING, KeyActivationContext.SCREEN);
        context.registerKeyMapping(ItemStorageMouseActions.POP_NESTED_ITEM_KEY_MAPPING, KeyActivationContext.SCREEN);
    }

    @Override
    public void onRegisterClientTooltipComponents(ClientTooltipComponentsContext context) {
        context.registerClientTooltipComponent(ItemContentsTooltip.class,
                DynamicClientTooltipComponent.wrapFactory(ClientItemContentsTooltip::new));
        context.registerClientTooltipComponent(BundleContentsTooltip.class,
                DynamicClientTooltipComponent.wrapFactory(ClientBundleContentsTooltip::new));
    }
}

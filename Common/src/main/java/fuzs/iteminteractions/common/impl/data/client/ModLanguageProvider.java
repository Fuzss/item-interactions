package fuzs.iteminteractions.common.impl.data.client;

import fuzs.iteminteractions.common.api.v2.client.gui.screens.inventory.tooltip.SelectedItemPreviewProvider;
import fuzs.iteminteractions.common.impl.ItemInteractions;
import fuzs.iteminteractions.common.impl.client.core.KeyType;
import fuzs.iteminteractions.common.impl.client.gui.ItemStorageMouseActions;
import fuzs.iteminteractions.common.impl.client.gui.screens.inventory.tooltip.DynamicClientTooltipComponent;
import fuzs.iteminteractions.common.impl.config.ItemHeldByCursorTooltip;
import fuzs.iteminteractions.common.impl.config.ItemStorageTooltip;
import fuzs.puzzleslib.common.api.client.data.v3.language.AbstractLanguageProvider;
import fuzs.puzzleslib.common.api.data.v3.core.DataProviderContext;

public class ModLanguageProvider extends AbstractLanguageProvider {

    public ModLanguageProvider(DataProviderContext context) {
        super(context);
    }

    @Override
    public void addTranslations() {
        this.add(DynamicClientTooltipComponent.REVEAL_CONTENTS_TRANSLATION_KEY, "%s %s to reveal contents");
        this.add(SelectedItemPreviewProvider.ITEM_COUNT_KEY, "%s (%s)");
        this.add(KeyType.HOLD_COMPONENT, "Hold");
        this.add(KeyType.TOGGLE_COMPONENT, "Toggle");
        this.add(KeyType.SHIFT_COMPONENT, "Shift");
        this.add(KeyType.CONTROL_COMPONENT, "Control");
        this.add(KeyType.COMMAND_COMPONENT, "Command");
        this.add(KeyType.ALT_COMPONENT, "Alt");
        this.addKeyCategory(ItemInteractions.MOD_ID, ItemInteractions.MOD_NAME);
        this.add(ItemStorageTooltip.KEY_MAPPING, "Toggle Item Storage Tooltip");
        this.add(ItemHeldByCursorTooltip.KEY_MAPPING, "Toggle Item Held By Cursor Tooltip");
        this.add(ItemStorageMouseActions.SCROLL_CONTENTS_UP_KEY_MAPPING, "Scroll Contents Up");
        this.add(ItemStorageMouseActions.SCROLL_CONTENTS_DOWN_KEY_MAPPING, "Scroll Contents Down");
        this.add(ItemStorageMouseActions.SCROLL_CONTENTS_LEFT_KEY_MAPPING, "Scroll Contents Left");
        this.add(ItemStorageMouseActions.SCROLL_CONTENTS_RIGHT_KEY_MAPPING, "Scroll Contents Right");
        this.add(ItemStorageMouseActions.PUSH_NESTED_ITEM_KEY_MAPPING, "Open Nested Item Contents");
        this.add(ItemStorageMouseActions.POP_NESTED_ITEM_KEY_MAPPING, "Return to Previous Contents");
    }
}

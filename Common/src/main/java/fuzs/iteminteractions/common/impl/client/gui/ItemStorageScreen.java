package fuzs.iteminteractions.common.impl.client.gui;

import net.minecraft.client.gui.ItemSlotMouseAction;

import java.util.List;

public interface ItemStorageScreen {
    List<ItemSlotMouseAction> iteminteractions$getMouseActions();

    void iteminteractions$initMouseActions();
}

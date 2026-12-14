package fuzs.iteminteractions.common.impl.config;

import fuzs.iteminteractions.common.impl.ItemInteractions;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.Slot;

public enum SlotHighlight {
    SELECTION(HighlightExtractor.of(), HighlightExtractor.of(ItemInteractions.id("container/slot_selection"))),
    HIGHLIGHT(HighlightExtractor.of(SlotWidget.SLOT_HIGHLIGHT_BACK_SPRITE),
            HighlightExtractor.of(SlotWidget.SLOT_HIGHLIGHT_FRONT_SPRITE)),
    SOLID(HighlightExtractor.of(ItemInteractions.id("container/slot_highlight_back")),
            HighlightExtractor.of(ItemInteractions.id("container/slot_highlight_front")));

    private final HighlightExtractor backgroundExtractor;
    private final HighlightExtractor foregroundExtractor;

    SlotHighlight(HighlightExtractor backgroundExtractor, HighlightExtractor foregroundExtractor) {
        this.backgroundExtractor = backgroundExtractor;
        this.foregroundExtractor = foregroundExtractor;
    }

    public HighlightExtractor getBackgroundExtractor() {
        return this.backgroundExtractor;
    }

    public HighlightExtractor getForegroundExtractor() {
        return this.foregroundExtractor;
    }

    @FunctionalInterface
    public interface HighlightExtractor {
        void extractRenderState(GuiGraphicsExtractor graphics, int posX, int posY);

        default void extractRenderState(GuiGraphicsExtractor graphics, Slot slot) {
            this.extractRenderState(graphics, slot.x - 1, slot.y - 1);
        }

        static HighlightExtractor of() {
            return (GuiGraphicsExtractor graphics, int posX, int posY) -> {
                // NO-OP
            };
        }

        static HighlightExtractor of(Identifier highlightSprite) {
            return (GuiGraphicsExtractor graphics, int posX, int posY) -> {
                graphics.blitSprite(GuiPipeline.TEXTURED, highlightSprite, posX - 3, posY - 3, 24, 24);
            };
        }
    }
}

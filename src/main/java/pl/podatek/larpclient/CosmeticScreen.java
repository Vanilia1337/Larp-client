package pl.podatek.larpclient;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.network.chat.Component;

public class CosmeticScreen extends Screen {

    public CosmeticScreen() {
        super(Component.literal("Kosmetyki"));
    }

    @Override
    protected void init() {
        int x = this.width / 2 - 100;
        int y = this.height / 2 - 35;

        this.addRenderableWidget(Button.builder(
                Component.literal("HATS: WYLACZONE"),
                button -> button.setMessage(
                        Component.literal("HATS: WLACZONE")
                )
        ).bounds(x, y, 200, 20).build());

        this.addRenderableWidget(Button.builder(
                Component.literal("WINGS: WYLACZONE"),
                button -> button.setMessage(
                        Component.literal("WINGS: WLACZONE")
                )
        ).bounds(x, y + 28, 200, 20).build());

        this.addRenderableWidget(Button.builder(
                Component.literal("CAPES: WYLACZONE"),
                button -> button.setMessage(
                        Component.literal("CAPES: WLACZONE")
                )
        ).bounds(x, y + 56, 200, 20).build());

        this.addRenderableWidget(Button.builder(
                Component.literal("WROC"),
                button -> this.minecraft.setScreen(new LarpScreen())
        ).bounds(x, y + 88, 200, 20).build());
    }

    @Override
    public void extractRenderState(
            GuiGraphicsExtractor graphics,
            int mouseX,
            int mouseY,
            float delta
    ) {
        super.extractRenderState(graphics, mouseX, mouseY, delta);

        graphics.fill(0, 0, this.width, this.height, 0xE5101018);

        graphics.text(
                this.font,
                "KOSMETYKI",
                this.width / 2 - 35,
                this.height / 2 - 85,
                0xFFB56CFF,
                true
        );
    }
}

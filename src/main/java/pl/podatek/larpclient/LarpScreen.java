package pl.podatek.larpclient;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.network.chat.Component;

public class LarpScreen extends Screen {

    public LarpScreen() {
        super(Component.literal("Larp Client"));
    }

    @Override
    protected void init() {
        int x = this.width / 2 - 100;
        int y = this.height / 2 - 30;

        this.addRenderableWidget(Button.builder(
                Component.literal("KOSMETYKI"),
                button -> this.minecraft.setScreen(
                        new CosmeticScreen()
                )
        ).bounds(x, y, 200, 20).build());

        this.addRenderableWidget(Button.builder(
                Component.literal("ZAMKNIJ MENU"),
                button -> this.minecraft.setScreen(null)
        ).bounds(x, y + 28, 200, 20).build());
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
                "LARP CLIENT",
                this.width / 2 - 45,
                this.height / 2 - 85,
                0xFFB56CFF,
                true
        );

        graphics.text(
                this.font,
                "by Podatek___",
                this.width / 2 - 38,
                this.height / 2 - 68,
                0xFFFF5555,
                true
        );
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return true;
    }
}

package com.zaitlh.client.ui.hud.components;
import com.zaitlh.client.ui.hud.HUDComponent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
public class FPSCounter extends HUDComponent {
    public FPSCounter() { this.x = 4; this.y = 16; }
    @Override
    public void render(float tickDelta) {
        MinecraftClient mc = MinecraftClient.getInstance();
        int fps = mc.getCurrentFps();
        mc.getBufferBuilder().drawText(mc.textRenderer, Text.literal(fps + " FPS").formatted(Formatting.GREEN), (int)x, (int)y, 0xFFFFFF, true);
    }
}

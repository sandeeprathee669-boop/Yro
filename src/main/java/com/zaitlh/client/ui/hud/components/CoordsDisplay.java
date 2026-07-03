package com.zaitlh.client.ui.hud.components;
import com.zaitlh.client.ui.hud.HUDComponent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
public class CoordsDisplay extends HUDComponent {
    public CoordsDisplay() { this.x = 4; this.y = 28; }
    @Override
    public void render(float tickDelta) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player != null) {
            String coords = String.format("XYZ: %.1f / %.1f / %.1f", mc.player.getX(), mc.player.getY(), mc.player.getZ());
            mc.getBufferBuilder().drawText(mc.textRenderer, Text.literal(coords).formatted(Formatting.YELLOW), (int)x, (int)y, 0xFFFFFF, true);
        }
    }
}

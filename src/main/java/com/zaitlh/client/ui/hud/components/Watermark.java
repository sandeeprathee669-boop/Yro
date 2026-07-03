package com.zaitlh.client.ui.hud.components;
import com.zaitlh.client.ZaitlhClient;
import com.zaitlh.client.ui.hud.HUDComponent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
public class Watermark extends HUDComponent {
    public Watermark() { this.x = 4; this.y = 4; }
    @Override
    public void render(float tickDelta) {
        MinecraftClient mc = MinecraftClient.getInstance();
        TextRenderer tr = mc.textRenderer;
        DrawContext ctx = mc.getBufferBuilder();
        String text = ZaitlhClient.MOD_NAME + " v" + ZaitlhClient.VERSION;
        int w = tr.getWidth(text);
        ctx.fill((int)x - 2, (int)y - 2, (int)x + w + 2, (int)y + 10, 0x80000000);
        ctx.drawText(tr, Text.literal(text).formatted(Formatting.AQUA, Formatting.BOLD), (int)x, (int)y, 0xFFFFFF, true);
    }
}

package com.zaitlh.client.ui.hud.components;
import com.zaitlh.client.ui.hud.HUDComponent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
public class PingDisplay extends HUDComponent {
    public PingDisplay() { this.x = 4; this.y = 40; }
    @Override
    public void render(float tickDelta) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player != null && mc.getNetworkHandler() != null && mc.player.networkHandler.getPlayerListEntry(mc.player.getUuid()) != null) {
            int ping = mc.player.networkHandler.getPlayerListEntry(mc.player.getUuid()).getLatency();
            String p = ping + "ms";
            Formatting c = ping < 50 ? Formatting.GREEN : ping < 100 ? Formatting.YELLOW : Formatting.RED;
            mc.getBufferBuilder().drawText(mc.textRenderer, Text.literal(p).formatted(c), (int)x, (int)y, 0xFFFFFF, true);
        }
    }
}

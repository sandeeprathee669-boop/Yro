package com.zaitlh.client.ui.hud.components;
import com.zaitlh.client.ZaitlhClient;
import com.zaitlh.client.module.Module;
import com.zaitlh.client.ui.hud.HUDComponent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;
import java.util.ArrayList;
import java.util.List;
public class ModuleList extends HUDComponent {
    public ModuleList() { this.x = 200; this.y = 4; }
    @Override
    public void render(float tickDelta) {
        MinecraftClient mc = MinecraftClient.getInstance();
        List<Module> active = new ArrayList<>();
        for (Module m : ZaitlhClient.getInstance().getModuleManager().getModules()) {
            if (m.isEnabled()) active.add(m);
        }
        float yy = y;
        for (Module m : active) {
            String name = m.getName();
            int w = mc.textRenderer.getWidth(name);
            mc.getBufferBuilder().fill((int)(x + w - 2), (int)yy - 1, (int)x + w + 2, (int)yy + 9, 0x60000000);
            mc.getBufferBuilder().drawText(mc.textRenderer, Text.literal(name).formatted(Formatting.WHITE), (int)x, (int)yy, m.getCategory().getColor(), true);
            yy += 12;
        }
    }
}

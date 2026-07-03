package com.zaitlh.client.ui.clickgui;
import com.zaitlh.client.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
public class ClickGUIButton extends ButtonWidget {
    private final Module module;
    public ClickGUIButton(int x, int y, int w, int h, Module module) {
        super(x, y, w, h, Text.literal(module.getName()), btn -> module.toggle());
        this.module = module;
    }
    @Override
    protected void renderWidget(DrawContext context, int mouseX, int mouseY, float delta) {
        int color = module.isEnabled() ? 0xCC00CC00 : 0xCC333333;
        context.fill(getX(), getY(), getX() + getWidth(), getY() + getHeight(), color);
        context.drawCenteredTextWithShadow(MinecraftClient.getInstance().textRenderer, getMessage(), getX() + getWidth() / 2, getY() + (getHeight() - 8) / 2, module.isEnabled() ? 0xFFFFFF : 0xAAAAAA);
    }
    public Module getModule() { return module; }
}

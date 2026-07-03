package com.zaitlh.client.ui.hud;
import com.zaitlh.client.ui.hud.components.*;
import java.util.ArrayList;
import java.util.List;
public class HUDManager {
    private final List<HUDComponent> components = new ArrayList<>();
    public HUDManager() {
        components.add(new Watermark());
        components.add(new FPSCounter());
        components.add(new CoordsDisplay());
        components.add(new ModuleList());
        components.add(new PingDisplay());
    }
    public void render(float tickDelta) {
        for (HUDComponent c : components) {
            if (c.isVisible()) c.render(tickDelta);
        }
    }
    public List<HUDComponent> getComponents() { return components; }
}

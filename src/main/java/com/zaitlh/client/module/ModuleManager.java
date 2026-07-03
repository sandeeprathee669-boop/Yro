package com.zaitlh.client.module;
import com.zaitlh.client.module.modules.*;
import java.util.ArrayList;
import java.util.List;
public class ModuleManager {
    private final List<Module> modules = new ArrayList<>();
    public ModuleManager() {
        modules.add(new Fullbright());
        modules.add(new ToggleSprint());
        modules.add(new FPSBoost());
        modules.add(new Xray());
        modules.add(new NoFall());
        modules.add(new CoordHUD());
    }
    public void onTick() { for (Module m : modules) m.onTick(); }
    public void onRender(float d) { for (Module m : modules) if (m.isEnabled()) m.onRender(d); }
    public List<Module> getModules() { return modules; }
    public List<Module> getModulesByCategory(Category c) {
        List<Module> r = new ArrayList<>();
        for (Module m : modules) if (m.getCategory() == c) r.add(m);
        return r;
    }
}

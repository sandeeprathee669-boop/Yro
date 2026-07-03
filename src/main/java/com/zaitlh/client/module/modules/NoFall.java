package com.zaitlh.client.module.modules;
import com.zaitlh.client.module.Category;
import com.zaitlh.client.module.Module;
public class NoFall extends Module {
    public NoFall() { super("NoFall", "No fall damage", Category.COMBAT, 0); }
    public void onTick() {
        if (mc().player != null) mc().player.fallDistance = 0;
    }
}

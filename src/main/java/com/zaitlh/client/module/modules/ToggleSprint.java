package com.zaitlh.client.module.modules;
import com.zaitlh.client.module.Category;
import com.zaitlh.client.module.Module;
public class ToggleSprint extends Module {
    public ToggleSprint() { super("ToggleSprint", "Always sprint", Category.MOVEMENT, 0); }
    public void onTick() { if (mc().player != null && !mc().player.isSneaking()) mc().player.setSprinting(true); }
}

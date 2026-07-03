package com.zaitlh.client.module.modules;
import com.zaitlh.client.module.Category;
import com.zaitlh.client.module.Module;
public class Fullbright extends Module {
    private float prev;
    public Fullbright() { super("Fullbright", "Max brightness", Category.RENDER, 0); }
    protected void onEnable() { if (mc().options != null) { prev = mc().options.getGamma().getValue(); mc().options.getGamma().setValue(1000f); } }
    protected void onDisable() { if (mc().options != null) mc().options.getGamma().setValue(prev); }
}

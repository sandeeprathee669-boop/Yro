package com.zaitlh.client.module.modules;
import com.zaitlh.client.module.Category;
import com.zaitlh.client.module.Module;
public class Xray extends Module {
    public Xray() { super("Xray", "See through blocks", Category.RENDER, 0); }
    protected void onEnable() { if (mc().worldRenderer != null) mc().worldRenderer.reload(); }
    protected void onDisable() { if (mc().worldRenderer != null) mc().worldRenderer.reload(); }
}

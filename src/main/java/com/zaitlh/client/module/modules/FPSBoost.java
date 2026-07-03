package com.zaitlh.client.module.modules;
import com.zaitlh.client.ZaitlhClient;
import com.zaitlh.client.module.Category;
import com.zaitlh.client.module.Module;
import net.minecraft.client.option.ParticlesMode;
public class FPSBoost extends Module {
    public FPSBoost() { super("FPSBoost", "Optimize for FPS", Category.RENDER, 0); }
    protected void onEnable() {
        if (mc().options != null) {
            mc().options.getParticles().setValue(ParticlesMode.MINIMAL);
            mc().options.getEntityShadows().setValue(false);
        }
        ZaitlhClient.getInstance().getRenderOptimizer().setAggressiveCulling(true);
    }
}

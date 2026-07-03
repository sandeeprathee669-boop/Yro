package com.zaitlh.client.render;
public class RenderOptimizer {
    private boolean aggressiveCulling = false;
    private int renderDistance = 8;
    public void setAggressiveCulling(boolean v) { this.aggressiveCulling = v; }
    public boolean isAggressiveCulling() { return aggressiveCulling; }
    public void setRenderDistance(int d) { this.renderDistance = d; }
    public int getRenderDistance() { return renderDistance; }
}

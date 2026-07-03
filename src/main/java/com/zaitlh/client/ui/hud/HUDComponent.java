package com.zaitlh.client.ui.hud;
public abstract class HUDComponent {
    protected float x, y;
    protected boolean visible = true;
    public abstract void render(float tickDelta);
    public float getX() { return x; }
    public float getY() { return y; }
    public void setX(float x) { this.x = x; }
    public void setY(float y) { this.y = y; }
    public boolean isVisible() { return visible; }
    public void setVisible(boolean v) { visible = v; }
}

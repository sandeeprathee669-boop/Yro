package com.zaitlh.client.module;
import com.zaitlh.client.ZaitlhClient;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Formatting;
public abstract class Module {
    private final String name;
    private final String description;
    private final Category category;
    private boolean enabled;
    private int key;
    public Module(String name, String description, Category category, int defaultKey) {
        this.name = name; this.description = description; this.category = category; this.key = defaultKey;
    }
    public void toggle() {
        enabled = !enabled;
        if (enabled) onEnable(); else onDisable();
        ZaitlhClient.log(name + ": " + (enabled ? "\u00a7aON" : "\u00a7cOFF"));
    }
    protected void onEnable() {}
    protected void onDisable() {}
    public void onTick() {}
    public void onRender(float tickDelta) {}
    public String getName() { return name; }
    public String getDescription() { return description; }
    public Category getCategory() { return category; }
    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean e) { this.enabled = e; }
    public int getKey() { return key; }
    public void setKey(int k) { this.key = k; }
    protected MinecraftClient mc() { return MinecraftClient.getInstance(); }
}

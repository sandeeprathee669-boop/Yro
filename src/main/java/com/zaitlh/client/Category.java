package com.zaitlh.client.module;
public enum Category {
    COMBAT("Combat", 0xFFFF5555),
    MOVEMENT("Movement", 0xFF55FF55),
    RENDER("Render", 0xFF5555FF),
    PLAYER("Player", 0xFFFFFF55),
    HUD("HUD", 0xFFFF55FF),
    MISC("Misc", 0xFF55FFFF);
    private final String name;
    private final int color;
    Category(String name, int color) { this.name = name; this.color = color; }
    public String getName() { return name; }
    public int getColor() { return color; }
}

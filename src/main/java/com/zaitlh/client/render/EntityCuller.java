package com.zaitlh.client.render;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Box;
public class EntityCuller {
    private static final double CULL_DISTANCE = 64.0;
    public static boolean shouldRender(Entity entity) {
        if (MinecraftClient.getInstance().player == null) return true;
        if (MinecraftClient.getInstance().player == entity) return true;
        double dist = MinecraftClient.getInstance().player.squaredDistanceTo(entity);
        return dist < CULL_DISTANCE * CULL_DISTANCE;
    }
}

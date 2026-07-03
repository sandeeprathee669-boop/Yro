package com.zaitlh.client;
import com.zaitlh.client.module.ModuleManager;
import com.zaitlh.client.render.RenderOptimizer;
import com.zaitlh.client.render.ShaderManager;
import com.zaitlh.client.ui.clickgui.ClickGUIScreen;
import com.zaitlh.client.ui.hud.HUDManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
public class ZaitlhClient implements ClientModInitializer {
    public static final String MOD_NAME = "Zaitlh Reborn";
    public static final String VERSION = "1.0.0";
    private static ZaitlhClient INSTANCE;
    private ModuleManager moduleManager;
    private HUDManager hudManager;
    private ShaderManager shaderManager;
    private RenderOptimizer renderOptimizer;
    private KeyBinding clickGuiKey;
    @Override
    public void onInitializeClient() {
        INSTANCE = this;
        moduleManager = new ModuleManager();
        hudManager = new HUDManager();
        shaderManager = new ShaderManager();
        renderOptimizer = new RenderOptimizer();
        clickGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.zaitlhclient.clickgui", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, "category.zaitlhclient"));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (clickGuiKey.wasPressed()) {
                if (client.currentScreen instanceof ClickGUIScreen) client.setScreen(null);
                else client.setScreen(new ClickGUIScreen());
            }
            moduleManager.onTick();
        });
        System.out.println("[Zaitlh] Client v" + VERSION + " loaded!");
    }
    public static void log(String msg) {
        if (MinecraftClient.getInstance().player != null)
            MinecraftClient.getInstance().player.sendMessage(Text.literal("[" + MOD_NAME + "] " + msg), false);
    }
    public static ZaitlhClient getInstance() { return INSTANCE; }
    public ModuleManager getModuleManager() { return moduleManager; }
    public HUDManager getHudManager() { return hudManager; }
    public ShaderManager getShaderManager() { return shaderManager; }
    public RenderOptimizer getRenderOptimizer() { return renderOptimizer; }
}

package com.zaitlh.client.render;
public class ShaderManager {
    private boolean shaderEnabled = false;
    public void toggleShader() { shaderEnabled = !shaderEnabled; }
    public boolean isShaderEnabled() { return shaderEnabled; }
}

package com.mcprovince.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import org.lwjgl.glfw.GLFW;

/** 快捷键。默认都不占用游戏常用键位。 */
public final class ProvinceKeys {

    // KeyMapping accepts a translation key here. Use the same key as both bundled language tables.
    public static final String CATEGORY = "key.category.mc-province.main";

    /** 打开编辑器。 */
    public static KeyMapping openEditor;
    /** 在世界地图界面上切换「显示区划 / 隐藏区划」。 */
    public static KeyMapping toggleProvinces;

    private ProvinceKeys() {
    }

    /** 由 {@code RegisterKeyMappingsEvent} 调用；不能自己往原版的按键表里塞。 */
    public static void register(RegisterKeyMappingsEvent event) {
        openEditor = new KeyMapping(
                "key.mc-province.open_editor", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_P, CATEGORY);
        toggleProvinces = new KeyMapping(
                "key.mc-province.toggle_provinces", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_R, CATEGORY);
        event.register(openEditor);
        event.register(toggleProvinces);
    }
}

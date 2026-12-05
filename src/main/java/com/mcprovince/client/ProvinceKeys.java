package com.mcprovince.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import org.lwjgl.glfw.GLFW;

/** 快捷键。默认都不占用游戏常用键位。 */
public final class ProvinceKeys {

    public static KeyMapping.Category CATEGORY;

    /** 打开编辑器。 */
    public static KeyMapping openEditor;
    /** 在世界地图界面上切换「显示区划 / 隐藏区划」。 */
    public static KeyMapping toggleProvinces;

    private ProvinceKeys() {
    }

    /** 由 {@code RegisterKeyMappingsEvent} 调用；不能更早，也不能更晚。 */
    public static void register(RegisterKeyMappingsEvent event) {
        // 分类只交给事件注册；再调一次原版的 Category.register 会重复入表直接抛异常。
        CATEGORY = new KeyMapping.Category(Identifier.fromNamespaceAndPath("mc-province", "main"));
        event.registerCategory(CATEGORY);
        openEditor = new KeyMapping(
                "key.mc-province.open_editor", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_P, CATEGORY);
        event.register(openEditor);
        toggleProvinces = new KeyMapping(
                "key.mc-province.toggle_provinces", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_R, CATEGORY);
        event.register(toggleProvinces);
    }
}

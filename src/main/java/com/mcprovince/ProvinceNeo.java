package com.mcprovince;

import com.mcprovince.client.ProvinceClient;
import com.mcprovince.client.ProvinceKeys;
import com.mcprovince.client.ProvinceMapHook;
import com.mcprovince.core.AdminLevels;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.common.NeoForge;

/**
 * NeoForge 入口，纯客户端模组。
 *
 * <p>构造发生在 mod loading 阶段，那时 {@code Minecraft} 还没构造出来，
 * {@code ClientTickEvents} 之类的客户端对象一个都不能碰。所以构造里只挂监听器，
 * 真正的初始化放到第一个 {@link ClientTickEvent.Post}。</p>
 */
@Mod(value = McProvince.MOD_ID, dist = Dist.CLIENT)
public final class ProvinceNeo {

    private static boolean started;

    public ProvinceNeo(IEventBus modEventBus) {
        // 按键只能在 mod 总线上注册，早了晚了都报「分类重复」或丢失。
        modEventBus.addListener(ProvinceKeys::register);
        NeoForge.EVENT_BUS.addListener(ProvinceNeo::onClientTick);
        NeoForge.EVENT_BUS.addListener(ProvinceMapHook::onScreenRender);
    }

    private static void onClientTick(ClientTickEvent.Post event) {
        if (!started) {
            started = true;
            // 玩家自己加的级别名要在任何界面能打开之前读进来。
            AdminLevels.load();
            ProvinceClient.init();
            if (ProvinceSelfTest.isEnabled()) {
                ProvinceSelfTest.run(McProvince.LOGGER);
            }
        }
        ProvinceClient.onEndTick(Minecraft.getInstance());
    }
}

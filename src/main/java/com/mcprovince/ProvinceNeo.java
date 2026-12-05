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
import net.neoforged.neoforge.client.event.ScreenEvent;
import net.neoforged.neoforge.common.NeoForge;

/**
 * NeoForge 入口（纯客户端）。
 *
 * <p>初始化推迟到第一个客户端 tick：NeoForge 的 {@code @Mod} 构造发生在
 * {@code Minecraft} 还没构造完的时候，那时 {@code options}、资源包、窗口都还不可用，
 * 而 Fabric 的 {@code ClientModInitializer} 是在构造末尾跑的。推迟一拍以后两边时序就一样了。</p>
 */
@Mod(value = McProvince.MOD_ID, dist = Dist.CLIENT)
public final class ProvinceNeo {

    private static boolean started;

    public ProvinceNeo(IEventBus modEventBus) {
        // 快捷键要走 mod bus 的注册事件（KeyMapping 必须在 Options 加载之后建）。
        modEventBus.addListener(ProvinceKeys::register);
        NeoForge.EVENT_BUS.addListener(ProvinceNeo::onClientTick);
        // 世界地图的叠层：全局监听 + 判类，不用 per-screen 注册。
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

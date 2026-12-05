package com.mcprovince.core;

import java.io.IOException;
import java.io.InputStream;
import net.neoforged.fml.ModList;
import net.neoforged.neoforgespi.language.IModFileInfo;
import net.neoforged.neoforgespi.locating.IModFile;

/**
 * 从「任意一个 mod 的 jar」里读资源。
 *
 * <p>Fabric 上所有 mod 共享一个类加载器，翻译模组把文件放进同名 assets 目录就能被
 * {@code ClassLoader.getResourceAsStream} 读到。NeoForge 给每个 mod 单独的类加载器，
 * 那条路只看得见本体的文件，所以翻译包要走 {@link ModList}：把每个 mod 文件的
 * {@code JarContents} 挨个问一遍。</p>
 */
public final class ModResources {

    private ModResources() {
    }

    /** {@code path} 以 / 开头（和 ClassLoader 的习惯一致），读不到返回 null。 */
    public static InputStream open(String path) {
        String relative = path.startsWith("/") ? path.substring(1) : path;
        InputStream own = ModResources.class.getResourceAsStream("/" + relative);
        if (own != null) {
            return own;
        }
        for (IModFileInfo info : modFiles()) {
            try {
                IModFile file = info.getFile();
                if (file != null && file.getContents().containsFile(relative)) {
                    return file.getContents().openFile(relative);
                }
            } catch (IOException | RuntimeException ignored) {
                // 某个 mod 的文件读不了不该拖累其它 mod。
            }
        }
        return null;
    }

    public static boolean exists(String path) {
        String relative = path.startsWith("/") ? path.substring(1) : path;
        if (ModResources.class.getResource("/" + relative) != null) {
            return true;
        }
        for (IModFileInfo info : modFiles()) {
            try {
                IModFile file = info.getFile();
                if (file != null && file.getContents().containsFile(relative)) {
                    return true;
                }
            } catch (RuntimeException ignored) {
                // 同上。
            }
        }
        return false;
    }

    private static java.util.List<IModFileInfo> modFiles() {
        try {
            return ModList.get().getModFiles();
        } catch (Throwable ignored) {
            // 自检 / 单元测试里没有 loader，按「没有别的 mod」处理。
            return java.util.List.of();
        }
    }
}

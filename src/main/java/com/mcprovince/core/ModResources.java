package com.mcprovince.core;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import net.neoforged.fml.ModList;
import net.neoforged.neoforgespi.language.IModFileInfo;
import net.neoforged.neoforgespi.locating.IModFile;

/**
 * 读模组 jar 里的资源。
 *
 * <p>NeoForge 给每个 mod 一个独立的类加载器，{@code Lang.class.getResourceAsStream} 只看得见
 * 本模组自己的 jar。翻译包是另一个 mod、另一个类加载器，所以这里要走 FML 的 mod 文件列表。</p>
 *
 * <p>1.21.1 的 fancymodloader 还是 4.x，没有 26.2 那套 {@code IModFile.getContents()} +
 * {@code JarContents.openFile}，只有 {@link IModFile#findResource(String...)}：它返回 jar 内
 * 的真实路径（JarFileSystem），再用 {@link Files} 打开。</p>
 */
public final class ModResources {

    private ModResources() {
    }

    /** 按 jar 内相对路径打开一个流；找不到返回 null。 */
    public static InputStream open(String relative) {
        String path = relative.startsWith("/") ? relative.substring(1) : relative;
        InputStream own = ModResources.class.getResourceAsStream("/" + path);
        if (own != null) {
            return own;
        }
        for (IModFileInfo info : modFiles()) {
            IModFile file = info.getFile();
            if (file == null) {
                continue;
            }
            try {
                Path found = file.findResource(path);
                if (found != null && Files.exists(found)) {
                    return Files.newInputStream(found);
                }
            } catch (Throwable ignored) {
                // 某些 mod 文件的 findResource 会抛，跳过就好。
            }
        }
        return null;
    }

    /** 这个路径在任意一个 mod jar 里存不存在。 */
    public static boolean exists(String relative) {
        try (InputStream in = open(relative)) {
            return in != null;
        } catch (Throwable ignored) {
            return false;
        }
    }

    private static List<IModFileInfo> modFiles() {
        try {
            return ModList.get().getModFiles();
        } catch (Throwable ignored) {
            return List.of();
        }
    }
}

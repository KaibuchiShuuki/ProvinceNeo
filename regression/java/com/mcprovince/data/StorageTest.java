package com.mcprovince.data;

import com.mcprovince.core.ProvinceStore;
import com.mcprovince.core.VectorShape;
import java.nio.file.*;
import java.util.Arrays;
import net.minecraft.nbt.*;

public final class StorageTest {
    private static void require(boolean condition) {
        if (!condition) throw new AssertionError();
    }

    public static void main(String[] args) throws Exception {
        Path folder = Files.createTempDirectory(Path.of("build"), "test-world-");
        Path file = folder.resolve("test.nbt");
        ProvinceData data = new ProvinceData();
        var field = ProvinceData.class.getDeclaredField("file");
        field.setAccessible(true);
        field.set(data, file);
        CompoundTag root = ProvinceNbt.write(new ProvinceStore());
        root.putByteArray("padding", new byte[10 * 1024 * 1024]);
        root.putInt("nextId", 425);
        NbtIo.writeCompressed(root, file);
        boolean oldRejected = false;
        try {
            NbtIo.readCompressed(file, NbtAccounter.create(8L * 1024 * 1024));
        } catch (RuntimeException | java.io.IOException expected) {
            oldRejected = true;
        }
        require(oldRejected);
        data.load();
        require(data.store().nextId() == 425);
        data.markDirty();
        data.save();
        require(NbtIo.readCompressed(file, NbtAccounter.create(128L * 1024 * 1024)).getInt("nextId") == 425);
        byte[] broken = {1, 2, 3, 4};
        Files.write(file, broken);
        data.load();
        data.markDirty();
        data.save();
        require(Arrays.equals(Files.readAllBytes(file), broken));
        require(Arrays.equals(Files.readAllBytes(folder.resolve("test.nbt.failed-backup")), broken));
        require(Files.size(folder.resolve("test.nbt.recovery")) > 0);
        System.out.println("PASS: 8 MiB rejected, 10 MiB loaded and saved, damaged file preserved and edits recovered");
    }
}

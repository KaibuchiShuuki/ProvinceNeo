package com.mcprovince;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 本模组是纯客户端模组，真正的入口在 {@link ProvinceNeo}。这里只放全局常量，
 * 其余类通过 {@link #LOGGER} 打日志。
 */
public final class McProvince {
    public static final String MOD_ID = "province_neo";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private McProvince() {
    }
}

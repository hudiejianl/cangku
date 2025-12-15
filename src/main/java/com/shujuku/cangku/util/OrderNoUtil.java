package com.shujuku.cangku.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 订单号生成工具类
 */
public class OrderNoUtil {
    
    private static final AtomicInteger SEQUENCE = new AtomicInteger(1);
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
    
    /**
     * 生成入库单号
     * 格式：IN + 年月日时分秒 + 3位序列号
     * 例如：IN20240120100530001
     */
    public static String generateInboundOrderNo() {
        String timestamp = LocalDateTime.now().format(FORMATTER);
        int seq = SEQUENCE.getAndIncrement() % 1000;
        return String.format("IN%s%03d", timestamp, seq);
    }
    
    /**
     * 生成出库单号
     * 格式：OUT + 年月日时分秒 + 3位序列号
     * 例如：OUT20240120100530001
     */
    public static String generateOutboundOrderNo() {
        String timestamp = LocalDateTime.now().format(FORMATTER);
        int seq = SEQUENCE.getAndIncrement() % 1000;
        return String.format("OUT%s%03d", timestamp, seq);
    }
}

package com.my.common.util;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.*;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

/**
 * @author duoyian
 * @date 2026/7/13
 */
public final class DateUtil {

    private DateUtil() {
        // 私有化构造，防止实例化
    }

    // ==================== 常用格式化常量 ====================

    public static final String DATE_PATTERN = "yyyy-MM-dd";
    public static final String TIME_PATTERN = "yyyy-MM-dd HH:mm:ss";
    public static final String DATE_TIME_MS_PATTERN = "yyyy-MM-dd HH:mm:ss.SSS";
    public static final String PURE_DATE_PATTERN = "yyyyMMdd";
    public static final String PURE_TIME_PATTERN = "yyyyMMddHHmmss";

    // ==================== DateTimeFormatter (线程安全) ====================

    public static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern(DATE_PATTERN);
    public static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern(TIME_PATTERN);
    public static final DateTimeFormatter DATE_TIME_MS_FORMATTER = DateTimeFormatter.ofPattern(DATE_TIME_MS_PATTERN);
    public static final DateTimeFormatter PURE_DATE_FORMATTER = DateTimeFormatter.ofPattern(PURE_DATE_PATTERN);
    public static final DateTimeFormatter PURE_TIME_FORMATTER = DateTimeFormatter.ofPattern(PURE_TIME_PATTERN);

    // ==================== 格式化方法 ====================

    /**
     * 格式化 LocalDateTime 为 yyyy-MM-dd HH:mm:ss
     */
    public static String format(LocalDateTime dateTime) {
        if (dateTime == null) {
            return null;
        }
        return dateTime.format(TIME_FORMATTER);
    }

    /**
     * 按指定格式格式化 LocalDateTime
     */
    public static String format(LocalDateTime dateTime, String pattern) {
        if (dateTime == null) {
            return null;
        }
        return dateTime.format(DateTimeFormatter.ofPattern(pattern));
    }

    /**
     * 格式化 Date 为 yyyy-MM-dd HH:mm:ss
     */
    public static String format(Date date) {
        if (date == null) {
            return null;
        }
        return dateToLocalDateTime(date).format(TIME_FORMATTER);
    }

    /**
     * 按指定格式格式化 Date
     */
    public static String format(Date date, String pattern) {
        if (date == null) {
            return null;
        }
        return dateToLocalDateTime(date).format(DateTimeFormatter.ofPattern(pattern));
    }

    /**
     * 格式化 LocalDate 为 yyyy-MM-dd
     */
    public static String formatDate(LocalDate date) {
        if (date == null) {
            return null;
        }
        return date.format(DATE_FORMATTER);
    }

    // ==================== 解析方法 ====================

    /**
     * 将字符串解析为 LocalDateTime (默认格式: yyyy-MM-dd HH:mm:ss)
     */
    public static LocalDateTime parseLocalDateTime(String dateStr) {
        if (dateStr == null || dateStr.trim().isEmpty()) {
            return null;
        }
        return LocalDateTime.parse(dateStr, TIME_FORMATTER);
    }

    /**
     * 将字符串按指定格式解析为 LocalDateTime
     */
    public static LocalDateTime parseLocalDateTime(String dateStr, String pattern) {
        if (dateStr == null || dateStr.trim().isEmpty()) {
            return null;
        }
        return LocalDateTime.parse(dateStr, DateTimeFormatter.ofPattern(pattern));
    }

    /**
     * 将字符串解析为 Date (默认格式: yyyy-MM-dd HH:mm:ss)
     */
    public static Date parseDate(String dateStr) {
        LocalDateTime localDateTime = parseLocalDateTime(dateStr);
        return localDateTime == null ? null : localDateTimeToDate(localDateTime);
    }

    // ==================== 类型转换方法 ====================

    /**
     * Date 转 LocalDateTime
     */
    public static LocalDateTime dateToLocalDateTime(Date date) {
        if (date == null) {
            return null;
        }
        return date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
    }

    /**
     * LocalDateTime 转 Date
     */
    public static Date localDateTimeToDate(LocalDateTime dateTime) {
        if (dateTime == null) {
            return null;
        }
        ZonedDateTime zonedDateTime = dateTime.atZone(ZoneId.systemDefault());
        return Date.from(zonedDateTime.toInstant());
    }

    // ==================== 快捷获取当前时间方法 ====================

    /**
     * 获取当前时间的字符串表示 (yyyy-MM-dd HH:mm:ss)
     */
    public static String now() {
        return LocalDateTime.now().format(TIME_FORMATTER);
    }

    /**
     * 获取当前日期的字符串表示 (yyyy-MM-dd)
     */
    public static String today() {
        return LocalDate.now().format(DATE_FORMATTER);
    }

    // ==================== 时间戳转换方法 ====================

    /**
     * 将毫秒时间戳转为指定格式的字符串
     *
     * @param timestamp 毫秒时间戳 (例如: 1698249600000L)
     * @param pattern   目标格式 (例如: "yyyy-MM-dd HH:mm:ss")
     * @return 格式化后的时间字符串
     */
    public static String formatMillis(long timestamp, String pattern) {
        Instant instant = Instant.ofEpochMilli(timestamp);
        LocalDateTime dateTime = LocalDateTime.ofInstant(instant, ZoneId.systemDefault());
        return dateTime.format(DateTimeFormatter.ofPattern(pattern));
    }

    /**
     * 将秒时间戳转为指定格式的字符串
     *
     * @param timestamp 秒时间戳 (例如: 1698249600L)
     * @param pattern   目标格式 (例如: "yyyy-MM-dd HH:mm:ss")
     * @return 格式化后的时间字符串
     */
    public static String formatSeconds(long timestamp, String pattern) {
        Instant instant = Instant.ofEpochSecond(timestamp);
        LocalDateTime dateTime = LocalDateTime.ofInstant(instant, ZoneId.systemDefault());
        return dateTime.format(DateTimeFormatter.ofPattern(pattern));
    }

    /**
     * 将毫秒时间戳转为默认格式 (yyyy-MM-dd HH:mm:ss) 的字符串
     */
    public static String formatMillis(long timestamp) {
        return formatMillis(timestamp, TIME_PATTERN);
    }

    /**
     * 将秒时间戳转为默认格式 (yyyy-MM-dd HH:mm:ss) 的字符串
     */
    public static String formatSeconds(long timestamp) {
        return formatSeconds(timestamp, TIME_PATTERN);
    }
}

package com.my;

import com.my.common.util.JsonUtils;

/**
 * @author duoyian
 * @date 2026/7/10
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        String json = JsonUtils.toJson("123");
    }
}
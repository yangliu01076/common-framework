package com.my.export.sync.util;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.my.export.sync.dto.ServiceOrderExcelDTO;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * @author duoyian
 * @date 2026/7/13
 */
public class FileUtil {
    private static final Integer START_SHEET_NO = 1;

    /**
     * 追加写excel工具方法
     * 暂只支持单sheet写，所以导出数据行数需要自行限制
     * @param clazz
     * @param os
     * @param recursionSupplier
     * @param <T>
     */
    public static <T> void writeExcel(Class<T> clazz, OutputStream os, RecursionSupplier<List<T>> recursionSupplier) {
        WriteSheet sheet = EasyExcel.writerSheet(START_SHEET_NO)
                .head(clazz)
                .build();
        ExcelWriter excelWriter = EasyExcel.write(os).build();
        try {
            while (true) {
                if (recursionSupplier.isDone()) {
                    break;
                }

                List<T> dataList = recursionSupplier.get();
                if (dataList == null || dataList.isEmpty()) {
                    break;
                }
                excelWriter.write(dataList, sheet);
            }
        } finally {
            if (excelWriter != null) {
                excelWriter.finish();
            }
        }
    }

    public static void writeExcel(OutputStream os) {
        WriteSheet sheet = EasyExcel.writerSheet(START_SHEET_NO)
                .head(ServiceOrderExcelDTO.class)
                .build();
        ExcelWriter excelWriter = EasyExcel.write(os).build();
        try {
            List<ServiceOrderExcelDTO> srvOrderExcelDTOList = new ArrayList<>();
            ServiceOrderExcelDTO serviceOrderExcelDTO = new ServiceOrderExcelDTO();
            serviceOrderExcelDTO.setOrderSn("1234567890");
            serviceOrderExcelDTO.setServiceOrderSn("1234567890");
            serviceOrderExcelDTO.setProviderName("测试");
            serviceOrderExcelDTO.setBizStatus("1");
            serviceOrderExcelDTO.setGmtCreate("2023-01-01 00:00:00");
            serviceOrderExcelDTO.setGmtUpdate("2023-01-01 00:00:00");
            srvOrderExcelDTOList.add(serviceOrderExcelDTO);
            excelWriter.write(srvOrderExcelDTOList, sheet);
        } finally {
            if (excelWriter != null) {
                excelWriter.finish();
            }
        }
    }

    /**
     * 递归获取文件写入数据类
     * @param <T>
     */
    public interface RecursionSupplier<T> {
        // 获取写入数据
        T get();

        // 递归跳出判断条件
        boolean isDone();
    }
}

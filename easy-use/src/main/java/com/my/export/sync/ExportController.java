package com.my.export.sync;

import com.my.common.util.DateUtil;
import com.my.export.sync.dto.ServiceOrderExcelDTO;
import com.my.export.sync.request.SrvOrderQueryRequest;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import com.my.export.sync.util.FileUtil;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * @author duoyian
 * @date 2026/7/13
 */
@RequestMapping("/common/export/")
@RestController
public class ExportController {

    @RequestMapping(value = "/export", method = RequestMethod.POST)
    public void export(@RequestBody @Valid SrvOrderQueryRequest srvOrderQueryRequest, HttpServletResponse response) {
        exportSrvOrder(srvOrderQueryRequest, response);
    }

    private void exportSrvOrder(SrvOrderQueryRequest request, HttpServletResponse response) {

        try {
            // 加锁

            request.setPageNo(1);
            request.setPageSize(1);
            // 返回文件名称，格式：{开始日期}-{结束日期}服务单导出.xlsx
            String fileName = String.format("%s-%s服务单导出.xlsx",
                    DateUtil.formatMillis(1783934887524L, DateUtil.PURE_DATE_PATTERN),
                    DateUtil.formatMillis(1783934897524L, DateUtil.PURE_DATE_PATTERN)
            );
            String encodedFileName = URLEncoder.encode(fileName, "UTF-8").replaceAll("\\+", "%20");

            response.setHeader(HttpHeaders.CONTENT_DISPOSITION,
                    "attachment;filename=" + encodedFileName + ";filename*=utf-8''" + encodedFileName);
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setCharacterEncoding("UTF-8");

            try (OutputStream os = response.getOutputStream()) {
                exportSrvOrder(request, os);
            } catch (IOException e) {
//                log.error("[MmsSrvOrderServiceImpl.exportSrvOrder] export file io error, [req={}]", JsonUtils.transferToJson(request), e);
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            }
        } catch (UnsupportedEncodingException e) {
//            log.error("[MmsSrvOrderServiceImpl.exportSrvOrder] export file io error, [req={}]", JsonUtils.transferToJson(request), e);
            throw new RuntimeException(e);
        }

    }

    private void exportSrvOrder(SrvOrderQueryRequest request, OutputStream os) {
        FileUtil.writeExcel(os);
    }
}

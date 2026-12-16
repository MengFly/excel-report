package io.github.mengfly.excel.report.exapmle;

import cn.hutool.core.io.FileUtil;
import cn.hutool.json.JSONUtil;
import io.github.mengfly.excel.report.bridge.BridgeExporter;
import io.github.mengfly.excel.report.bridge.web.WebExcel;
import io.github.mengfly.excel.report.bridge.web.WebJsonExporter;
import io.github.mengfly.excel.report.exapmle.util.TestTemplateUtil;
import io.github.mengfly.excel.report.excel.ExportResult;
import io.github.mengfly.excel.report.template.DataContext;
import org.junit.Test;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;

/**
 * 数字与日期格式模板示例：导出 xlsx（example/）与前端预览 JSON（target/NumberDateFormat.json）。
 */
public class NumberDateFormatTemplateTest {

    @Test
    public void testExportNumberDateFormatTemplate() throws IOException {
        ExportResult result = TestTemplateUtil.export("NumberDateFormat.xml", createDataContext());
        WebExcel webExcel = BridgeExporter.export(WebJsonExporter.instance, result);
        String json = JSONUtil.toJsonPrettyStr(webExcel);
        File out = new File("target/NumberDateFormat.json");
        FileUtil.writeUtf8String(json, out);
        System.out.println("WebExcel JSON written to: " + out.getAbsolutePath());
    }

    public static DataContext createDataContext() {
        DataContext context = new DataContext();

        // 数字格式
        context.put("numBasic", 1234.567);
        context.put("numAmount", 1234567.891);
        context.put("numNeg", -1234.5);
        context.put("numHigh", 1280.5);
        context.put("numLow", 12.345);
        context.put("numZero", 0);
        context.put("numScore", 92.345);
        context.put("numAge", 28.6);
        context.put("numRatio", new BigDecimal("0.1234"));
        context.put("numPrice", 12345.6);
        context.put("numSci", 123456.789);
        context.put("numBig", 12345678);
        context.put("numInt", 1234567);
        context.put("textCode", "A-001");

        // 日期 / 时间格式
        context.put("date", LocalDate.of(2026, 12, 16));
        context.put("dateTime", LocalDateTime.of(2026, 12, 16, 14, 5, 9));
        context.put("dateTimeMs", LocalDateTime.of(2026, 12, 16, 14, 5, 9, 250_000_000));
        context.put("duration", 1.5);
        context.put("serialDate", 45000);
        context.put("serialDateTime", 45000.5);
        context.put("dateString", "2026-12-16T14:05:09+08:00");

        // 图表 numberFormat
        context.put("chartLabels", Arrays.asList("1月", "2月", "3月", "4月"));
        context.put("chartValues", Arrays.asList(12500.5, 18345.75, 15678.9, 20123.45));
        return context;
    }
}

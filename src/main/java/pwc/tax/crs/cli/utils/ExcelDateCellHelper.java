package pwc.tax.crs.cli.utils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.regex.Pattern;
import org.apache.poi.ss.usermodel.DateUtil;

/**
 * Excel 日期单元格解析工具。
 */
public class ExcelDateCellHelper {

    public static boolean isBetween(Integer value, Integer start, Integer end) {
        return value.compareTo(start) >= 0 && value.compareTo(end) <= 0;
    }

    public static Date getExcelDate(String numericDateValue) {
        return DateUtil.getJavaDate(Double.parseDouble(numericDateValue));
    }

    /**
     * 兼容常见日期字符串格式，转换失败返回 null。
     */
    public static Date dateTrans(Object rawDateValue) {
        try {
            String dateText = rawDateValue.toString();

            if (Pattern.matches("^\\d{4}?$", dateText)) {
                return new SimpleDateFormat("yyyyMMdd").parse(dateText + "1201");
            }
            if (Pattern.matches("^\\d{4}\\d{2}?$", dateText)) {
                return new SimpleDateFormat("yyyyMMdd").parse(dateText + "01");
            }
            if (Pattern.matches("^\\d{4}-\\d{2}?$", dateText)) {
                return new SimpleDateFormat("yyyy-MM-dd").parse(dateText + "-01");
            }
            if (Pattern.matches("^\\d{2}/\\d{4}?$", dateText)) {
                return new SimpleDateFormat("dd/MM/yyyy").parse("01/" + dateText);
            }
            if (Pattern.matches("^\\d{4}/\\d{2}?$", dateText)) {
                return new SimpleDateFormat("yyyy/MM/dd").parse(dateText + "/01");
            }
            if (Pattern.matches("^\\d{4}/\\d{2}/\\d{2}?$", dateText)) {
                return new SimpleDateFormat("yyyy/MM/dd").parse(dateText);
            }
            if (Pattern.matches("^\\d{8}?$", dateText)) {
                return new SimpleDateFormat("yyyyMMdd").parse(dateText);
            }
            if (Pattern.matches("^\\d{2}/\\d{2}/\\d{4}?$", dateText)) {
                return new SimpleDateFormat("dd/MM/yyyy").parse(dateText);
            }
            if (Pattern.matches("^\\d{2}/\\d{2}/\\d{4} \\d{2}:\\d{2}:\\d{2}?$", dateText)) {
                return new SimpleDateFormat("dd/MM/yyyy hh:mm:ss").parse(dateText);
            }
            if (Pattern.matches("^\\d{4}-\\d{2}-\\d{2}?$", dateText)) {
                return new SimpleDateFormat("yyyy-MM-dd").parse(dateText);
            }
            if (Pattern.matches("^\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}?$", dateText)) {
                return new SimpleDateFormat("yyyy-MM-dd hh:mm:ss").parse(dateText);
            }
            return null;
        } catch (Exception exception) {
            return null;
        }
    }
}

package pwc.tax.crs.cli.utils;

public class ExcelDateCellHelper {
    public static boolean isBetween(java.lang.Integer value, java.lang.Integer start, java.lang.Integer end) {
        return value.compareTo(start) >= 0 && value.compareTo(end) <= 0;
    }

    public static java.util.Date getExcelDate(java.lang.String dVal) {
        return org.apache.poi.ss.usermodel.DateUtil.getJavaDate(java.lang.Double.parseDouble(dVal));
    }

    public static java.util.Date dateTrans(java.lang.Object dataObj) {
        try {
            java.lang.String dataStr = dataObj.toString();
            java.text.SimpleDateFormat sdf;
            if (java.util.regex.Pattern.matches("^\\d{4}?$", dataStr)) {
                sdf = new java.text.SimpleDateFormat("yyyyMMdd");
                return sdf.parse(dataStr + "1201");
            }
            if (java.util.regex.Pattern.matches("^\\d{4}\\d{2}?$", dataStr)) {
                sdf = new java.text.SimpleDateFormat("yyyyMMdd");
                return sdf.parse(dataStr + "01");
            }
            if (java.util.regex.Pattern.matches("^\\d{4}-\\d{2}?$", dataStr)) {
                sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
                return sdf.parse(dataStr + "-01");
            }
            if (java.util.regex.Pattern.matches("^\\d{2}/\\d{4}?$", dataStr)) {
                sdf = new java.text.SimpleDateFormat("dd/MM/yyyy");
                return sdf.parse("01/" + dataStr);
            }
            if (java.util.regex.Pattern.matches("^\\d{4}/\\d{2}?$", dataStr)) {
                sdf = new java.text.SimpleDateFormat("yyyy/MM/dd");
                return sdf.parse(dataStr + "/01");
            }
            if (java.util.regex.Pattern.matches("^\\d{4}/\\d{2}/\\d{2}?$", dataStr)) {
                sdf = new java.text.SimpleDateFormat("yyyy/MM/dd");
                return sdf.parse(dataStr);
            }
            if (java.util.regex.Pattern.matches("^\\d{8}?$", dataStr)) {
                sdf = new java.text.SimpleDateFormat("yyyyMMdd");
                return sdf.parse(dataStr);
            }
            if (java.util.regex.Pattern.matches("^\\d{2}/\\d{2}/\\d{4}?$", dataStr)) {
                sdf = new java.text.SimpleDateFormat("dd/MM/yyyy");
                return sdf.parse(dataStr);
            }
            if (java.util.regex.Pattern.matches("^\\d{2}/\\d{2}/\\d{4} \\d{2}:\\d{2}:\\d{2}?$", dataStr)) {
                sdf = new java.text.SimpleDateFormat("dd/MM/yyyy hh:mm:ss");
                return sdf.parse(dataStr);
            }
            if (java.util.regex.Pattern.matches("^\\d{4}-\\d{2}-\\d{2}?$", dataStr)) {
                sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
                return sdf.parse(dataStr);
            }
            if (java.util.regex.Pattern.matches("^\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}?$", dataStr)) {
                sdf = new java.text.SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                return sdf.parse(dataStr);
            }
            return null;
        } catch (Exception ex) {
            return null;
        }
    }
}

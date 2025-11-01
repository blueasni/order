/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.CaseFormat
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package in.co.sixdee.bss.common.util;

import com.google.common.base.CaseFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public enum CommonUtils {
    INSTANCE;

    private static final Logger log;

    public boolean validateField(String field) {
        boolean success = false;
        try {
            if (field != null && !field.equals("") && !field.equalsIgnoreCase("NULL")) {
                success = true;
            }
        }
        catch (Exception e) {
            log.error("Exception Occured " + e.getMessage(), (Throwable)e);
        }
        return success;
    }

    public String checkAndAssignToNull(String field) {
        try {
            if (!this.validateField(field)) {
                field = "";
            }
        }
        catch (Exception e) {
            log.error("Exception Occured " + e.getMessage(), (Throwable)e);
        }
        return field;
    }

    public boolean validateToValue(String field, String field1) {
        boolean success = false;
        try {
            if (this.validateField(field) && this.validateField(field1) && field.equalsIgnoreCase(field1)) {
                success = true;
            }
        }
        catch (Exception e) {
            log.error("Exception Occured " + e.getMessage(), (Throwable)e);
        }
        return success;
    }

    public String getCurrentTimeStamp() {
        String dateformat = "yyyy/MM/dd HH:mm:ss";
        Calendar cal = null;
        SimpleDateFormat date = null;
        String todaysDate = null;
        try {
            cal = Calendar.getInstance();
            date = new SimpleDateFormat(dateformat);
            todaysDate = date.format(cal.getTime());
        }
        catch (Exception e) {
            log.error("Exception Occured " + e.getMessage(), (Throwable)e);
        }
        return todaysDate;
    }

    public ArrayList<String> parseReponse(String respStr, String delimiter) {
        ArrayList<String> tokenList = new ArrayList<String>();
        try {
            if (StringUtils.isNotEmpty((CharSequence)respStr)) {
                String[] arr;
                String tempContent = respStr + delimiter + " ";
                for (String token : arr = tempContent.split(delimiter)) {
                    tokenList.add(token);
                }
                int last = tokenList.size() - 1;
                tokenList.remove(last);
            }
        }
        catch (Exception e) {
            log.error("Exception Occured " + e.getMessage(), (Throwable)e);
        }
        return tokenList;
    }

    public ArrayList<String> parseParameters(String respStr) {
        ArrayList<String> tokenList = new ArrayList<String>();
        try {
            if (StringUtils.isNotEmpty((CharSequence)respStr)) {
                StringTokenizer stk = new StringTokenizer(respStr);
                while (stk.hasMoreTokens()) {
                    tokenList.add(stk.nextToken());
                }
            }
        }
        catch (Exception e) {
            log.error("Exception Occured " + e.getMessage(), (Throwable)e);
        }
        return tokenList;
    }

    public ArrayList<String> parseRemarkParameters(String respStr) {
        ArrayList<String> tokenList = new ArrayList<String>();
        try {
            if (StringUtils.isNotEmpty((CharSequence)respStr)) {
                int firstIndex = (respStr = respStr.trim()).indexOf(" ");
                if (firstIndex > 0) {
                    tokenList.add(respStr.substring(0, firstIndex));
                    tokenList.add(respStr.substring(firstIndex, respStr.length()));
                } else {
                    tokenList.add(respStr);
                }
            }
        }
        catch (Exception e) {
            log.error("Exception Occured " + e.getMessage(), (Throwable)e);
        }
        return tokenList;
    }

    public ArrayList<String> parseReponse(String respStr) {
        ArrayList<String> tokenList = new ArrayList<String>();
        try {
            if (StringUtils.isNotEmpty((CharSequence)respStr)) {
                String[] arr;
                String tempContent = respStr + "; ";
                for (String token : arr = tempContent.split(";")) {
                    tokenList.add(token);
                }
                int last = tokenList.size() - 1;
                tokenList.remove(last);
            }
        }
        catch (Exception e) {
            log.error("Exception Occured " + e.getMessage(), (Throwable)e);
        }
        return tokenList;
    }

    public boolean isNumeric(String str) {
        return str.matches("[+-]?\\d*(\\.\\d+)?");
    }

    public String buildCharSeperatedValues(String str, String newValue) {
        try {
            str = StringUtils.isEmpty((CharSequence)str) ? newValue : (String)str + "#" + newValue;
        }
        catch (Exception e) {
            log.error("Exception " + e, (Throwable)e);
        }
        return str;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public String buildQuotesSeperatedCsvString(String str) {
        StringTokenizer stk = null;
        Object newStr = null;
        try {
            if (StringUtils.isEmpty((CharSequence)str)) {
                newStr = "";
            } else {
                stk = new StringTokenizer(str, ",");
                while (stk.hasMoreElements()) {
                    newStr = newStr == null ? (newStr = "'" + stk.nextToken() + "'") : (newStr = (String)newStr + ",'" + stk.nextToken() + "'");
                }
            }
        }
        catch (Exception e) {
            log.error("Exception " + e, (Throwable)e);
        }
        finally {
            if (newStr == null) {
                newStr = str;
            }
            stk = null;
        }
        return newStr;
    }

    public String formatTime(Date date) {
        String dateformat = "yyyy/MM/dd HH:mm:ss";
        SimpleDateFormat sdf = null;
        String todaysDate = null;
        try {
            sdf = new SimpleDateFormat(dateformat);
            todaysDate = sdf.format(date);
        }
        catch (Exception e) {
            log.error("Exception Occured " + e.getMessage(), (Throwable)e);
        }
        return todaysDate;
    }

    public String getCurrentTimeStampInAllFrmt(int type, Date dateToFormat) {
        SimpleDateFormat dateformat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        String todaysDate = null;
        try {
            switch (type) {
                case 1: {
                    dateformat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
                    break;
                }
                case 2: {
                    dateformat = new SimpleDateFormat("yyyy-MM-dd");
                    break;
                }
                case 3: {
                    dateformat = new SimpleDateFormat("yyyy/MM/dd");
                    break;
                }
                case 4: {
                    dateformat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    break;
                }
                case 5: {
                    dateformat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
                    break;
                }
                case 6: {
                    dateformat = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
                    break;
                }
                case 7: {
                    dateformat = new SimpleDateFormat("MM-dd-yyyy HH:mm:ss");
                    break;
                }
                case 8: {
                    dateformat = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
                    break;
                }
                case 9: {
                    dateformat = new SimpleDateFormat("yyyyMMddHHmmssSSS");
                    break;
                }
                case 10: {
                    dateformat = new SimpleDateFormat("MMDDyyyyhhmmss");
                    break;
                }
                case 11: {
                    dateformat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    break;
                }
                case 12: {
                    dateformat = new SimpleDateFormat("dd-MM-yyyy");
                    break;
                }
                case 13: {
                    dateformat = new SimpleDateFormat("ddMMyyyy");
                    break;
                }
                case 14: {
                    dateformat = new SimpleDateFormat("MM/dd/yyyy HH:mm a");
                    break;
                }
                case 15: {
                    dateformat = new SimpleDateFormat("MM/dd/yyyy");
                    break;
                }
                case 16: {
                    dateformat = new SimpleDateFormat("MM/dd/yyyy hh:mm:ss a");
                    break;
                }
                case 17: {
                    dateformat = new SimpleDateFormat("hhmmssddMMyyyy");
                    break;
                }
                case 18: {
                    dateformat = new SimpleDateFormat("yyyyMMdd HH:mm:ss");
                    break;
                }
                case 19: {
                    dateformat = new SimpleDateFormat("yyyyMMdd");
                    break;
                }
                case 20: {
                    dateformat = new SimpleDateFormat("yyyyMMdd HH:mm:ss");
                    break;
                }
                case 21: {
                    dateformat = new SimpleDateFormat("ddMMyyyyHHmmss");
                    break;
                }
                case 22: {
                    dateformat = new SimpleDateFormat("dd/MM/yyyy");
                    break;
                }
                case 23: {
                    dateformat = new SimpleDateFormat("MM-dd-yyyy");
                    break;
                }
                case 24: {
                    dateformat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss:SSS");
                    break;
                }
                case 25: {
                    dateformat = new SimpleDateFormat("EEE MMM dd HH:mm:ss 'IST' yyyy");
                    break;
                }
                default: {
                    log.error(" undefined date format setting default value :- yyyy/MM/dd HH:mm:ss ");
                }
            }
            todaysDate = dateformat.format(dateToFormat);
        }
        catch (Exception e) {
            log.error("Exception Occured " + e.getMessage(), (Throwable)e);
        }
        return todaysDate;
    }

    public Date parseTimeInAllFrmt(int type, String dateToFormat) {
        SimpleDateFormat dateformat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        Date todaysDate = null;
        try {
            switch (type) {
                case 1: {
                    dateformat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
                    break;
                }
                case 2: {
                    dateformat = new SimpleDateFormat("yyyy-MM-dd");
                    break;
                }
                case 3: {
                    dateformat = new SimpleDateFormat("yyyy/MM/dd");
                    break;
                }
                case 4: {
                    dateformat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    break;
                }
                case 5: {
                    dateformat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
                    break;
                }
                case 6: {
                    dateformat = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
                    break;
                }
                case 7: {
                    dateformat = new SimpleDateFormat("MM-dd-yyyy HH:mm:ss");
                    break;
                }
                case 8: {
                    dateformat = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
                    break;
                }
                case 9: {
                    dateformat = new SimpleDateFormat("yyyyMMddHHmmssSSS");
                    break;
                }
                case 10: {
                    dateformat = new SimpleDateFormat("MMDDYYYYhhmmss");
                    break;
                }
                case 11: {
                    dateformat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    break;
                }
                case 12: {
                    dateformat = new SimpleDateFormat("dd-MM-yyyy");
                    break;
                }
                case 13: {
                    dateformat = new SimpleDateFormat("ddMMyyyy");
                    break;
                }
                case 14: {
                    dateformat = new SimpleDateFormat("MM/dd/yyyy HH:mm a");
                    break;
                }
                case 15: {
                    dateformat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S");
                    break;
                }
                case 16: {
                    dateformat = new SimpleDateFormat("MM/dd/yyyy");
                    break;
                }
                default: {
                    log.error(" undefined date format setting default value :- yyyy/MM/dd HH:mm:ss ");
                }
            }
            todaysDate = dateformat.parse(dateToFormat);
        }
        catch (Exception e) {
            log.error("Exception Occured " + e.getMessage(), (Throwable)e);
        }
        return todaysDate;
    }

    public String getPageNumber(String startValue, int perPageCount) {
        int pageNumber = 0;
        try {
            int startRow;
            pageNumber = 1;
            if (INSTANCE.validateField(startValue) && INSTANCE.validateField("" + perPageCount) && (startRow = Integer.parseInt(startValue)) != 0) {
                pageNumber = startRow / perPageCount + 1;
            }
        }
        catch (NumberFormatException e) {
            log.error("Exception ", (Throwable)e);
        }
        return "" + pageNumber;
    }

    public Date parseStringToStartDate(String dateString) {
        String dateFormat = "MM/dd/yyyy";
        SimpleDateFormat sdf = null;
        Date date = null;
        try {
            sdf = new SimpleDateFormat(dateFormat);
            date = sdf.parse(dateString);
        }
        catch (Exception e) {
            log.error("Exception Occured " + e.getMessage(), (Throwable)e);
        }
        return date;
    }

    public Date parseStringToEndDate(String dateString) {
        String dateFormat = "MM/dd/yyyy";
        SimpleDateFormat sdf = null;
        Date date = null;
        try {
            sdf = new SimpleDateFormat(dateFormat);
            date = sdf.parse(dateString);
            Calendar cal = Calendar.getInstance();
            cal.setTime(date);
            cal.add(11, 23);
            cal.add(12, 59);
            cal.add(13, 59);
            date = cal.getTime();
        }
        catch (Exception e) {
            log.error("Exception Occured " + e.getMessage(), (Throwable)e);
        }
        return date;
    }

    public Date parseStringToDateInDateTimeFormat(String dateString) {
        String dateFormat = "MM/dd/yyyy hh:mm:ss a";
        SimpleDateFormat sdf = null;
        Date date = null;
        try {
            sdf = new SimpleDateFormat(dateFormat);
            date = sdf.parse(dateString);
        }
        catch (Exception e) {
            log.error("Exception Occured " + e.getMessage(), (Throwable)e);
        }
        return date;
    }

    public double roundToTwoDecimalPlaces(double number) {
        double round = 0.0;
        try {
            round = (double)Math.round(number * 100.0) / 100.0;
        }
        catch (Exception e) {
            log.error("Exception Occured " + e.getMessage(), (Throwable)e);
        }
        return round;
    }

    public boolean isContainExactWord(String source, String searchSeq) {
        if (source == null || searchSeq == null) {
            return false;
        }
        String pattern = "\\b" + Pattern.quote(searchSeq) + "\\b";
        Pattern p = Pattern.compile(pattern);
        Matcher m = p.matcher(source);
        return m.find();
    }

    public String snakeToCamelCase(String input) {
        if (input == null) {
            return null;
        }
        return CaseFormat.LOWER_UNDERSCORE.to(CaseFormat.LOWER_CAMEL, input);
    }

    static {
        log = LogManager.getLogger(CommonUtils.class);
    }
}


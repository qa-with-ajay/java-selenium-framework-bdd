package framework.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class DateUtils {
    // ✅ Format java.util.Date to String
    public static String formatDate(Date date, String pattern) {
        return new SimpleDateFormat(pattern).format(date);
    }

    // ✅ Parse String to java.util.Date
    public static Date parseDate(String dateStr, String pattern) throws ParseException {
        return new SimpleDateFormat(pattern).parse(dateStr);
    }

    // ✅ Get current date/time as String
    public static String getCurrentDate(String pattern) {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern(pattern));
    }

    // ✅ Add/Subtract days from LocalDate
    public static LocalDate addDays(LocalDate date, int days) {
        return date.plusDays(days);
    }

    public static LocalDate subtractDays(LocalDate date, int days) {
        return date.minusDays(days);
    }

    // ✅ Compare two dates (ignoring time)
    public static boolean isSameDay(Date d1, Date d2) {
        SimpleDateFormat fmt = new SimpleDateFormat("yyyyMMdd");
        return fmt.format(d1).equals(fmt.format(d2));
    }

    // ✅ Get future/past date as String
    public static String getFutureDate(int days, String pattern) {
        return LocalDate.now().plusDays(days).format(DateTimeFormatter.ofPattern(pattern));
    }

    public static String getPastDate(int days, String pattern) {
        return LocalDate.now().minusDays(days).format(DateTimeFormatter.ofPattern(pattern));
    }

    // ✅ Get current timestamp as formatted string
    public static String getCurrentTimestamp(String pattern) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
        return LocalDateTime.now().format(formatter);
    }

    // ✅ Get current timestamp as epoch milliseconds
    public static long getCurrentTimestampMillis() {
        return System.currentTimeMillis();
    }

    // ✅ Get current timestamp as epoch seconds
    public static long getCurrentTimestampSeconds() {
        return System.currentTimeMillis() / 1000;
    }
}

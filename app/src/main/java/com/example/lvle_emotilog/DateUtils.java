package com.example.lvle_emotilog;

import java.util.Calendar;
import java.util.TimeZone;

public class DateUtils {
    public static long startOfDayMs(long anyMs) {
        Calendar c = Calendar.getInstance(TimeZone.getDefault());
        c.setTimeInMillis(anyMs);
        c.set(Calendar.HOUR_OF_DAY, 0);
        c.set(Calendar.MINUTE, 0);
        c.set(Calendar.SECOND, 0);
        c.set(Calendar.MILLISECOND, 0);
        return c.getTimeInMillis();
    }
    public static long endOfDayMs(long anyMs) {
        Calendar c = Calendar.getInstance(TimeZone.getDefault());
        c.setTimeInMillis(startOfDayMs(anyMs));
        c.add(Calendar.DAY_OF_YEAR, 1);
        return c.getTimeInMillis(); // exclusive upper bound
    }
}

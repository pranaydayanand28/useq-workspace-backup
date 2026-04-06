package com.smallcase.useq.utils;

import com.smallcase.useq.config.EnvConfig;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class MarketHourUtils {

    private static final ZoneId ET_ZONE = ZoneId.of("America/New_York");
    private static final LocalTime MARKET_OPEN = LocalTime.of(9, 30);
    private static final LocalTime MARKET_CLOSE = LocalTime.of(16, 0);
    private static final LocalTime PRE_MARKET_OPEN = LocalTime.of(4, 0);
    private static final LocalTime AFTER_HOURS_CLOSE = LocalTime.of(20, 0);

    public static boolean isMarketOpen() {
        if (EnvConfig.getInstance().isMarketHoursOverride()) {
            return true;
        }
        ZonedDateTime now = ZonedDateTime.now(ET_ZONE);
        DayOfWeek day = now.getDayOfWeek();
        if (day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY) {
            return false;
        }
        LocalTime time = now.toLocalTime();
        return !time.isBefore(MARKET_OPEN) && time.isBefore(MARKET_CLOSE);
    }

    public static boolean isPreMarket() {
        ZonedDateTime now = ZonedDateTime.now(ET_ZONE);
        LocalTime time = now.toLocalTime();
        return !time.isBefore(PRE_MARKET_OPEN) && time.isBefore(MARKET_OPEN);
    }

    public static boolean isAfterHours() {
        ZonedDateTime now = ZonedDateTime.now(ET_ZONE);
        LocalTime time = now.toLocalTime();
        return !time.isBefore(MARKET_CLOSE) && time.isBefore(AFTER_HOURS_CLOSE);
    }

    public static String getAllowedOrderType() {
        if (isMarketOpen()) {
            return "MARKET";
        }
        return "AMO";
    }
}

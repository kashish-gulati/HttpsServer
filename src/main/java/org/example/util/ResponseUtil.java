package org.example.util;

import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.Map;

import static org.example.util.DateTimeUtil.RFC_1123_DATE_TIME_FORMATTER;

public class ResponseUtil {
    public static Map<String,String> getBasicHeaders(){
        return Map.of("Content-Length","0",
                "Connection","close",
                "Date", RFC_1123_DATE_TIME_FORMATTER.format(ZonedDateTime.now(ZoneOffset.UTC)));
    }

    public static Map<String,String> getBasicHeaders(String body){
        return Map.of("Content-Length",""+body.length(),
                "Connection","close",
                "Date", RFC_1123_DATE_TIME_FORMATTER.format(ZonedDateTime.now(ZoneOffset.UTC)));
    }
}

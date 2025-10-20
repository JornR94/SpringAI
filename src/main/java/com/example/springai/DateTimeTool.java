package com.example.springai;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.context.i18n.LocaleContextHolder;

import java.time.LocalDateTime;
import java.time.ZoneId;

public class DateTimeTool {

    @Tool(description = "Get the current date and time based on the given zoneId, provided in IANA format")
    String getCurrentDateTime(String zoneIdString) {
        IO.println("DateTimeTool: Getting local date time for zone ID %s".formatted(zoneIdString));
        try {
            ZoneId zoneId = ZoneId.of(zoneIdString.trim());
            return LocalDateTime.now().atZone(zoneId).toString();
        } catch (Exception e) {
            ZoneId zoneId = LocaleContextHolder.getTimeZone().toZoneId();
            IO.println("DateTimeTool: Error parsing zoneId. Getting local date time using default zone: %s".formatted(zoneId));
            return LocalDateTime.now().atZone(LocaleContextHolder.getTimeZone().toZoneId()).toString();
        }
    }

}

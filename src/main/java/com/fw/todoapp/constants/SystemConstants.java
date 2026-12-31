package com.fw.todoapp.constants;

import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class SystemConstants {

  public static final String SYSTEM = "SYSTEM";
  public static final String OK = "OK";
  public static final DateTimeFormatter DATE_TIME_FORMATTER =
      DateTimeFormatter.ofPattern("EEE, dd MMM yyyy HH:mm z");
  public static final ZoneId ZONE_JAKARTA = ZoneId.of("Asia/Jakarta");
}

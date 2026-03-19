package se.telenor.posimplification.domain.model.ProductOrder.enums;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.time.ZoneId;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class OrderDateTimeConstants {

  public static final String DATE_TIME_PATTERN = "yyyy-MM-dd'T'HH:mm:ss[.SSS][XXX]";

  public static final ZoneId EUROPE_STOCKHOLM_ZONE_ID = ZoneId.of("Europe/Stockholm");

}
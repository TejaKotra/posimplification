package se.telenor.posimplification.constants;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class LogConstants {

  public static final String MESSAGE_ID = "messageId";
  public static final String MESSAGE_TIMESTAMP = "messageTimestamp";


  public static final String TRACE_ID = "trace.id";
  public static final String SPAN_ID = "span.id";

  public static final String FLOW_TYPE_KEY = "flowType";
  public static final String FLOW_TYPE_LEGACY = "legacyFlow";



}

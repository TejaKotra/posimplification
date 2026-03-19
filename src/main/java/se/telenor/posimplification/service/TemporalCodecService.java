package se.telenor.posimplification.service;

import io.temporal.payload.codec.PayloadCodec;

public interface TemporalCodecService extends PayloadCodec {

  String decodedPayloads(String payloads);
}

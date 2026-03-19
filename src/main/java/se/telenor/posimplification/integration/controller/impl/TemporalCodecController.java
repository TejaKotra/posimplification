package se.telenor.posimplification.integration.controller.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RestController;
import se.telenor.posimplification.integration.controller.TemporalCodecAPI;
import se.telenor.posimplification.service.TemporalCodecService;


@Slf4j
@RestController
@RequiredArgsConstructor
public class TemporalCodecController implements TemporalCodecAPI {

  private final TemporalCodecService temporalCodecService;

  @Override
  public String decode(String payloads) {
    return temporalCodecService.decodedPayloads(payloads);
  }
}

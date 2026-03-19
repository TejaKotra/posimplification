package se.telenor.posimplification.integration.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.*;

@RequestMapping(path = "/v1")
public interface TemporalCodecAPI {

  @Operation(description = "This will be used by temporal server to decode the payloads")
  @CrossOrigin(origins = {"http://localhost:8080", "https://cloud.temporal.io"},
      methods = {RequestMethod.POST, RequestMethod.OPTIONS})
  @PostMapping("/decode")
  String decode(@RequestBody String payloads);
}
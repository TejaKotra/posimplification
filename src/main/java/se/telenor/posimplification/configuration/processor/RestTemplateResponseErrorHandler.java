package se.telenor.posimplification.configuration.processor;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.web.client.DefaultResponseErrorHandler;
import org.springframework.web.client.HttpServerErrorException;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class RestTemplateResponseErrorHandler extends DefaultResponseErrorHandler {

  protected static final String STATUS_TEXT =
          "External API responded with the following error: ";

  @Override
  public void handleError(ClientHttpResponse response) throws IOException {
    HttpStatusCode statusCode = response.getStatusCode();

    if (statusCode.is5xxServerError()) {
      byte[] responseBody = getResponseBody(response);
      String responseMessage = new String(responseBody, StandardCharsets.UTF_8);

      throw new HttpServerErrorException(
              statusCode,
              STATUS_TEXT + responseMessage,
              response.getHeaders(),
              responseBody,
              getCharset(response)
      );
    }
    super.handleError(response);
  }
}

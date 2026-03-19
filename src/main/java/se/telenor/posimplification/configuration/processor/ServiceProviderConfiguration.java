package se.telenor.posimplification.configuration.processor;

import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.Nulls;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.PropertySourcesPlaceholderConfigurer;
import org.springframework.core.env.Environment;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.http.converter.json.Jackson2ObjectMapperBuilder;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import se.telenor.posimplification.service.TraceSupplier;

import java.time.Clock;
import java.time.Duration;
import java.util.List;


@Configuration
public class ServiceProviderConfiguration {

  @Value("${service.rest.template.read.timeout.seconds}")
  private Integer readTimeoutInSeconds;

  @Value("${service.rest.template.connect.timeout.seconds}")
  private Integer connectTimeoutInSeconds;

  @Value("${service.version}")
  private String version;

  @Value("${fmc.order.email}")
  private String emailFmcOrder;

  @Value("${spring.application.name}")
  private String applicationName;

  private static final String FMC_ORDER_NAME = "FMC Order";

  @Bean
  public OpenAPI apiDoc(Environment env) {
    var activeProfiles = String.join(",", env.getActiveProfiles());
    var contact = new Contact().email(emailFmcOrder).name(FMC_ORDER_NAME);
    var info = new Info().title(applicationName).version(version + " - " + activeProfiles).contact(contact);

    return new OpenAPI().info(info);
  }

  @Bean
  public WebMvcConfigurer corsConfigurer() {
    return new WebMvcConfigurer() {
      @Override
      public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**").allowedMethods("POST", "GET", "PUT", "OPTIONS");
      }
    };
  }

  @Bean
  public RestTemplate restTemplate(ObjectMapper objectMapper,
                                   RequestLogger requestLogger,
                                   TraceSupplier traceSupplier) {

    var messageConverter = new MappingJackson2HttpMessageConverter();
    messageConverter.setPrettyPrint(false);
    messageConverter.setObjectMapper(objectMapper);

    CloseableHttpClient httpClient = HttpClients.custom().build();

    var requestFactory = new HttpComponentsClientHttpRequestFactory(httpClient);


      // timeouts (milliseconds)
    requestFactory.setConnectTimeout((int) Duration.ofSeconds(connectTimeoutInSeconds).toMillis());
    requestFactory.setReadTimeout((int) Duration.ofSeconds(readTimeoutInSeconds).toMillis());

    return new RestTemplateBuilder()
            .requestFactory(() -> requestFactory)
            .interceptors(new HeaderRequestInterceptor(requestLogger, traceSupplier))
            .errorHandler(new RestTemplateResponseErrorHandler())
            .additionalMessageConverters(messageConverter)
            .build();
  }




  @Bean
  public ObjectMapper objectMapper(Jackson2ObjectMapperBuilder builder) {
    var objectMapper = builder.build();
    objectMapper.configOverride(List.class).setSetterInfo(JsonSetter.Value.forValueNulls(Nulls.AS_EMPTY));
    return objectMapper;
  }

  @Bean
  public Clock clock() {
    return Clock.systemDefaultZone();
  }

  /**@Bean
  @Scope(value = SCOPE_REQUEST, proxyMode = TARGET_CLASS)
  public SecurityContext securityContext() {
    var reqAttributes = RequestContextHolder.getRequestAttributes();
    if (reqAttributes == null) {
      throw new BeanCreationException(
          "Could not create SecurityContext due to not being able to find the HttpRequest");
    }
    HttpServletRequest request = ((ServletRequestAttributes) reqAttributes).getRequest();
    return new SecurityContextImpl(request);
  }**/

  @Bean
  public static PropertySourcesPlaceholderConfigurer propertySourcesPlaceholderConfigurer() {
    PropertySourcesPlaceholderConfigurer propertySourcesPlaceholderConfigurer = new PropertySourcesPlaceholderConfigurer();
    propertySourcesPlaceholderConfigurer.setIgnoreUnresolvablePlaceholders(true);
    return propertySourcesPlaceholderConfigurer;
  }

}

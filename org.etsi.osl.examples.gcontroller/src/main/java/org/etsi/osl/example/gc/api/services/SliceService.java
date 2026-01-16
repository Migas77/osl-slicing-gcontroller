package org.etsi.osl.example.gc.api.services;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.etsi.osl.example.gc.api.models.openapi.NetworkSliceCreate;
import org.etsi.osl.example.gc.api.models.openapi.ProductOrder;
import org.etsi.osl.example.gc.api.models.openapi.ResponseWrapperProductOrder;
import org.openapitools.jackson.nullable.JsonNullableModule;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.codec.json.Jackson2JsonDecoder;
import org.springframework.http.codec.json.Jackson2JsonEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class SliceService {

  private static final Logger logger = LoggerFactory.getLogger("org.etsi.osl.example.gc");

  private final WebClient client;


  public SliceService(WebClient.Builder webClientBuilder, @Value("${SLICE_MANAGER_URL}") String sliceServiceUrl) {
    this.client = webClientBuilder
      .baseUrl(sliceServiceUrl)
      .codecs(configurer -> {
        configurer.defaultCodecs().jackson2JsonEncoder(
          new Jackson2JsonEncoder(
            new ObjectMapper()
              .registerModule(
                new JsonNullableModule()
              )
              .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
            // test if this .fail on unknown properties is needed
          )
        );

        configurer.defaultCodecs().jackson2JsonDecoder(
          new Jackson2JsonDecoder(
            new ObjectMapper()
              .registerModule(
                new JsonNullableModule()
              )
              .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
          )
        );
      })
      .build();
  }

  public ProductOrder createSlice(NetworkSliceCreate networkSliceCreate) {
    return client
      .post()
      .uri("/productOrder/post")
      .contentType(MediaType.APPLICATION_JSON)
      .body(Mono.just(networkSliceCreate), NetworkSliceCreate.class)
      .exchangeToMono(response -> {
        HttpStatusCode statusCode = response.statusCode();

        if (statusCode == HttpStatus.CREATED) {
          return response.bodyToMono(ResponseWrapperProductOrder.class);
        }
        else if (statusCode == HttpStatus.UNPROCESSABLE_ENTITY) {
          return response
            .bodyToMono(String.class)
            .doOnNext(body -> logger.info("Response body: " + body))
            .then(Mono.error(new RuntimeException("Unprocessable entity")));
        }
        return Mono.error(new RuntimeException("Failed to create product order"));
      })
      .map(ResponseWrapperProductOrder::getData)
      .block();
  }

  public void test() {
    logger.info("my beautiful test");
    return;
  }





}

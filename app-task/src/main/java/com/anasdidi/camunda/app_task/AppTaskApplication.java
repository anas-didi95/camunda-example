/* (C) Anas Juwaidi Bin Mohd Jeffry. All rights reserved. */
package com.anasdidi.camunda.app_task;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.camunda.bpm.client.ExternalTaskClient;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AppTaskApplication {

  public static void main(String[] args) {
    SpringApplication.run(AppTaskApplication.class, args);
  }

  @Bean
  ExternalTaskClient taskClient() {
    return ExternalTaskClient.create()
        .baseUrl("http://localhost:8080/engine-rest")
        .asyncResponseTimeout(1000)
        .build();
  }

  @Bean
  ObjectMapper objectMapper() {
    var objectMapper = new ObjectMapper().findAndRegisterModules();
    return objectMapper;
  }
}

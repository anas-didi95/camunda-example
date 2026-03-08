/* (C) Anas Juwaidi Bin Mohd Jeffry. All rights reserved. */
package com.anasdidi.camunda.app_task.invoice.config;

import com.anasdidi.camunda.app_task.invoice.service.InvoiceService;
import jakarta.annotation.PostConstruct;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.client.ExternalTaskClient;
import org.springframework.context.annotation.Configuration;
import org.springframework.util.StringUtils;

@Configuration
@RequiredArgsConstructor
@Slf4j
public class InvoiceConfig {

  private final ExternalTaskClient client;
  private final Set<InvoiceService> serviceSet;

  @PostConstruct
  void setupInvoiceTask() {
    for (var service : serviceSet) {
      if (!StringUtils.hasText(service.getTopicName())) {
        log.warn("No topic setup...{}", service.getClass().getSimpleName());
        continue;
      }

      try {
        client.subscribe(service.getTopicName()).handler(service.handle()).open();
      } catch (Exception e) {
        log.error("Fail to subscribe to topic! {}", service.getTopicName());
        log.error("", e);
      }
    }

    // subscribe to the topic
    /*client
    .subscribe("invoiceCreator")
    .handler(
        (externalTask, externalTaskService) -> {

          // instantiate an invoice object
          var invoice = InvoiceDTO.builder().id("A123").build();

          // create an object typed variable with the serialization format XML
          var invoiceValue =
              ClientValues.objectValue(invoice)
                  .serializationDataFormat(SerializationDataFormats.JSON)
                  .create();

          // add the invoice object and its id to a map
          Map<String, Object> variables = new HashMap<>();
          variables.put("invoiceId", invoice.id());
          variables.put("invoice", invoiceValue);

          // select the scope of the variables
          boolean isRandomSample = Math.random() <= 0.5;
          if (isRandomSample) {
            externalTaskService.complete(externalTask, variables);
          } else {
            externalTaskService.complete(externalTask, null, variables);
          }

          System.out.println(
              "The External Task " + externalTask.getId() + " has been completed!");
        })
    .open();*/

    /*client
    .subscribe("invoiceArchiver")
    .handler(
        (externalTask, externalTaskService) -> {
          TypedValue typedInvoice = externalTask.getVariableTyped("invoice");
          var invoice = objectMapper.convertValue(typedInvoice.getValue(), InvoiceDTO.class);
          System.out.println("Invoice on process scope archived: " + invoice);
          externalTaskService.complete(externalTask);
        })
    .open();*/
  }
}

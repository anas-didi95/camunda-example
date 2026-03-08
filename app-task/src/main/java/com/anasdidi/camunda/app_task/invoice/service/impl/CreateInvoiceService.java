/* (C) Anas Juwaidi Bin Mohd Jeffry. All rights reserved. */
package com.anasdidi.camunda.app_task.invoice.service.impl;

import com.anasdidi.camunda.app_task.invoice.dto.InvoiceDTO;
import com.anasdidi.camunda.app_task.invoice.service.InvoiceService;
import java.util.HashMap;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.client.task.ExternalTask;
import org.camunda.bpm.client.task.ExternalTaskService;
import org.camunda.bpm.client.variable.ClientValues;
import org.camunda.bpm.engine.variable.Variables.SerializationDataFormats;
import org.springframework.stereotype.Service;

@Service
@Slf4j
class CreateInvoiceService extends InvoiceService {

  @Override
  public String getTopicName() {
    return "invoiceCreator";
  }

  @Override
  protected void process(ExternalTask externalTask, ExternalTaskService externalTaskService) {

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

    log.info("The External Task " + externalTask.getId() + " has been completed!");
  }
}

/* (C) Anas Juwaidi Bin Mohd Jeffry. All rights reserved. */
package com.anasdidi.camunda.app_task.invoice.service.impl;

import com.anasdidi.camunda.app_task.invoice.dto.InvoiceDTO;
import com.anasdidi.camunda.app_task.invoice.service.InvoiceService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.client.task.ExternalTask;
import org.camunda.bpm.client.task.ExternalTaskService;
import org.camunda.bpm.engine.variable.value.TypedValue;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
class ArchiveInvoiceService extends InvoiceService {

  private final ObjectMapper objectMapper;

  @Override
  public String getTopicName() {
    return "invoiceArchiver";
  }

  @Override
  protected void process(ExternalTask externalTask, ExternalTaskService externalTaskService) {
    TypedValue typedInvoice = externalTask.getVariableTyped("invoice");
    var invoice = objectMapper.convertValue(typedInvoice.getValue(), InvoiceDTO.class);
    log.info("Invoice on process scope archived: " + invoice);
    externalTaskService.complete(externalTask);
  }
}

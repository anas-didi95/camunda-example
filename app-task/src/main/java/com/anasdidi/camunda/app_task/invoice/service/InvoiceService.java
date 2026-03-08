/* (C) Anas Juwaidi Bin Mohd Jeffry. All rights reserved. */
package com.anasdidi.camunda.app_task.invoice.service;

import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.client.task.ExternalTask;
import org.camunda.bpm.client.task.ExternalTaskHandler;
import org.camunda.bpm.client.task.ExternalTaskService;

@Slf4j
public abstract class InvoiceService {

  public abstract String getTopicName();

  protected abstract void process(
      ExternalTask externalTask, ExternalTaskService externalTaskService);

  public final ExternalTaskHandler handle() {
    return (externalTask, externalTaskService) -> {
      var startTime = System.currentTimeMillis();

      log.info("START...");
      process(externalTask, externalTaskService);
      log.info("END...{}ms", System.currentTimeMillis() - startTime);
    };
  }
}

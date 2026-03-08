/* (C) Anas Juwaidi Bin Mohd Jeffry. All rights reserved. */
package com.anasdidi.camunda.app_task.invoice.controller.impl;

import com.anasdidi.camunda.app_task.invoice.controller.InvoiceController;
import java.time.LocalDateTime;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/invoice/v1")
class InvoiceControllerV1 implements InvoiceController {

  @Override
  public String helloWorld() {
    return "Hello world, time now is %s".formatted(LocalDateTime.now());
  }
}

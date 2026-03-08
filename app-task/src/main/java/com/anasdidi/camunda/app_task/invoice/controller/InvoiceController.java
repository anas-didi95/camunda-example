/* (C) Anas Juwaidi Bin Mohd Jeffry. All rights reserved. */
package com.anasdidi.camunda.app_task.invoice.controller;

import org.springframework.web.bind.annotation.GetMapping;

public interface InvoiceController {

  @GetMapping("/hello-world")
  String helloWorld();
}

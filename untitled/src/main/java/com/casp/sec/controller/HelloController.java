package com.casp.sec.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Hamid Khatami(khatami@caspco.ir)
 * @version 1.0 2026.0222
 * @since 1.0
 */
@RestController
public class HelloController {

  @GetMapping("/hello")
  public String hello() {
    return "Hello World";
  }
}

package org.chisty.azure.spring.example.demo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/greetings")
public class GreetingsController {

    @GetMapping("/v1/hello")
    public ResponseEntity<String> greet() {
        return ResponseEntity.ok("Hello from Azure Spring Boot Application!");
    }
}

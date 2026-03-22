package com.devops.app;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;
import java.util.HashMap;

@RestController
public class HealthController {

    @GetMapping("/")
    public Map<String, String> home() {
        Map<String, String> response = new HashMap<>();
        response.put("app", "DevOps Portfolio App");
        response.put("author", "Elaparthi Kiran Teja");
        response.put("status", "running");
        response.put("version", "1.0.0");
        return response;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "UP");
        return response;
    }

    @GetMapping("/info")
    public Map<String, String> info() {
        Map<String, String> response = new HashMap<>();
        response.put("stack", "Spring Boot + Docker + Kubernetes + AWS");
        response.put("ci_cd", "Jenkins + Maven");
        response.put("iac", "Terraform");
        response.put("monitoring", "Prometheus + Grafana");
        return response;
    }
}

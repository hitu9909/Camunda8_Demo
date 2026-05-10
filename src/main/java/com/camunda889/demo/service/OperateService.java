package com.camunda889.demo.service;

import com.fasterxml.jackson.databind.JsonNode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.HashMap;
import java.util.Map;

@Service
@Slf4j
public class OperateService {

    private final WebClient webClient;

    public OperateService(@Value("${camunda.operate.base-url}") String baseUrl) {
        log.info("Initializing OperateService with base URL: {}", baseUrl);
        this.webClient = WebClient.builder()
                .baseUrl(baseUrl)
                .build();
        log.info("OperateService initialized successfully");
    }

    public JsonNode searchProcessInstances(ProcessInstanceSearchRequest req) {
        log.info("Starting process instance search with request: {}", req);
        
        // Build Operate search payload (keep only non-null fields)
        Map<String, Object> body = new HashMap<>();

        if (req.processDefinitionKey() != null) {
            body.put("processDefinitionKey", req.processDefinitionKey());
            log.debug("Adding processDefinitionKey filter: {}", req.processDefinitionKey());
        }
        if (req.processDefinitionId() != null) {
            body.put("processDefinitionId", req.processDefinitionId());
            log.debug("Adding processDefinitionId filter: {}", req.processDefinitionId());
        }
        if (req.bpmnProcessId() != null) {
            body.put("bpmnProcessId", req.bpmnProcessId());
            log.debug("Adding bpmnProcessId filter: {}", req.bpmnProcessId());
        }
        if (req.state() != null) {
            body.put("state", req.state());                 // e.g. "ACTIVE", "COMPLETED"
            log.debug("Adding state filter: {}", req.state());
        }
        if (req.incident() != null) {
            body.put("incident", req.incident());
            log.debug("Adding incident filter: {}", req.incident());
        }
        if (req.tenantId() != null) {
            body.put("tenantId", req.tenantId());
            log.debug("Adding tenantId filter: {}", req.tenantId());
        }

        log.info("Built request body for Operate API: {}", body);
        log.info("Making POST request to /v1/process-instances/search");
        
        try {
            JsonNode result = webClient.post()
                    .uri("/v1/process-instances/search")
                    .contentType(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .bodyValue(body)
                    .retrieve()
                    .bodyToMono(JsonNode.class)
                    .block();
            
            log.info("Successfully received response from Operate API");
            log.debug("Response JSON: {}", result);
            
            if (result != null && result.has("totalItems")) {
                log.info("Found {} process instances", result.get("totalItems").asInt());
            }
            
            return result;
        } catch (Exception e) {
            log.error("Error occurred while searching process instances", e);
            throw e;
        }
    }
}

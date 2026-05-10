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
public class TaskListService {

    private final WebClient webClient;

    public TaskListService(@Value("${camunda.tasklist.base-url}") String baseUrl) {
        log.info("Initializing TaskListService with base URL: {}", baseUrl);
        this.webClient = WebClient.builder()
                .baseUrl(baseUrl)
                .build();
        log.info("TaskListService initialized successfully");
    }

    public JsonNode searchTasks(TasklistSearchRequest req) {
        log.info("Starting task search with request: {}", req);
        
        // Build Tasklist search payload (keep only non-null fields)
        Map<String, Object> body = new HashMap<>();

        if (req.state() != null) {
            body.put("state", req.state());                 // e.g. "CREATED"
            log.debug("Adding state filter: {}", req.state());
        }
        if (req.assignee() != null) {
            body.put("assignee", req.assignee());
            log.debug("Adding assignee filter: {}", req.assignee());
        }
        if (req.assigned() != null) {
            body.put("assigned", req.assigned());
            log.debug("Adding assigned filter: {}", req.assigned());
        }
        if (req.processInstanceKey() != null) {
            body.put("processInstanceKey", req.processInstanceKey());
            log.debug("Adding processInstanceKey filter: {}", req.processInstanceKey());
        }

        log.info("Built request body for Tasklist API: {}", body);
        log.info("Making POST request to /v1/tasks/search");
        
        try {
            JsonNode result = webClient.post()
                    .uri("/v1/tasks/search")
                    .contentType(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .bodyValue(body)
                    .retrieve()
                    .bodyToMono(JsonNode.class)
                    .block();
            
            log.info("Successfully received response from Tasklist API");
            log.debug("Response JSON: {}", result);
            
            if (result != null && result.has("totalItems")) {
                log.info("Found {} tasks", result.get("totalItems").asInt());
            }
            
            return result;
        } catch (Exception e) {
            log.error("Error occurred while searching tasks", e);
            throw e;
        }
    }

    public JsonNode claimTask(TaskOperationRequest req) {
        log.info("Starting claim task operation for taskId: {}", req.taskId());
        log.info("Assignee: {}", req.assignee());
        
        // Build claim task payload
        Map<String, Object> body = new HashMap<>();
        body.put("assignee", req.assignee());

        log.info("Built claim request body: {}", body);
        log.info("Making POST request to /v1/tasks/{}/claim", req.taskId());
        
        try {
            JsonNode result = webClient.post()
                    .uri("/v1/tasks/{taskId}/claim", req.taskId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .bodyValue(body)
                    .retrieve()
                    .bodyToMono(JsonNode.class)
                    .block();
            
            log.info("Successfully claimed task {}", req.taskId());
            log.debug("Claim response: {}", result);
            
            return result;
        } catch (Exception e) {
            log.error("Error occurred while claiming task {}", req.taskId(), e);
            throw e;
        }
    }

    public JsonNode completeTask(TaskOperationRequest req) {
        log.info("Starting complete task operation for taskId: {}", req.taskId());
        if (req.variables() != null) {
            log.info("Variables to complete task: {}", req.variables());
        }
        
        // Build complete task payload
        Map<String, Object> body = new HashMap<>();
        if (req.variables() != null) {
            body.put("variables", req.variables());
        }

        log.info("Built complete request body: {}", body);
        log.info("Making POST request to /v1/tasks/{}/complete", req.taskId());
        
        try {
            JsonNode result = webClient.post()
                    .uri("/v1/tasks/{taskId}/complete", req.taskId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .bodyValue(body)
                    .retrieve()
                    .bodyToMono(JsonNode.class)
                    .block();
            
            log.info("Successfully completed task {}", req.taskId());
            log.debug("Complete response: {}", result);
            
            return result;
        } catch (Exception e) {
            log.error("Error occurred while completing task {}", req.taskId(), e);
            throw e;
        }
    }
}

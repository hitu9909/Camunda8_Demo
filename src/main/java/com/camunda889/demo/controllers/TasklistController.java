package com.camunda889.demo.controllers;

import com.camunda889.demo.service.TaskListService;
import com.camunda889.demo.service.TasklistSearchRequest;
import com.camunda889.demo.service.TaskOperationRequest;
import com.fasterxml.jackson.databind.JsonNode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;


@RestController
@RequestMapping("/tasklist")
@Slf4j
public class TasklistController {

    @Autowired
    private TaskListService taskListService;

    @PostMapping("/searchTasks")
    public ResponseEntity<JsonNode> searchTasks(@RequestBody TasklistSearchRequest req) {
        log.info("Inside TasklistController searchTasks with request: {}", req);
        
        JsonNode result = taskListService.searchTasks(req);
        
        log.info("Tasklist search result: {}", result);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/claimTask")
    public ResponseEntity<JsonNode> claimTask(@RequestBody TaskOperationRequest req) {
        log.info("Inside TasklistController claimTask with request: {}", req);
        
        JsonNode result = taskListService.claimTask(req);
        
        log.info("Task claim result: {}", result);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/completeTask")
    public ResponseEntity<JsonNode> completeTask(@RequestBody TaskOperationRequest req) {
        log.info("Inside TasklistController completeTask with request: {}", req);
        
        JsonNode result = taskListService.completeTask(req);
        
        log.info("Task complete result: {}", result);
        return ResponseEntity.ok(result);
    }
}

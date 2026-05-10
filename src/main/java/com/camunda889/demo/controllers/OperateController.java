package com.camunda889.demo.controllers;

import com.camunda889.demo.service.OperateService;
import com.camunda889.demo.service.ProcessInstanceSearchRequest;
import com.fasterxml.jackson.databind.JsonNode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/operate/v2")
@Slf4j
public class OperateController {

    @Autowired
    private OperateService operateService;

    @PostMapping("/process-instances/search")
    public ResponseEntity<JsonNode> searchProcessInstances(@RequestBody ProcessInstanceSearchRequest req) {
        log.info("Received request to search process instances");
        log.info("Request endpoint: POST /operate/v2/process-instances/search");
        log.debug("Request body: {}", req);
        
        try {
            log.info("Delegating to OperateService for process instance search");
            JsonNode result = operateService.searchProcessInstances(req);
            
            log.info("Successfully processed process instance search request");
            if (result != null) {
                log.debug("Response status: OK, response type: JsonNode");
                if (result.has("totalItems")) {
                    log.info("Returning response with {} total items", result.get("totalItems").asInt());
                }
            } else {
                log.warn("Received null result from OperateService");
            }
            
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            log.error("Error occurred in OperateController while searching process instances", e);
            log.error("Request that caused error: {}", req);
            throw e;
        }
    }
}

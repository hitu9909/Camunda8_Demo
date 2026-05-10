package com.camunda889.demo.service;

/**
 * Request body for process instance search via Operate API.
 *
 * Example:
 * {
 *   "processDefinitionKey": 2251799813685248,
 *   "bpmnProcessId": "my-process",
 *   "state": "ACTIVE"
 * }
 */
public record ProcessInstanceSearchRequest(
    Long processDefinitionKey,
    String processDefinitionId,
    String bpmnProcessId,
    String state,
    Boolean incident,
    String tenantId
) {
}

package com.camunda889.demo.service;

/**
 * Request body for task operations (claim/complete).
 *
 * Example for claim:
 * {
 *   "taskId": "2251799813685248",
 *   "assignee": "demo"
 * }
 *
 * Example for complete:
 * {
 *   "taskId": "2251799813685248",
 *   "variables": {
 *     "approved": true,
 *     "comment": "Approved by manager"
 *   }
 * }
 */
public record TaskOperationRequest(
    String taskId,
    String assignee,  // Used for claim operation
    java.util.Map<String, Object> variables  // Used for complete operation
) {
}

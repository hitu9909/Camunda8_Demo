package com.camunda889.demo.controllers;

/**
 * Request body for process instance search.
 *
 * Example:
 * {
 *   "filter": {
 *     "bpmnProcessId": "my-process"
 *   }
 * }
 */
public record QueryProcessInstance(ProcessInstanceFilterDto filter) {

	public record ProcessInstanceFilterDto(String bpmnProcessId) {
	}
}

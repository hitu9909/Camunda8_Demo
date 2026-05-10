package com.camunda889.demo.controllers;

import io.camunda.client.api.search.response.ProcessInstance;
import io.camunda.client.api.search.response.SearchResponse;

import java.util.List;

/**
 * Minimal DTO for returning Camunda process instance search results.
 */
public record ResultsProcessInstance(long total, List<ProcessInstance> items) {

	public static ResultsProcessInstance from(SearchResponse<ProcessInstance> response) {
		if (response == null) {
			return new ResultsProcessInstance(0, List.of());
		}
		// API exposes these in Camunda 8 Java client search response.
		return new ResultsProcessInstance(response.page().totalItems(), response.items());
	}
}

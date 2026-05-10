package com.camunda889.demo.service;

public record TasklistSearchRequest(
    String state,
    String assignee,
    Boolean assigned,
    Long processInstanceKey
) {}

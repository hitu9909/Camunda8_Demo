package com.camunda889.demo.controllers;

/**
 * Minimal generic API response wrapper.
 */
public record GenericResponse<T>(T data) {
}

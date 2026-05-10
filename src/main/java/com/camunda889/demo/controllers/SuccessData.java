package com.camunda889.demo.controllers;

/**
 * Minimal success envelope.
 */
public record SuccessData<T>(boolean success, T result) {
}

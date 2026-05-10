package com.camunda889.demo.workers;

import io.camunda.client.annotation.JobWorker;
import io.camunda.client.api.response.ActivatedJob;
import io.camunda.client.api.worker.JobClient;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class CamundaWorker {

    @JobWorker(name = "recordInfoCustNoWorker", type = "recordInfoCustNoWorker", autoComplete = false)
    public void recordInfoCustNoMemberWorker(ActivatedJob job, JobClient client) {
        try {
            // Business logic - add your custom logic here
            // Example: validate customer information
            String customerNo = (String) job.getVariablesAsMap().get("customerNo");
            
            if (customerNo == null || customerNo.isEmpty()) {
                // Throw Camunda error with errorCode "customerNotFoundError"
                client.newThrowErrorCommand(job)
                    .errorCode("customerNotFoundError")
                    .errorMessage("Customer not found with provided customer number")
                    .send();
                return;
            }
            
            // Your business logic continues here...
            // If successful, complete the job
            client.newCompleteCommand(job).variables(job.getVariables()).send();
        } catch (Exception e) {
            // Handle unexpected errors and throw Camunda error
            try {
                client.newThrowErrorCommand(job)
                    .errorCode("customerNotFoundError")
                    .errorMessage("Error processing customer: " + e.getMessage())
                    .send();
            } catch (Exception throwException) {
                log.error("Failed to throw Camunda error", throwException);
            }
        } finally {
            MDC.clear();
        }
    }
}

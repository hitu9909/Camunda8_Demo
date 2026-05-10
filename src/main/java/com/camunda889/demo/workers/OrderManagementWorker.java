package com.camunda889.demo.workers;

import io.camunda.client.CamundaClient;
import io.camunda.client.annotation.JobWorker;
import io.camunda.client.api.response.ActivatedJob;
import io.camunda.client.api.worker.JobClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
@Slf4j
public class OrderManagementWorker {

    @Autowired
    CamundaClient client; //instead of ZeebeClient, CamundaClient is used for Camunda 8.8+ versions

    //TODO check @JobHandler instead of @JobWorker.
    //in 8.8+ versions @JobWorker is moved to new package : import io.camunda.client.annotation.JobWorker;
    @JobWorker(name = "orderBookingWorker", type = "orderBookingWorker", autoComplete = false)
    public void orderBookingWorker(ActivatedJob job, JobClient client){
        //in 8.8+ versions ActivatedJob and JobClient are moved to new package : import io.camunda.client.api.response.ActivatedJob;
        //import io.camunda.client.api.worker.JobClient;
        // Merge existing variables and set the exact correlation variable expected by BPMN
        Map<String, Object> variables = new HashMap<>(job.getVariablesAsMap());
        variables.put("correlationKey", "ORD-123"); // ensure this matches BPMN correlation key variable name

        log.info("In orderBookingWorker, setting correlationKey={}", variables.get("correlationKey"));
        client
            .newCompleteCommand(job.getKey())
            .variables(variables)
            .send()
            .join();
    }
}

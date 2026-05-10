package com.camunda889.demo.controllers;

import io.camunda.client.CamundaClient;
import io.camunda.zeebe.client.ZeebeClient;
import io.camunda.zeebe.client.api.response.ProcessInstanceEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/camundaProc")
@Slf4j
public class ProcessController {

    @Autowired
    ZeebeClient zeebeClient;

    //@Autowired
    //CamundaClient camundaClient;

    @GetMapping("/startProcessInstance/{procId}")
    public ProcessInstanceEvent startProcessInstance(@PathVariable String procId){

        ProcessInstanceEvent procInst = zeebeClient.newCreateInstanceCommand().bpmnProcessId(procId).latestVersion().send().join();
        log.info("Process started successfully");

        return procInst;
    }

    // Start a process instance with variables (including correlation key)
    @PostMapping("/start")
    public ProcessInstanceEvent startWithVariables(@RequestParam String processId,
                                                   @RequestBody(required = false) Map<String, Object> variables) {
        if (variables == null) {
            variables = Map.of();
        }
        var event = zeebeClient
                .newCreateInstanceCommand()
                .bpmnProcessId(processId)
                .latestVersion()
                .variables(variables)
                .send()
                .join();
        log.info("Process '{}' started with variables: {} | instanceKey: {}", processId, variables, event.getProcessInstanceKey());
        return event;
    }
}

package com.camunda889.demo.listners;

import io.camunda.zeebe.client.ZeebeClient;
import io.camunda.zeebe.client.api.response.PublishMessageResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Map;

@Service
@Slf4j
public class ReceiveMessage {

    private final ZeebeClient client;

    public ReceiveMessage(ZeebeClient client) {
        this.client = client;
    }

    /**
     * Publish a BPMN message to Zeebe. This will correlate to a waiting receive message task
     * when both the messageName matches the BPMN message name and the correlationKey matches
     * a variable value on the waiting process instance.
     *
     * @param messageName   BPMN message name configured on the receive message task
     * @param correlationKey Value of the correlation variable (e.g., orderId/businessKey)
     * @param variables     Optional variables to pass to the process upon correlation
     * @return message key assigned by Zeebe
     */

    public long publishMessage(String messageName, String correlationKey, Map<String, Object> variables) {
        PublishMessageResponse response = client
                .newPublishMessageCommand()
                .messageName(messageName)
                .correlationKey(correlationKey)
                .timeToLive(Duration.ofMinutes(60))
                .variables(variables == null ? Map.of() : variables)
                .send()
                .join();

        long key = response.getMessageKey();
        log.info("Message published. name={}, correlationKey={}, key={}", messageName, correlationKey, key);
        return key;
    }
}

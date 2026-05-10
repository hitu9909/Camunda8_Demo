package com.camunda889.demo.config;

import io.camunda.zeebe.client.ZeebeClient;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;

import java.io.IOException;

@Configuration
@Slf4j
public class ZeebeAutoDeployConfig {

    private final ZeebeClient zeebeClient;

    // Inject ZeebeClient so it is not null during @PostConstruct
    public ZeebeAutoDeployConfig(ZeebeClient zeebeClient) {
        this.zeebeClient = zeebeClient;
    }

    @PostConstruct
    public void deployResources() throws IOException {
        PathMatchingResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
        // Match all BPMN and DMN files in specified folders
        Resource[] resources = resolver.getResources("classpath*:/bpmnProcess/*.bpmn");
        Resource[] dmnResources = resolver.getResources("classpath*:/dmnProcess/*.dmn");

        if ((resources == null || resources.length == 0) && (dmnResources == null || dmnResources.length == 0)) {
            log.warn("No deployable resources found under /bpmnProcess or /dmnProcess");
            return;
        }

        deployWithoutTenant(resources, dmnResources);
    }

    private void deployWithoutTenant(Resource[] resources, Resource[] dmnResources) throws IOException {
        var deployCommand = zeebeClient.newDeployResourceCommand();

        if (resources != null) {
            for (Resource resource : resources) {
                try {
                    var event = deployCommand
                            .addResourceStream(resource.getInputStream(), resource.getFilename())
                            .send()
                            .join();
                    log.info("Deployed BPMN: {} | deploymentKey={}", resource.getFilename(), event.getKey());
                } catch (Exception e) {
                    log.error("Failed to deploy BPMN: {}", resource != null ? resource.getFilename() : "<null>", e);
                }
            }
        }

        if (dmnResources != null) {
            for (Resource dmnResource : dmnResources) {
                try {
                    var event = deployCommand
                            .addResourceStream(dmnResource.getInputStream(), dmnResource.getFilename())
                            .send()
                            .join();
                    log.info("Deployed DMN: {} | deploymentKey={}", dmnResource.getFilename(), event.getKey());
                } catch (Exception e) {
                    log.error("Failed to deploy DMN: {}", dmnResource != null ? dmnResource.getFilename() : "<null>", e);
                }
            }
        }
    }
}
package com.camunda889.demo.workers;

import io.camunda.client.api.response.ActivatedJob;
//import io.camunda.client.api.command.CompleteCommand;
import io.camunda.client.api.worker.JobClient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.HashMap;
import java.util.Map;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CamundaWorkerTest {

//    @Mock
//    private JobClient jobClient;
//
//    @Mock
//    private ActivatedJob activatedJob;
//
//    @Mock(answer = RETURNS_SELF)
//    private CompleteCommand completeCommand;
//
//    @Mock(answer = RETURNS_SELF)
//    private JobClient.ThrowErrorCommand throwErrorCommand;
//
//    @InjectMocks
//    private CamundaWorker camundaWorker;
//
//    @BeforeEach
//    void setUp() {
//        Map<String, Object> variables = new HashMap<>();
//        when(activatedJob.getVariablesAsMap()).thenReturn(variables);
//        when(activatedJob.getVariables()).thenReturn("{}");
//    }
//
//    @Test
//    void testRecordInfoCustNoMemberWorker_Success() {
//        // Arrange
//        Map<String, Object> variables = new HashMap<>();
//        variables.put("customerNo", "CUST123");
//        when(activatedJob.getVariablesAsMap()).thenReturn(variables);
//        when(jobClient.newCompleteCommand(any())).thenReturn(completeCommand);
//        when(completeCommand.variables(any())).thenReturn(completeCommand);
//        when(completeCommand.send()).thenReturn(null);
//
//        // Act
//        camundaWorker.recordInfoCustNoMemberWorker(activatedJob, jobClient);
//
//        // Assert
//        verify(jobClient).newCompleteCommand(activatedJob);
//        verify(completeCommand).variables(any());
//        verify(completeCommand).send();
//    }
//
//    @Test
//    void testRecordInfoCustNoMemberWorker_CustomerNotFound() {
//        // Arrange - customerNo is null or empty
//        Map<String, Object> variables = new HashMap<>();
//        variables.put("customerNo", "");
//        when(activatedJob.getVariablesAsMap()).thenReturn(variables);
//        when(jobClient.newThrowErrorCommand(any())).thenReturn(throwErrorCommand);
//        when(throwErrorCommand.send()).thenReturn(null);
//
//        // Act
//        camundaWorker.recordInfoCustNoMemberWorker(activatedJob, jobClient);
//
//        // Assert
//        verify(jobClient).newThrowErrorCommand(activatedJob);
//        verify(throwErrorCommand).send();
//        verify(jobClient, never()).newCompleteCommand(any());
//    }
//
//    @Test
//    void testRecordInfoCustNoMemberWorker_NullCustomerNo() {
//        // Arrange - customerNo is null
//        Map<String, Object> variables = new HashMap<>();
//        variables.put("customerNo", null);
//        when(activatedJob.getVariablesAsMap()).thenReturn(variables);
//        when(jobClient.newThrowErrorCommand(any())).thenReturn(throwErrorCommand);
//        when(throwErrorCommand.send()).thenReturn(null);
//
//        // Act
//        camundaWorker.recordInfoCustNoMemberWorker(activatedJob, jobClient);
//
//        // Assert
//        verify(jobClient).newThrowErrorCommand(activatedJob);
//        verify(throwErrorCommand).send();
//        verify(jobClient, never()).newCompleteCommand(any());
//    }
}

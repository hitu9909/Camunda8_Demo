# API Usage

## Base URL

Tip: The Spring Boot app runs on `server.port=8085` by default. Update `src/main/resources/application.properties` if you change the port.

`http://localhost:8085`

---

## Tasklist - Search tasks

Tip: `camunda.tasklist.base-url` must point to your Tasklist REST API (for local Camunda 8, usually `http://localhost:8082`).

POST `http://localhost:8085/tasklist/searchTasks`

```json
{
  "state": "CREATED",
  "assignee": "demo",
  "assigned": true,
  "processInstanceKey": 2251799813685248
}
```

---

## Tasklist - Claim task

Tip: Use a valid `taskId` from the search response.

POST `http://localhost:8085/tasklist/claimTask`

```json
{
  "taskId": "2251799813685248",
  "assignee": "demo"
}
```

---

## Tasklist - Complete task

Tip: Use a valid `taskId` from the search response and pass variables if needed.

POST `http://localhost:8085/tasklist/completeTask`

```json
{
  "taskId": "2251799813685248",
  "variables": {
    "approved": true,
    "comment": "Approved by manager"
  }
}
```

---

## Operate - Search process instances

Tip: `camunda.operate.base-url` must point to your Operate REST API (for local Camunda 8, usually `http://localhost:8081`).

POST `http://localhost:8085/operate/v2/process-instances/search`

```json
{
  "processDefinitionKey": 2251799813685248,
  "processDefinitionId": "2251799813685248-1",
  "bpmnProcessId": "my-process",
  "state": "ACTIVE",
  "incident": false,
  "tenantId": "<tenant-id>"
}
```

---

## Customer - Create

Tip: `customerNo` and `firstName` are required. `customerNo` must be unique.

POST `http://localhost:8085/api/customers`

```json
{
  "customerNo": "CUST-1001",
  "firstName": "Chetan",
  "lastName": "Patil",
  "email": "chetan@example.com",
  "phone": "9876543210",
  "address": "Mumbai, Maharashtra",
  "status": "ACTIVE"
}
```

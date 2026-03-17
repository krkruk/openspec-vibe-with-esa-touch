# Hello World Software - Black-Box Test Plan

## Document Information

| Field | Value |
|-------|-------|
| Document Title | Black-Box Test Plan |
| Project | Hello World Software |
| Phase | Validation & Qualification Engineering |
| Date | 2025-03-16 |
| Status | Final |

## 1. Introduction

### 1.1 Purpose

This document defines the black-box testing approach for the Hello World software. Black-box testing validates the software's external behavior without examining internal implementation details, ensuring that the Requirements Baseline (RB) is satisfied from a user and system perspective.

### 1.2 Scope

This plan covers:
- Functional black-box testing of all user-visible features
- Mission-representative scenario testing
- Performance and stress testing
- Boundary and condition testing
- Error handling and recovery testing
- Configuration and deployment testing

### 1.3 Test Approach

The black-box testing approach follows these principles:
- Test based on Requirements Baseline (RB)
- Test from end-user perspective
- Test against external interfaces only
- Use real or simulated mission-representative environments
- Validate against defined acceptance criteria

## 2. Test Environment

### 2.1 Test Configuration

| Aspect | Specification |
|--------|---------------|
| Platform | Linux/Windows/macOS |
| JDK Version | OpenJDK 11 or higher |
| Memory | 64 MB heap minimum |
| CPU | Single core minimum |
| Network | Loopback interface |
| Test Tools | JUnit 5, MockMvc, curl, Apache Bench |

### 2.2 Test Data

| Test Data Type | Content |
|----------------|----------|
| Nominal Greeting | "Hello World" |
| Empty Input | Empty string |
| Invalid Paths | Various invalid URL paths |
| Invalid Methods | POST, PUT, DELETE, PATCH |

## 3. Test Cases

### 3.1 Functional Test Cases

#### BBT-F-001: Console Output on Startup

| Attribute | Specification |
|-----------|---------------|
| Test ID | BBT-F-001 |
| Test Name | Console Output on Startup |
| Requirement | SR-001, SFR-001, SIR-001 |
| Priority | High |
| Test Type | Functional |
| Test Method | Observation |

**Preconditions:**
- Application is built and executable
- JDK 11+ is available on target system

**Test Steps:**
1. Start the application using `java -jar hello-world.jar`
2. Observe console output

**Expected Results:**
- "Hello World" is printed to console within 5 seconds of application start
- No error messages are displayed

**Acceptance Criteria:**
- PASS: Console contains "Hello World" within 5 seconds
- FAIL: Console does not contain "Hello World" or contains error messages

---

#### BBT-F-002: REST Endpoint Accessibility

| Attribute | Specification |
|-----------|---------------|
| Test ID | BBT-F-002 |
| Test Name | REST Endpoint Accessibility |
| Requirement | SR-002, SFR-002, SIR-002 |
| Priority | High |
| Test Type | Functional |
| Test Method | Test |

**Preconditions:**
- Application is running on default port (8080)
- Network connectivity to localhost

**Test Steps:**
1. Execute HTTP GET request to `http://localhost:8080/hello-world`
2. Observe response status code

**Expected Results:**
- HTTP status code is 200 OK
- Response is received within 1 second

**Acceptance Criteria:**
- PASS: Status code is 200
- FAIL: Status code is not 200

---

#### BBT-F-003: REST Endpoint Response Content

| Attribute | Specification |
|-----------|---------------|
| Test ID | BBT-F-003 |
| Test Name | REST Endpoint Response Content |
| Requirement | SR-003, SFR-003 |
| Priority | High |
| Test Type | Functional |
| Test Method | Test |

**Preconditions:**
- Application is running on default port (8080)

**Test Steps:**
1. Execute HTTP GET request to `http://localhost:8080/hello-world`
2. Capture response body
3. Verify content matches expected

**Expected Results:**
- Response body contains "Hello World"
- Content-Type header is "text/plain"

**Acceptance Criteria:**
- PASS: Body contains "Hello World"
- FAIL: Body does not contain "Hello World"

---

#### BBT-F-004: Invalid Path Handling

| Attribute | Specification |
|-----------|---------------|
| Test ID | BBT-F-004 |
| Test Name | Invalid Path Handling |
| Requirement | SQR-002 |
| Priority | Medium |
| Test Type | Functional |
| Test Method | Test |

**Preconditions:**
- Application is running on default port (8080)

**Test Steps:**
1. Execute HTTP GET request to `http://localhost:8080/invalid`
2. Observe response status code

**Expected Results:**
- HTTP status code is 404 Not Found
- Error message is returned

**Acceptance Criteria:**
- PASS: Status code is 404
- FAIL: Status code is not 404

---

#### BBT-F-005: Invalid Method Handling

| Attribute | Specification |
|-----------|---------------|
| Test ID | BBT-F-005 |
| Test Name | Invalid Method Handling |
| Requirement | SQR-002 |
| Priority | Medium |
| Test Type | Functional |
| Test Method | Test |

**Preconditions:**
- Application is running on default port (8080)

**Test Steps:**
1. Execute HTTP POST request to `http://localhost:8080/hello-world`
2. Observe response status code

**Expected Results:**
- HTTP status code is 405 Method Not Allowed
- Error message is returned

**Acceptance Criteria:**
- PASS: Status code is 405
- FAIL: Status code is not 405

---

### 3.2 Performance Test Cases

#### BBT-P-001: Startup Performance

| Attribute | Specification |
|-----------|---------------|
| Test ID | BBT-P-001 |
| Test Name | Startup Performance |
| Requirement | SR-004, SPR-001 |
| Priority | Medium |
| Test Type | Performance |
| Test Method | Measurement |

**Preconditions:**
- Application JAR is built

**Test Steps:**
1. Record start time
2. Start application using `java -jar hello-world.jar`
3. Record time when "Hello World" appears in console
4. Calculate elapsed time

**Expected Results:**
- Startup time is ≤ 5 seconds

**Acceptance Criteria:**
- PASS: Startup time ≤ 5000ms
- FAIL: Startup time > 5000ms

---

#### BBT-P-002: Response Time Performance

| Attribute | Specification |
|-----------|---------------|
| Test ID | BBT-P-002 |
| Test Name | Response Time Performance |
| Requirement | SR-005, SPR-002 |
| Priority | Medium |
| Test Type | Performance |
| Test Method | Measurement |

**Preconditions:**
- Application is running on default port (8080)

**Test Steps:**
1. Execute 100 consecutive HTTP GET requests to `http://localhost:8080/hello-world`
2. Measure response time for each request
3. Calculate average response time

**Expected Results:**
- Average response time is ≤ 1 second

**Acceptance Criteria:**
- PASS: Average response time ≤ 1000ms
- FAIL: Average response time > 1000ms

---

#### BBT-P-003: Load Performance

| Attribute | Specification |
|-----------|---------------|
| Test ID | BBT-P-003 |
| Test Name | Load Performance |
| Requirement | SPR-002 |
| Priority | Medium |
| Test Type | Performance |
| Test Method | Measurement |

**Preconditions:**
- Application is running on default port (8080)

**Test Steps:**
1. Execute 10 concurrent requests using Apache Bench: `ab -n 100 -c 10 http://localhost:8080/hello-world`
2. Measure response times
3. Calculate statistics (min, avg, max, 90th percentile)

**Expected Results:**
- All requests complete successfully
- Average response time is ≤ 1 second
- No request timeouts

**Acceptance Criteria:**
- PASS: All requests complete with avg response time ≤ 1000ms
- FAIL: Requests fail or exceed time limit

---

### 3.3 Configuration Test Cases

#### BBT-C-001: Default Port Configuration

| Attribute | Specification |
|-----------|---------------|
| Test ID | BBT-C-001 |
| Test Name | Default Port Configuration |
| Requirement | SFR-004, SIR-003 |
| Priority | Medium |
| Test Type | Configuration |
| Test Method | Test |

**Preconditions:**
- Application JAR is built

**Test Steps:**
1. Start application without port configuration
2. Verify server listens on port 8080

**Expected Results:**
- Server successfully binds to port 8080

**Acceptance Criteria:**
- PASS: Server accepts connections on port 8080
- FAIL: Server does not start or binds to different port

---

#### BBT-C-002: Custom Port Configuration

| Attribute | Specification |
|-----------|---------------|
| Test ID | BBT-C-002 |
| Test Name | Custom Port Configuration |
| Requirement | SIR-003 |
| Priority | Low |
| Test Type | Configuration |
| Test Method | Test |

**Preconditions:**
- Application JAR is built
- Port 9090 is available

**Test Steps:**
1. Set environment variable: `export HELLO_WORLD_PORT=9090`
2. Start application
3. Verify server listens on port 9090

**Expected Results:**
- Server successfully binds to port 9090

**Acceptance Criteria:**
- PASS: Server accepts connections on port 9090
- FAIL: Server does not start or binds to different port

---

### 3.4 Mission-Representative Test Cases

#### BBT-M-001: Nominal Mission Scenario

| Attribute | Specification |
|-----------|---------------|
| Test ID | BBT-M-001 |
| Test Name | Nominal Mission Scenario |
| Requirement | All functional requirements |
| Priority | High |
| Test Type | Scenario |
| Test Method | Test |

**Preconditions:**
- Application is deployed in mission-representative environment

**Test Steps:**
1. Power on system
2. Start application
3. Verify "Hello World" appears in console
4. Make 10 sequential GET requests to /hello-world
5. Verify all requests return 200 OK with "Hello World"
6. Shutdown application

**Expected Results:**
- All operations complete successfully
- All responses are correct
- No errors or warnings

**Acceptance Criteria:**
- PASS: All steps complete successfully
- FAIL: Any step fails

---

#### BBT-M-002: Repeated Request Scenario

| Attribute | Specification |
|-----------|---------------|
| Test ID | BBT-M-002 |
| Test Name | Repeated Request Scenario |
| Requirement | SFR-002, SFR-003, SPR-002 |
| Priority | Medium |
| Test Type | Scenario |
| Test Method | Test |

**Preconditions:**
- Application is running

**Test Steps:**
1. Execute 1000 consecutive GET requests to /hello-world
2. Verify all return 200 OK
3. Verify all contain "Hello World"

**Expected Results:**
- All requests succeed
- No memory leaks or performance degradation

**Acceptance Criteria:**
- PASS: 1000 requests all succeed
- FAIL: Any request fails or performance degrades

---

#### BBT-M-003: Graceful Shutdown Scenario

| Attribute | Specification |
|-----------|---------------|
| Test ID | BBT-M-003 |
| Test Name | Graceful Shutdown Scenario |
| Requirement | SFR-005, SQR-003 |
| Priority | Medium |
| Test Type | Scenario |
| Test Method | Test |

**Preconditions:**
- Application is running with active requests

**Test Steps:**
1. Start application
2. Make 10 concurrent requests (simulate in-flight requests)
3. Issue shutdown signal (SIGTERM)
4. Verify in-flight requests complete
5. Verify server stops accepting new connections
6. Verify process exits cleanly

**Expected Results:**
- In-flight requests complete
- New connections are rejected
- Process exits with code 0

**Acceptance Criteria:**
- PASS: Graceful shutdown completes successfully
- FAIL: Requests fail or process terminates abnormally

---

### 3.5 Boundary Test Cases

#### BBT-B-001: Empty Request Handling

| Attribute | Specification |
|-----------|---------------|
| Test ID | BBT-B-001 |
| Test Name | Empty Request Handling |
| Requirement | SQR-002 |
| Priority | Low |
| Test Type | Boundary |
| Test Method | Test |

**Preconditions:**
- Application is running

**Test Steps:**
1. Execute GET request with empty body to /hello-world

**Expected Results:**
- Request is processed normally
- Response is 200 OK with "Hello World"

**Acceptance Criteria:**
- PASS: Response is 200 OK
- FAIL: Response is not 200 OK

---

#### BBT-B-002: Concurrent Request Boundary

| Attribute | Specification |
|-----------|---------------|
| Test ID | BBT-B-002 |
| Test Name | Concurrent Request Boundary |
| Requirement | SPR-002 |
| Priority | Low |
| Test Type | Boundary |
| Test Method | Test |

**Preconditions:**
- Application is running

**Test Steps:**
1. Execute 11 concurrent requests (just above defined normal load of 10)
2. Verify all complete successfully
3. Measure response times

**Expected Results:**
- All requests succeed
- Response times are within acceptable limits

**Acceptance Criteria:**
- PASS: All 11 requests succeed
- FAIL: Any request fails

---

### 3.6 Stress Test Cases

#### BBT-S-001: High Concurrency Stress

| Attribute | Specification |
|-----------|---------------|
| Test ID | BBT-S-001 |
| Test Name | High Concurrency Stress |
| Requirement | SQR-002 |
| Priority | Low |
| Test Type | Stress |
| Test Method | Test |

**Preconditions:**
- Application is running

**Test Steps:**
1. Execute 100 concurrent requests
2. Verify all complete
3. Monitor for errors or timeouts

**Expected Results:**
- Application handles stress gracefully
- No crashes or uncaught exceptions

**Acceptance Criteria:**
- PASS: Application remains stable
- FAIL: Application crashes or times out

---

#### BBT-S-002: Extended Operation Stress

| Attribute | Specification |
|-----------|---------------|
| Test ID | BBT-S-002 |
| Test Name | Extended Operation Stress |
| Requirement | SQR-003 |
| Priority | Low |
| Test Type | Stress |
| Test Method | Test |

**Preconditions:**
- Application is running

**Test Steps:**
1. Execute 10,000 requests over 1 hour
2. Monitor memory usage
3. Monitor for memory leaks

**Expected Results:**
- Memory usage remains stable
- No performance degradation over time

**Acceptance Criteria:**
- PASS: No memory leaks detected
- FAIL: Memory usage grows continuously

---

## 4. Test Execution Plan

### 4.1 Test Schedule

| Phase | Duration | Test Cases |
|-------|----------|------------|
| Functional Testing | 2 days | BBT-F-001 through BBT-F-005 |
| Performance Testing | 1 day | BBT-P-001 through BBT-P-003 |
| Configuration Testing | 1 day | BBT-C-001 through BBT-C-002 |
| Mission-Representative Testing | 2 days | BBT-M-001 through BBT-M-003 |
| Boundary Testing | 1 day | BBT-B-001 through BBT-B-002 |
| Stress Testing | 1 day | BBT-S-001 through BBT-S-002 |

**Total Duration: 8 days**

### 4.2 Test Execution Order

1. **Configuration Tests** (verify system is properly configured)
2. **Functional Tests** (verify basic functionality)
3. **Performance Tests** (verify performance requirements)
4. **Mission-Representative Tests** (verify real-world scenarios)
5. **Boundary Tests** (verify edge cases)
6. **Stress Tests** (verify robustness)

## 5. Test Deliverables

| Deliverable | Format | Due Date |
|-------------|---------|----------|
| Test Execution Report | PDF/Markdown | End of each test phase |
| Test Results Summary | PDF/Markdown | End of testing |
| Issue Log | Spreadsheet | As issues discovered |
| Performance Metrics | CSV/JSON | End of performance tests |
| Screen Captures/Logs | Various | As evidence |

## 6. Exit Criteria

The black-box testing phase is considered complete when:

1. All planned test cases have been executed
2. All high-priority test cases pass
3. At least 95% of all test cases pass
4. All critical defects are resolved
5. All test documentation is complete and reviewed
6. Requirements Baseline is fully validated

## 7. Risk Assessment

| Risk ID | Risk Description | Impact | Probability | Mitigation |
|---------|-----------------|--------|-------------|------------|
| R-BBT-001 | Port conflict in test environment | High | Low | Use configurable ports |
| R-BBT-002 | Environment differences from target | Medium | Medium | Document test environment |
| R-BBT-003 | Test automation failures | Low | Medium | Manual test backup |
| R-BBT-004 | Time constraints | Medium | Low | Prioritize critical tests |

## 8. References

- Requirements Baseline (RB)
- Software Requirements and Architecture Specification
- Detailed Design Specification
- Test Results from Implementation Phase

## Appendix A: Test Case Traceability Matrix

| Test Case | SR Requirement | SFR Requirement | SPR Requirement | SQR Requirement | SIR Requirement |
|------------|-----------------|------------------|------------------|------------------|------------------|
| BBT-F-001 | SR-001 | SFR-001 | - | - | SIR-001 |
| BBT-F-002 | SR-002 | SFR-002 | - | - | SIR-002 |
| BBT-F-003 | SR-003 | SFR-003 | - | - | - |
| BBT-F-004 | - | - | - | SQR-002 | - |
| BBT-F-005 | - | - | - | SQR-002 | SIR-002 |
| BBT-P-001 | SR-004 | - | SPR-001 | - | - |
| BBT-P-002 | SR-005 | - | SPR-002 | - | - |
| BBT-P-003 | - | - | SPR-002 | - | - |
| BBT-C-001 | - | SFR-004 | - | - | SIR-003 |
| BBT-C-002 | - | - | - | - | SIR-003 |
| BBT-M-001 | All | All | - | - | - |
| BBT-M-002 | - | SFR-002, SFR-003 | SPR-002 | - | - |
| BBT-M-003 | - | SFR-005 | - | SQR-003 | - |
| BBT-B-001 | - | - | - | SQR-002 | - |
| BBT-B-002 | - | - | SPR-002 | - | - |
| BBT-S-001 | - | - | - | SQR-002 | - |
| BBT-S-002 | - | - | - | SQR-003 | - |

## Appendix B: Test Execution Checklist

- [ ] Test environment prepared
- [ ] Test tools installed and configured
- [ ] Test data prepared
- [ ] Test cases reviewed and approved
- [ ] Test schedule finalized
- [ ] Test team briefed
- [ ] Baseline metrics recorded
- [ ] Test execution started
- [ ] Test results recorded
- [ ] Defects logged
- [ ] Test execution completed
- [ ] Test report generated
- [ ] Test results reviewed
- [ ] Sign-off obtained

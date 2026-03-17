The software development pipeline for space systems is built on a series of concurrent engineering processes synchronized by formal reviews between the customer and the supplier. While the ECSS standard allows for various life cycles (Agile, iterative, or spiral), the typical progression follows a structured sequence of milestones to ensure system-level integration.

### 1. System Requirements Phase
*   **Process:** Software-related system requirements analysis.
*   **Focus:** Defining the high-level functional and performance requirements for the software within the context of the overall space system.
*   **V&V Activity:** The customer verifies the **Requirements Baseline (RB)**.
*   **Milestone:** **System Requirements Review (SRR)**, which approves the RB and initial management plans.

### 2. Software Requirements and Architecture Engineering
*   **Process:** Transforming the RB into a technical specification and a top-level structure.
*   **Focus:** Identifying software components, external interfaces, and the computational model for real-time performance.
*   **V&V Activity:** Verification of the technical specification and the architectural design. The **Software Verification Plan (SVerP)** and **Software Validation Plan (SValP)** are established.
*   **Milestone:** **Preliminary Design Review (PDR)**, which baselines the technical specification and architecture.

### 3. Design and Implementation Engineering
*   **Process:** Detailed design of software items, coding, unit testing, and integration.
*   **Focus:** Managing technical budgets (memory and PU load) and ensuring correct implementation of algorithms.
*   **V&V Activity:** **Verification** of the detailed design, code, unit testing, and integration results. **Validation** activities against the technical specification are conducted during this phase.
*   **Milestone:** **Critical Design Review (CDR)**, which evaluates the completeness of the detailed design, code listings, and validation against technical specs.

### 4. Software Validation and Qualification
*   **Process:** Final validation testing of the integrated product.
*   **Focus:** "Black box" testing on the final product to confirm it meets all Requirements Baseline (RB) functions in mission-representative scenarios.
*   **V&V Activity:** Verification that all V&V processes have been completed successfully. Schedulability analysis is updated with measured values.
*   **Milestone:** **Qualification Review (QR)**, which certifies that the software product is qualified for flight.

### 5. Delivery and Acceptance
*   **Process:** Installation of the software in the targetplatform or operational environment.
*   **Focus:** Formally transferring the product to the customer and ensuring it works in the real system (Site Acceptance Test).
*   **V&V Activity:** Acceptance testing performed by the customer.
*   **Milestone:** **Acceptance Review (AR)**, confirming the software is accepted for its intended use.

### 6. Operations and Maintenance
*   **Process:** Continuous support and modification of the software after it is in use.
*   **Focus:** Helpdesk support, error correction, migration to new environments, and eventually retirement.
*   **V&V Activity:** Operational testing for new releases and ongoing security analysis.
*   **Milestone:** **Operational Readiness Review (ORR)**, determining the software's readiness for mission start.

### Core V&V Concepts
*   **Verification (Continuous):** A concurrent process that runs through **every phase** to confirm that inputs for each activity exist and that its outputs are correct and consistent.
*   **Validation (Specific Testing):** A process that specifically confirms the complete implementation of requirements in the final product, typically divided into validation against the technical specification (before CDR) and validation against the RB (before QR).
*   **Software Security Process:** Integrated across all phases, involving a systematically maintained security analysis to identify vulnerabilities and treat risks from SRR through to retirement.

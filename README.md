# ESA ECSS Software Development Skills

This project provides Claude Code skills that guide software development according to ESA's ECSS-E-ST-40C Rev.1 standard for space systems. The standard defines a rigorous software development pipeline with formal reviews, verification, and validation activities.

## Overview

The ECSS (European Cooperation for Space Standardization) standard for software engineering (ECSS-E-ST-40C) provides a comprehensive framework for developing software for space systems. This standard ensures safety, reliability, and quality through:

- Formal reviews at each development milestone
- Continuous verification and validation (V&V) activities
- Structured progression through 6 development phases
- Traceable requirements and documentation

## Skills

The following skills guide you through each phase of the ECSS software development lifecycle:

| Skill | Phase | Milestone | Command |
|-------|-------|-----------|---------|
| System Requirements | System Requirements Phase | SRR | `/system-requirements` |
| Software Requirements & Architecture | Requirements & Architecture | PDR | `/sw-requirements-architecture` |
| Design & Implementation | Design and Implementation | CDR | `/design-implementation` |
| Validation & Qualification | Validation and Qualification | QR | `/validation-qualification` |
| Delivery & Acceptance | Delivery and Acceptance | AR | `/delivery-acceptance` |
| Operations & Maintenance | Operations and Maintenance | ORR | `/operations-maintenance` |

## Workflow

```mermaid
flowchart LR
    A[Phase 1: System Requirements] -->|SRR| B[Phase 2: Software Requirements & Architecture]
    B -->|PDR| C[Phase 3: Design & Implementation]
    C -->|CDR| D[Phase 4: Validation & Qualification]
    D -->|QR| E[Phase 5: Delivery & Acceptance]
    E -->|AR| F[Phase 6: Operations & Maintenance]
    F -->|ORR| G[Operations]

    style A fill:#e1f5fe
    style B fill:#e8f5e9
    style C fill:#fff3e0
    style D fill:#fce4ec
    style E fill:#f3e5f5
    style F fill:#e0f2f1
    style G fill:#f5f5f5
```

## Glossary

| Term | Definition |
|-------|------------|
| **V&V** | Verification and Validation - Continuous verification (confirming inputs exist and outputs are correct) runs through every phase; Validation confirms complete implementation of requirements in the final product. |
| **RB** | Requirements Baseline - The approved set of high-level functional and performance requirements established during the System Requirements Phase. |
| **Technical Specification** | The detailed specification derived from the RB during the Software Requirements and Architecture phase, defining software components, interfaces, and computational model. |
| **SVerP** | Software Verification Plan - The plan defining how verification activities will be conducted throughout the development lifecycle. |
| **SValP** | Software Validation Plan - The plan defining how validation activities will be conducted to confirm requirements implementation. |
| **PU Load** | Processing Unit Load - The CPU utilization of the software, which must be monitored against allocated budgets for real-time systems. |
| **Black-box testing** | Testing the software as a complete system without examining internal implementation details. |
| **Site Acceptance Test (SAT)** | Acceptance testing performed at the customer's site to verify software works in the operational environment. |

## Acronyms

| Acronym | Full Name | Description |
|---------|------------|-------------|
| **SRR** | System Requirements Review | Review that approves the Requirements Baseline and initial management plans. |
| **PDR** | Preliminary Design Review | Review that baselines the technical specification and architecture. |
| **CDR** | Critical Design Review | Review that evaluates completeness of detailed design, code listings, and validation against technical specs. |
| **QR** | Qualification Review | Review that certifies the software product is qualified for flight. |
| **AR** | Acceptance Review | Review that confirms the software is accepted for its intended use. |
| **ORR** | Operational Readiness Review | Review that determines the software's readiness for mission start. |
| **ECSS** | European Cooperation for Space Standardization | The organization that develops space standards. |

## Usage

Each skill can be invoked independently to guide work on a specific phase:

```
/system-requirements
```

For first-time users, start with the System Requirements Phase:

```
/system-requirements
```

The skills are designed to be used sequentially, as each phase builds on the outputs of the previous one. Each skill includes:

- A checklist of activities to complete
- V&V activities specific to that phase
- Milestone criteria for phase completion
- Links to related phases

## Source Material

These skills are based on the ECSS-E-ST-40C Rev.1 standard and summarized in `esa_software_principles.md`.

## Contributing

When adding or modifying skills, ensure:
- Consistent structure across all skills
- Each skill references its Related Phases
- Checklist items are actionable and verifiable
- V&V activities are clearly defined for each phase

## ADDED Requirements

### Requirement: README provides Mermaid workflow diagram

The README SHALL include a Mermaid diagram that visually represents the 6-phase ECSS software development pipeline with milestones.

#### Scenario: User views workflow diagram

- **WHEN** user opens the README
- **THEN** a Mermaid flowchart SHALL display the 6 phases sequentially
- **AND** each phase SHALL show its associated milestone (SRR, PDR, CDR, QR, AR, ORR)

#### Scenario: Diagram shows phase relationships

- **WHEN** user examines the diagram
- **THEN** the diagram SHALL show the progression from one phase to the next
- **AND** the diagram SHALL indicate milestone gates between phases

### Requirement: README provides glossary

The README SHALL include a glossary of key terms used in ECSS software development.

#### Scenario: User looks up a term

- **WHEN** user views the glossary section
- **THEN** the glossary SHALL define key terms including V&V, RB, Technical Specification, SVerP, SValP
- **AND** definitions SHALL be clear and context-appropriate for space systems software

### Requirement: README provides acronym reference

The README SHALL include an acronym reference table for ECSS software development milestones and terms.

#### Scenario: User looks up an acronym

- **WHEN** user views the acronyms section
- **THEN** the table SHALL list acronyms including SRR, PDR, CDR, QR, AR, ORR
- **AND** each acronym SHALL have its full name and brief description

### Requirement: README provides project overview

The README SHALL explain the purpose of the skills and how to use them.

#### Scenario: User reads project overview

- **WHEN** user opens the README
- **THEN** the README SHALL explain what ECSS-E-ST-40C is
- **AND** the README SHALL explain how to use the skills for software development guidance

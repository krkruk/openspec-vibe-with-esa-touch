## ADDED Requirements

### Requirement: Skill provides Validation & Qualification guidance

The skill SHALL guide users through the Software Validation and Qualification phase, including final validation testing of the integrated product.

#### Scenario: User accesses Validation & Qualification skill

- **WHEN** user invokes the validation-qualification skill
- **THEN** the skill SHALL display an overview of the phase
- **AND** the skill SHALL explain black-box testing on the final product

#### Scenario: User reviews milestone requirements

- **WHEN** user views the milestone section
- **THEN** the skill SHALL describe the Qualification Review (QR) criteria
- **AND** the skill SHALL explain certification requirements for flight software

### Requirement: Skill covers mission-representative testing

The skill SHALL describe testing that confirms all Requirements Baseline functions work in mission-representative scenarios.

#### Scenario: User reviews testing requirements

- **WHEN** user views the testing section
- **THEN** the skill SHALL explain mission-representative scenario testing
- **AND** the skill SHALL describe schedulability analysis with measured values

### Requirement: Skill covers V&V completion

The skill SHALL describe verification that all V&V processes have been completed successfully.

#### Scenario: User reviews V&V completion

- **WHEN** user views the V&V section
- **THEN** the skill SHALL explain V&V process completion verification
- **AND** the skill SHALL list required V&V documentation

### Requirement: Skill provides phase checklist

The skill SHALL include a practical checklist for the Validation & Qualification phase.

#### Scenario: User accesses checklist

- **WHEN** user views the checklist section
- **THEN** the skill SHALL provide checkbox items for phase completion
- **AND** each item SHALL be actionable and verifiable

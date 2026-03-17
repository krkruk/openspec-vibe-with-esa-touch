## Context

This project creates Claude Code skills that guide software development according to ESA's ECSS-E-ST-40C Rev.1 standard. The source material is `esa_software_principles.md`, which summarizes the 6-phase software development pipeline for space systems.

Each skill will help developers understand and execute activities within a specific phase, ensuring compliance with ECSS verification and validation (V&V) requirements.

**Constraints:**
- Skills must be self-contained and usable independently
- Skills should reference the sequential nature of the pipeline (each phase builds on previous)
- Content must be practical and actionable, not just descriptive

## Goals / Non-Goals

**Goals:**
- Create 6 phase-specific skills that guide ECSS-compliant software development
- Provide clear milestone criteria (SRR, PDR, CDR, QR, AR, ORR)
- Include V&V activities specific to each phase
- Create comprehensive README with visual workflow and terminology reference

**Non-Goals:**
- Full ECSS-E-ST-40C document replication (skills are guides, not exhaustive references)
- Automated compliance checking
- Integration with external tools or systems

## Decisions

### Decision 1: Skill File Location and Naming

**Choice:** `.claude/skills/<phase-name>/SKILL.md`

**Rationale:**
- Follows Claude Code skill convention (SKILL.md in skill directory)
- Kebab-case names for consistency with OpenSpec conventions
- Each skill in its own directory allows for future expansion (e.g., templates, examples)

**Naming convention:**
| Phase | Directory |
|-------|-----------|
| System Requirements | `system-requirements/` |
| Software Requirements & Architecture | `sw-requirements-architecture/` |
| Design & Implementation | `design-implementation/` |
| Validation & Qualification | `validation-qualification/` |
| Delivery & Acceptance | `delivery-acceptance/` |
| Operations & Maintenance | `operations-maintenance/` |

### Decision 2: Skill Structure Template

**Choice:** Each skill follows a consistent structure:

```markdown
# <Phase Name>

Brief description of the phase.

## Purpose
What this phase accomplishes in the ECSS lifecycle.

## Key Activities
- Activity 1
- Activity 2
...

## V&V Focus
Verification and validation activities for this phase.

## Milestone: <Acronym>
What must be achieved before the milestone review.

## Inputs & Outputs
| Inputs | Outputs |
|--------|---------|
| ... | ... |

## Checklist
- [ ] Item 1
- [ ] Item 2
...

## Related Phases
- Previous: <phase>
- Next: <phase>
```

**Rationale:**
- Consistent structure makes skills predictable and easy to use
- Checklist format enables practical progress tracking
- Clear inputs/outputs align with ECSS process model

### Decision 3: README Structure

**Choice:** Three main sections:

1. **Mermaid Workflow Diagram** - Visual representation of the 6-phase pipeline with milestones
2. **Glossary** - Key terms (V&V, RB, SVerP, SValP, Technical Specification, etc.)
3. **Acronyms** - Quick reference table (SRR, PDR, CDR, QR, AR, ORR)

**Rationale:**
- Visual diagram provides immediate understanding of the workflow
- Glossary makes domain-specific terminology accessible
- Separate acronym table enables quick lookups

### Decision 4: Mermaid Diagram Style

**Choice:** Flowchart with phase boxes and milestone diamonds

```mermaid
flowchart LR
    A[Phase 1] -->|SRR| B[Phase 2]
    B -->|PDR| C[Phase 3]
    ...
```

**Rationale:**
- Left-to-right flow matches process progression
- Diamond nodes for milestones distinguish them from phases
- Clear visual relationship between phases

## Risks / Trade-offs

| Risk | Mitigation |
|------|------------|
| Skills become outdated if ECSS standard changes | Version note in README; skills reference principles rather than specific clause numbers |
| Users skip phases | Each skill includes "Prerequisites" section referencing prior phases |
| Too much content overwhelming users | Keep skills focused on essential activities; link to source document for details |
| Inconsistent terminology across skills | Use README glossary as single source of truth; cross-reference in skills |

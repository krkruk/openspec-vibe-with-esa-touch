## Why

The ESA ECSS-E-ST-40C Rev.1 standard defines a rigorous software development pipeline for space systems, but applying these principles requires deep expertise in both the standard and software engineering practices. This change creates a set of Claude Code skills that guide developers through each phase of the ECSS software lifecycle, making space systems best practices more accessible and consistent.

## What Changes

- Create 6 Claude Code skills, one for each ECSS software development phase
- Create a comprehensive README with visual workflow representation and terminology reference

### Skills to Create

1. **System Requirements Phase** - Guide for transforming mission needs into software requirements baseline
2. **Software Requirements & Architecture** - Guide for technical specification and architectural design
3. **Design & Implementation** - Guide for detailed design, coding, and unit testing
4. **Validation & Qualification** - Guide for black-box testing and qualification activities
5. **Delivery & Acceptance** - Guide for installation and acceptance testing
6. **Operations & Maintenance** - Guide for post-delivery support and evolution

### Documentation to Create

- README with Mermaid workflow diagram showing the 6-phase pipeline
- Glossary of key terms (V&V, RB, SVerP, SValP, etc.)
- Acronym reference (SRR, PDR, CDR, QR, AR, ORR, etc.)

## Capabilities

### New Capabilities

- `system-requirements-skill`: Skill for the System Requirements Phase (SRR milestone)
- `sw-requirements-architecture-skill`: Skill for Software Requirements and Architecture Engineering (PDR milestone)
- `design-implementation-skill`: Skill for Design and Implementation Engineering (CDR milestone)
- `validation-qualification-skill`: Skill for Software Validation and Qualification (QR milestone)
- `delivery-acceptance-skill`: Skill for Delivery and Acceptance (AR milestone)
- `operations-maintenance-skill`: Skill for Operations and Maintenance (ORR milestone)
- `project-readme`: README documentation with Mermaid diagram, glossary, and acronyms

### Modified Capabilities

None - this is a new project with no existing capabilities.

## Impact

**New Files:**
- `.claude/skills/system-requirements/SKILL.md`
- `.claude/skills/sw-requirements-architecture/SKILL.md`
- `.claude/skills/design-implementation/SKILL.md`
- `.claude/skills/validation-qualification/SKILL.md`
- `.claude/skills/delivery-acceptance/SKILL.md`
- `.claude/skills/operations-maintenance/SKILL.md`
- `README.md`

**Dependencies:**
- Existing `esa_software_principles.md` as the source material

**Target Users:**
- Software engineers developing space systems
- Teams needing ECSS compliance guidance
- Organizations adopting formal software development processes

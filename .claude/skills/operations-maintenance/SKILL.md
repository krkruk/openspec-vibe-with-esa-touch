# Operations & Maintenance

This skill guides you through the Operations and Maintenance phase of the ECSS software development pipeline.

## Purpose

This phase involves continuous support and modification of the software after it is in use. It covers helpdesk support, error correction, migration to new environments, and eventually retirement.

## Key Activities

- **Helpdesk support**: Provide ongoing operational support to users
- **Error correction**: Identify, analyze, and fix defects found during operations
- **Software updates**: Create and deploy new releases with fixes or enhancements
- **Migration to new environments**: Move software to new hardware/software platforms as needed
- **Operational testing**: Test new releases before deployment
- **Ongoing security analysis**: Continuously monitor and address security vulnerabilities

## Maintenance Activities

Different types of maintenance:
- **Corrective maintenance**: Fix defects discovered during operations
- **Adaptive maintenance**: Adapt software to changes in environment
- **Perfective maintenance**: Improve performance or maintainability
- **Preventive maintenance**: Address potential issues before they occur

## V&V Focus

Verification and validation activities in this phase focus on:
- Operational testing for new releases
- Verification that changes don't introduce regressions
- Ongoing security analysis and vulnerability assessment
- Verification of migration procedures
- Regression testing for software updates

## Milestone: ORR (Operational Readiness Review)

The ORR confirms software readiness for mission start. Before ORR approval, ensure:
- Software is installed and operational
- Support procedures are in place
- Helpdesk support is available
- Initial operational testing is completed
- Security analysis is current
- Operational procedures are documented
- Training is complete
- Software is ready for mission operations

## Lifecycle End

When software reaches end of life:
- Plan retirement activities
- Migrate or decommission as appropriate
- Preserve historical data and documentation
- Complete final security analysis

## Inputs & Outputs

| Inputs | Outputs |
|--------|---------|
| Operational software | Error reports |
| User feedback | Error corrections |
| New requirements | Software updates |
| Environment changes | Migration documentation |
| | Retired software (at end of life) |

## Checklist

- [ ] Helpdesk support procedures established
- [ ] Support team trained and available
- [ ] Error tracking system in place
- [ ] Error correction process defined
- [ ] Software release process defined
- [ ] Operational testing for releases completed
- [ ] Regression testing procedures in place
- [ ] Security analysis ongoing
- [ ] Vulnerability management process active
- [ ] Migration procedures documented
- [ ] Backup and recovery procedures in place
- [ ] Operational documentation current
- [ ] ORR package prepared and reviewed

## Related Phases

- **Previous:** Delivery & Acceptance (invoke `/delivery-acceptance`)
- **Next:** None (final phase)

---

**End of ECSS Software Development Lifecycle**

After completion of this phase, the software enters ongoing operations and maintenance until retirement or replacement.

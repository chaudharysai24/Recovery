# Software Testing Life Cycle (STLC) – Six Phases (in sequence)

STLC is a sequence of specific testing activities carried out to ensure software quality. Each phase has **entry criteria** and **exit criteria**.

```
Requirement Analysis → Test Planning → Test Case Development → Test Environment Setup → Test Execution → Test Closure
```

| # | Phase | Activities | Deliverables |
|---|---|---|---|
| 1 | **Requirement Analysis** | Study SRS/BRS; identify testable requirements; clarify ambiguities with BA; identify types of tests; feasibility of automation | RTM (initial), Requirement clarification list, Automation feasibility report |
| 2 | **Test Planning** | Define scope, objectives, strategy; select tools; estimate effort & cost; assign roles; schedule; identify risks | Test Plan, Effort estimation document |
| 3 | **Test Case Development** | Write test scenarios and test cases; prepare test data; review/approve test cases; write automation scripts | Test cases, Test data, Automation scripts, Updated RTM |
| 4 | **Test Environment Setup** | Set up hardware, software, network, DB and test builds; run **smoke test** to check build readiness | Ready environment, Smoke test results |
| 5 | **Test Execution** | Execute test cases; compare actual vs expected; log defects; retest fixes; regression testing; update RTM | Execution report, Defect reports |
| 6 | **Test Closure** | Evaluate exit criteria; analyse metrics & defect trends; document lessons learned; archive test artifacts; sign-off | Test Summary/Closure Report, Metrics, Lessons learned |

**Note:** Phase 3 and 4 may run in parallel; environment readiness is verified by smoke testing before execution begins.

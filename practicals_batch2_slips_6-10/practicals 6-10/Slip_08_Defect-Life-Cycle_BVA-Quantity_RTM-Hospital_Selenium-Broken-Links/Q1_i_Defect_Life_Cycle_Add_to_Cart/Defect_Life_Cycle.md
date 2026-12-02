# Defect (Bug) Life Cycle

The defect life cycle is the journey of a defect from the moment it is found until it is closed.

## Diagram
```
                    +-----+
                    | New |
                    +--+--+
                       | (Test Lead/Manager reviews & assigns)
                  +----v-----+
                  | Assigned |
                  +----+-----+
                       | (Developer starts analysis)
                   +---v---+
                   | Open  |
                   +---+---+
                       | (Developer fixes the code)
                   +---v---+
                   | Fixed |
                   +---+---+
                       | (Build released to QA)
                  +----v----+
                  | Retest  |
                  +----+----+
              Pass /         \ Fail
          +--------v-+      +v--------+
          |  Closed  |      | Reopened |---> back to Assigned/Open
          +----------+      +----------+
```
(Optional states: Rejected, Duplicate, Deferred – used when the defect is invalid, repeated or postponed.)

## Stages explained
| Stage | Meaning | Owner |
|---|---|---|
| **New** | Tester finds and logs the defect | Tester |
| **Assigned** | Defect is assigned to a developer | Test Lead / Dev Lead |
| **Open** | Developer analyses and starts working on the fix | Developer |
| **Fixed** | Developer has corrected the code and delivered the fix | Developer |
| **Retest** | Tester re-executes the failed test on the new build | Tester |
| **Closed** | Retest passes – defect resolved | Tester |
| **Reopened** | Retest fails – defect returned to developer | Tester |

## Applied to a defect in the "Add to Cart" feature
**Defect:** Clicking *Add to Cart* for a product does not add it; cart count stays 0 (or adds quantity twice).

| Step | Status | What happens |
|---|---|---|
| 1 | **New** | Tester finds that clicking *Add to Cart* on product "Wireless Mouse" leaves cart count at 0; logs DEF_CART_001 |
| 2 | **Assigned** | Test lead reviews it as valid and assigns it to Developer Ravi |
| 3 | **Open** | Ravi reproduces it and finds the cart-update API call fails due to a null session value |
| 4 | **Fixed** | Ravi corrects the code, unit-tests it and delivers build 1.0.3 |
| 5 | **Retest** | Tester re-runs the *Add to Cart* test case on build 1.0.3 |
| 6a | **Closed** | Item is added and cart count becomes 1 → defect closed (also regression tests run) |
| 6b | **Reopened** | (Alternate) Item added only for logged-in users, fails for guests → defect reopened and sent back to developer |

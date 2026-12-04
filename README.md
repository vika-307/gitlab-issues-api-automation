# GitLab Issues API Test Automation

Automated test suite for the GitLab Issues API, covering CRUD operations and edge cases.

- **REST Assured** — makes the HTTP calls to the API
- **Cucumber** — defines scenarios in Gherkin (BDD style)
- **JUnit 5 Platform** — runs the suite
- **Cluecumber** — renders results as a clean, browsable HTML report
- **GitHub Actions** — runs the suite automatically on every push/PR, or can be triggered manually
- **GitHub Pages** — publishes the HTML report to a public link after each run, so there's no need to download it
- **GitHub Secrets** — `GITLAB_TOKEN` and `GITLAB_PROJECT_ID` are stored as repository secrets, so CI runs without exposing either value

## Solution overview

- Tests run directly against the live GitLab Issues API (no library wrapping the API —
  calls are made with REST Assured as required by the assignment).
- `issue_crud_happy_flow.feature` — Create → Read → Update → Delete happy path.
- `features/edgeCases/` — negative/boundary scenarios, split per operation for readability:
  `issue_create_edge_cases.feature`, `issue_read_edge_cases.feature`,
  `issue_update_edge_cases.feature`, `issue_delete_edge_cases.feature`.
- Each HTTP call and assertion logs the full request/response to the Cucumber report for
  traceability.
- **Assumption**: tests run against a sandbox GitLab project.

## Build & run

- Java 17 (JDK)
- Maven 3.6+

```
mvn clean test
```

When run locally, the Cluecumber HTML report is generated at:
`target/cluecumber-report/index.html`

## Configuration

Tests need a GitLab Personal Access Token and a project ID. Provide them either via:

- A `local.properties` file in the project root (gitignored, for local runs):
  ```
  GITLAB_TOKEN=your-token
  GITLAB_PROJECT_ID=your-project-id
  ```
- Or environment variables of the same name (used in CI).

`GITLAB_BASE_URL` is optional and defaults to `https://gitlab.com/api/v4`.

## CI

Tests run automatically on every push/PR via GitHub Actions
(`.github/workflows/run-tests.yml`), and can also be triggered manually from the Actions tab.

## Notes / trade-offs

- Stack: **REST Assured** for API calls, **Cucumber** for BDD-style scenarios, and
  **Cluecumber** for generating the HTML test report.
- Tests execute automatically via **GitHub Actions** on every push/PR — you don't need to
  run anything locally to verify the suite.
- If you do want to run it locally, set `GITLAB_TOKEN` and `GITLAB_PROJECT_ID`
  (via `local.properties` or environment variables — see Configuration above), then run
  `mvn clean test`.
- Scenarios execute in **parallel** (2 threads) by default for faster runs. To disable
  parallel execution, set `cucumber.execution.parallel.enabled=false` in
  `src/test/resources/junit-platform.properties`.
- Test results are published automatically to **GitHub Pages** after every CI run — no
  need to download or open any report locally:
  **[View latest test report](https://vika-307.github.io/gitlab-issues-api-automation/pages/scenario-summary.html)**
- Issue cleanup after each scenario is implemented but currently disabled in `Hooks.java`,
  so created test issues remain in the sandbox project for inspection.

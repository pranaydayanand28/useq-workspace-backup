# sc-qa-automation-useq

US Equities QA Automation Framework for the Smallcase platform.

## Tech Stack

| Component | Technology |
|-----------|-----------|
| Language | Java 17 |
| Build Tool | Maven 3.9.6 |
| UI Testing | Playwright 1.42.0 |
| API Testing | RestAssured 5.4.0 |
| Test Framework | TestNG 7.9.0 |
| Reporting | Allure 2.25.0 |
| CI/CD | GitHub Actions |

## Prerequisites

- Java 17+
- Maven 3.9+
- Playwright browsers (`mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install --with-deps chromium"`)

## Running Tests

### By group tag

```bash
# Smoke tests
mvn test -Dgroups="smoke" -Denv=staging -B

# Regression
mvn test -Dgroups="regression" -Denv=staging -B

# Feature-specific
mvn test -Dgroups="buy" -Denv=staging -B
mvn test -Dgroups="sell" -Denv=staging -B
mvn test -Dgroups="onboarding" -Denv=staging -B
mvn test -Dgroups="payments" -Denv=staging -B
mvn test -Dgroups="portfolio" -Denv=staging -B
mvn test -Dgroups="smt" -Denv=staging -B
mvn test -Dgroups="amo" -Denv=staging -B

# UI only or API only
mvn test -Dgroups="regression,ui" -Denv=staging -B
mvn test -Dgroups="regression,api" -Denv=staging -B
```

### Generate Allure report

```bash
mvn allure:serve
```

## Branch Strategy

| Branch | Purpose |
|--------|---------|
| `main` | Stable, production-validated automation code |
| `development` | Active working branch with latest regression suite |
| `feature/*` | Individual QA engineer feature branches |
| `release/*` | Release-specific test execution branches |

### Workflow

1. Create `feature/<feature>_tests` from `development`
2. Develop tests, raise PR to `development` (1 approval required)
3. After merge, smoke tests run automatically
4. On release deployment: feature tests by tag, then full regression
5. After production deployment: merge `development` to `main` (2 approvals + CODEOWNERS)
6. Promote feature test tags to `regression` (no file moves)

## Test Domains

| Domain | UI Tests | API Tests | Tags |
|--------|----------|-----------|------|
| Onboarding | `ui/onboarding/` | `api/onboarding/` | `onboarding, smoke` |
| Buy Orders | `ui/orders/` | `api/orders/` | `buy, orders, smoke` |
| Sell Orders | `ui/orders/` | `api/orders/` | `sell, orders` |
| AMO Orders | `ui/orders/` | `api/orders/` | `amo, orders` |
| SMT (Basket) | `ui/orders/` | `api/orders/` | `smt, basket` |
| Portfolio | `ui/portfolio/` | `api/portfolio/` | `portfolio` |
| Payments | `ui/payments/` | `api/payments/` | `payments, add-funds, withdraw` |

## Test Users

Test users U-01 through U-10 cover all configuration states. See `src/test/resources/testdata/users/test_users.json` for details.

## Repository Governance

This repository is managed via the [gh-governance-api](https://github.com/smallcase/gh-governance-api) system. Branch protection, permissions, and environment variables are defined in `repo-config/qa/sc-qa-automation-useq.yaml`.

## Team

| Role | GitHub |
|------|--------|
| Admin | @sitakantarath |
| QA Team | @qa-and-testing |

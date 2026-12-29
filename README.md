# UI Automation Cucumber Learning Lab

[![CI](https://github.com/logeshlodi/project-cucumber-ui-framework/actions/workflows/ci.yml/badge.svg)](https://github.com/logeshlodi/project-cucumber-ui-framework/actions/workflows/ci.yml)
![Java](https://img.shields.io/badge/Java-25-blue)
![Selenium](https://img.shields.io/badge/Selenium-4.55-green)
![Cucumber](https://img.shields.io/badge/Cucumber-8.1-brightgreen)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

A Java, Selenium and Cucumber learning repository that goes from first install to an enterprise-style framework, with runnable lessons, interview preparation and current practices. Every browser lesson runs against a live public practice site (the-internet.herokuapp.com and Selenium's own test pages at www.selenium.dev/selenium/web/), and local copies of those pages let the same lessons run offline and in fast CI.

## Learning objectives

By working through this repository you will be able to:

- write readable Gherkin and thin, asserting step definitions;
- locate, wait for and interact with every common kind of web element;
- structure a framework with page objects, dependency injection and immutable configuration;
- run suites in parallel, across browsers and on Selenium Grid, and read the reports;
- explain the trade-offs behind each choice in an interview.

Start with the [learning roadmap](docs/learning-roadmap.md).

## Technology stack

| Area | Choice |
| --- | --- |
| Language and build | Java 25, Maven 3.9 (enforced) |
| BDD | Cucumber-JVM 8.1 on the JUnit Platform 6, PicoContainer DI |
| Browser automation | Selenium 4.55 with Selenium Manager; Chrome, Edge, Firefox |
| Assertions | JUnit Jupiter, AssertJ (soft assertions) |
| Reports | Cucumber HTML/JSON/JUnit XML, Allure 3 |
| Remote execution | Selenium Grid 4 via Docker Compose |
| CI | GitHub Actions; Dependabot for Maven, Actions and Docker images |
| Optional AI | OpenAI Java SDK 5 (Responses API) for Gherkin drafts |

## Architecture

```mermaid
flowchart LR
  F[Feature files<br/>numbered by topic] --> S[Step definitions]
  S -->|constructor injection| C[TestContext<br/>one per scenario]
  S --> P[Page objects<br/>extend BasePage]
  C --> D[DriverManager<br/>ThreadLocal WebDriver]
  P --> D
  D -->|remote.url unset| L[Local Chrome / Edge / Firefox]
  D -->|remote.url set| G[Selenium Grid]
  L --> V[Live practice sites<br/>the-internet, selenium.dev<br/>practice.site=live]
  G --> V
  L --> W[Local copies of those pages<br/>JDK SimpleFileServer<br/>practice.site=local]
  G --> W
  D --> O[Live OrangeHRM demo<br/>@ui only]
```

- `FrameworkConfig` resolves settings: `-D` property, then environment variable, then `.env.local`, then `config.properties`.
- `BrowserHooks` starts a browser only for `@lab` and `@ui` scenarios and attaches a screenshot when a step fails.
- `PracticeSiteUrls` turns a lesson page name such as `the-internet/javascript_alerts` into its live address, or, with `-Dpractice.site=local`, into the local copy with the same path.

## Folder structure

```text
.
├── .github/                      # CI workflow, Dependabot, templates, CODEOWNERS
├── docs/                         # Roadmap, setup, enterprise notes, interview guides, reports
├── scripts/                      # rerun-failed.sh / .ps1
├── docker-compose.yml            # Selenium Grid: hub + Chrome, Firefox, Edge nodes
└── src/
    ├── main/java/io/github/logeshlodi/cucumberui/
    │   ├── ai/                   # Optional AI Gherkin drafting
    │   ├── config/               # FrameworkConfig, Browser, LocalEnvironment
    │   ├── driver/               # DriverManager (local or Grid, one browser per thread)
    │   ├── pages/                # BasePage, OrangeHRM pages, practice/ pages
    │   └── utilities/            # DropdownStrategy, LocatorType, JavaScriptUtils
    └── test/
        ├── java/io/github/logeshlodi/cucumberui/
        │   ├── runner/           # CucumberRunner (JUnit Platform suite)
        │   ├── steps/            # Step definitions, one class per topic
        │   └── support/          # TestContext, BrowserHooks, PracticeSiteUrls, PracticeSiteServer
        └── resources/
            ├── features/         # 00-framework ... 24-live-orangehrm, ai/
            ├── practice-site/    # Local copies of the live practice pages (the-internet/, selenium/)
            └── test-data/        # Files used by the upload lesson
```

## Prerequisites

- JDK 25 or later and Maven 3.9 or later
- Chrome, Edge or Firefox for browser lessons, and internet access (or `-Dpractice.site=local`)
- Docker Desktop, only for Selenium Grid

Full instructions, IDE set-up (IntelliJ, Eclipse, VS Code) and troubleshooting are in [the setup guide](docs/setup-and-troubleshooting.md).

## Quick start

```powershell
git clone https://github.com/logeshlodi/project-cucumber-ui-framework.git
cd project-cucumber-ui-framework
mvn --batch-mode --no-transfer-progress verify          # offline framework checks
mvn --batch-mode --no-transfer-progress verify -Plab    # every browser lesson, on the live practice sites
mvn --batch-mode --no-transfer-progress verify -Plab -Dpractice.site=local   # the same, offline
```

## Running tests

| Goal | Command |
| --- | --- |
| Entire browser suite (live sites) | `mvn verify -Plab` |
| Offline, on the local copies | `mvn verify -Plab -Dpractice.site=local` |
| Every browser scenario, lessons and OrangeHRM | `mvn verify -Plive` |
| Watch it, with highlighting | `mvn verify -Plab -Dheadless=false -Dhighlight.elements=true` |
| One topic by tag | `mvn verify -Plab -Dcucumber.filter.tags="@frames"` |
| The original 2022 scenarios by their old tags | `mvn verify -Plab -Dcucumber.filter.tags="@GetCEOName or @timesheets"` (local copy of the OrangeHRM 4 screens, offline) |
| One feature file | `mvn verify -Plab -Dcucumber.features=classpath:features/08-frames/frames.feature` |
| Another browser | `mvn verify -Plab -Dbrowser=firefox` |
| Parallel | `mvn verify -Plab -Dcucumber.parallel=true -Dcucumber.threads=4` |
| Selenium Grid | `docker compose up -d` then `mvn verify -Plab -Dremote.url=http://localhost:4444` (add `-Dpractice.site=local -Dpractice.site.host=host.docker.internal` for the local copies) |
| Re-run failures | `.\scripts\rerun-failed.ps1 -Plab` or `scripts/rerun-failed.sh -Plab` |
| Live OrangeHRM | `mvn verify -Pui` (the demo's public login, or `ORANGEHRM_USERNAME` and `ORANGEHRM_PASSWORD`) |
| AI drafting (billable) | `mvn verify -Pai` with `OPENAI_API_KEY` set |

### Profiles and tags

| Profile | Tags run | Needs |
| --- | --- | --- |
| (default) | `@framework` | Nothing |
| `lab` | `@framework` and `@lab` | A local browser or a Grid; internet unless `-Dpractice.site=local` |
| `ui` | `@ui` | Internet (uses the OrangeHRM demo's public login unless you set your own) |
| `live` | `@lab` and `@ui` | Internet; what the "Live sites" CI job runs |
| `ai` | `@ai` | `OPENAI_API_KEY`; makes a paid API call |

## Lessons

| # | Topic | Feature |
| --- | --- | --- |
| 00 | Configuration and Scenario Outlines (offline) | `00-framework/framework-configuration.feature` |
| 04 | Locators, including relative locators | `04-locators/locators.feature` |
| 05 | Soft assertions | `05-assertions/soft-assertions.feature` |
| 06 | Explicit waits | `06-waits/dynamic-loading.feature`, `06-waits/pending-timesheet.feature` (original 2022 scenario) |
| 07 | Mouse and keyboard actions | `07-actions/mouse-and-keyboard-actions.feature` |
| 08 | Frames | `08-frames/frames.feature` |
| 09 | Windows and tabs | `09-windows/windows-and-tabs.feature` |
| 10 | Alerts | `10-alerts/alerts.feature` |
| 11 | JavaScript execution | `11-javascript/javascript-execution.feature` |
| 12 | Shadow DOM | `12-shadow-dom/shadow-dom.feature` |
| 13 | Tables | `13-tables/tables.feature` |
| 14 | Forms and drop-downs | `14-forms-dropdowns/native-dropdown.feature`, `14-forms-dropdowns/directory-search.feature` (original 2022 scenario) |
| 15 | Upload and download | `15-upload-download/upload-and-download.feature` |
| 16 | Data-driven tests | `16-data-driven/registration.feature` |
| 17 | More form fields: password, text area, datalist, colour, date, range, disabled, read-only, multiple select | `17-more-form-fields/more-form-fields.feature` |
| 18 | Content that comes and goes: controls removed or enabled later, a modal, endless scroll | `18-dynamic-content/dynamic-content.feature` |
| 19 | Widgets that are not native controls: date picker, autocomplete, select menu, submenu, tooltip, modal dialog | `19-widgets/jquery-ui-widgets.feature` |
| 20 | Broken images, broken links, location, the browser's login popup | `20-page-health/page-health.feature` |
| 21 | Cookies, local storage, screenshots in the report | `21-browser-state/browser-state.feature` |
| 24 | Live application, credentials from the environment | `24-live-orangehrm/orangehrm-login.feature`, `24-live-orangehrm/orangehrm-directory-and-time.feature` |
| 28 | Advanced Gherkin: Rule, custom parameter, data table and doc string types, run-once hooks | `28-gherkin-advanced/checkout-rules.feature` (no browser) |
| AI | AI-assisted Gherkin drafting | `ai/ai-gherkin-drafting.feature` |

### Where each lesson runs (checked December 2026)

| # | Live page (default) | Local copy (`-Dpractice.site=local`) |
| --- | --- | --- |
| 04 | [Selenium web form](https://www.selenium.dev/selenium/web/web-form.html) | `practice-site/selenium/web-form.html` |
| 05 | [the-internet Data Tables](https://the-internet.herokuapp.com/tables), table 2 | `practice-site/the-internet/tables.html` |
| 06 | [the-internet Dynamic Loading 1](https://the-internet.herokuapp.com/dynamic_loading/1) and [2](https://the-internet.herokuapp.com/dynamic_loading/2); the original timesheet scenario: none | `practice-site/the-internet/dynamic_loading/`; `practice-site/orangehrm-classic/` (always local) |
| 07 | [the-internet Hovers](https://the-internet.herokuapp.com/hovers), [Key Presses](https://the-internet.herokuapp.com/key_presses), [Selenium mouse_interaction](https://www.selenium.dev/selenium/web/mouse_interaction.html) | `practice-site/the-internet/hovers.html`, `key_presses.html`, `practice-site/selenium/mouse_interaction.html` |
| 08 | [Selenium iframes](https://www.selenium.dev/selenium/web/iframes.html), [the-internet Nested Frames](https://the-internet.herokuapp.com/nested_frames) | `practice-site/selenium/iframes.html`, `practice-site/the-internet/nested_frames.html` |
| 09 | [the-internet Multiple Windows](https://the-internet.herokuapp.com/windows) | `practice-site/the-internet/windows.html` |
| 10 | [the-internet JavaScript Alerts](https://the-internet.herokuapp.com/javascript_alerts) | `practice-site/the-internet/javascript_alerts.html` |
| 11 | [Selenium web form](https://www.selenium.dev/selenium/web/web-form.html) | `practice-site/selenium/web-form.html` |
| 12 | [Selenium shadowRootPage](https://www.selenium.dev/selenium/web/shadowRootPage.html) | `practice-site/selenium/shadowRootPage.html` |
| 13 | [the-internet Data Tables](https://the-internet.herokuapp.com/tables), table 1 | `practice-site/the-internet/tables.html` |
| 14 | [the-internet Dropdown](https://the-internet.herokuapp.com/dropdown); the original CEO name scenario: none | `practice-site/the-internet/dropdown.html`; `practice-site/orangehrm-classic/` (always local) |
| 15 | [Selenium web form](https://www.selenium.dev/selenium/web/web-form.html) (file chosen, not sent), [Selenium Downloads](https://www.selenium.dev/selenium/web/downloads/download.html) | `practice-site/selenium/web-form.html`, `practice-site/selenium/downloads/` |
| 16 | [Selenium web form](https://www.selenium.dev/selenium/web/web-form.html), [the-internet Login Page](https://the-internet.herokuapp.com/login) | `practice-site/selenium/web-form.html`, `practice-site/the-internet/login.html` |
| 17 | [Selenium web form](https://www.selenium.dev/selenium/web/web-form.html), [Selenium selectPage](https://www.selenium.dev/selenium/web/selectPage.html) | `practice-site/selenium/web-form.html`, `selectPage.html` |
| 18 | [the-internet Dynamic Controls](https://the-internet.herokuapp.com/dynamic_controls), [Entry Ad](https://the-internet.herokuapp.com/entry_ad), [Infinite Scroll](https://the-internet.herokuapp.com/infinite_scroll) | `practice-site/the-internet/dynamic_controls.html`, `entry_ad.html`, `infinite_scroll.html` |
| 19 | [jQuery UI demos](https://jqueryui.com/resources/demos/): datepicker, autocomplete, selectmenu, menu, tooltip, dialog | `practice-site/jqueryui/` (plain JavaScript, same ids and classes) |
| 20 | [the-internet Broken Images](https://the-internet.herokuapp.com/broken_images), [Status Codes](https://the-internet.herokuapp.com/status_codes), [Geolocation](https://the-internet.herokuapp.com/geolocation), [Basic Auth](https://the-internet.herokuapp.com/basic_auth) (admin/admin, the login it documents) | `practice-site/the-internet/broken_images.html`, `status_codes/200.html`, `geolocation.html`; Basic Auth is served by `PracticeSiteServer` behind the same login |
| 21 | [Selenium web form](https://www.selenium.dev/selenium/web/web-form.html) | `practice-site/selenium/web-form.html` |
| 24 | [OrangeHRM demo](https://opensource-demo.orangehrmlive.com/) | none: always live |

Until December 2026 the lessons ran only on pages that existed in this repository. They now use these public practice pages, which their owners keep for exactly this purpose, and each feature file says what moved and why. Lessons 06 and 14 began as the original "Verify pending timesheet" and "Verify CEO name" OrangeHRM scenarios; OrangeHRM's demo data changes every day and its Job Title list is not a native `<select>`, so they now teach the same waits and `Select` strategies on the-internet's Dynamic Loading and Dropdown pages. The original scenarios themselves, with their 2022 steps and tags (`@GetCEOName`, `@timesheets`), are back too (`directory-search.feature`, `pending-timesheet.feature`): they log in, use the menu and search on a small local copy of the OrangeHRM 4 screens they were written for (`practice-site/orangehrm-classic/`, served locally in both modes), and `24-live-orangehrm/orangehrm-directory-and-time.feature` runs the same two flows on today's OrangeHRM demo. Lesson 16's login rows use `tomsmith` / `SuperSecretPassword!`, and lesson 24 uses `Admin` / `admin123`: the demo logins those sites print on their own pages for everyone.

## Reports

| Report | Location | Open with |
| --- | --- | --- |
| Cucumber HTML | `target/cucumber/cucumber.html` | A browser |
| Allure | `target/allure-results/` | `mvn allure:report` (writes `target/site/allure-maven-plugin/index.html`) or `mvn allure:serve` |
| JUnit XML, JSON | `target/cucumber/`, `target/surefire-reports/` | CI servers such as Jenkins or Azure DevOps |
| Failed scenarios | `target/rerun.txt` | `scripts/rerun-failed.*` |
| Step usage (which steps ran, how often, how long) | `target/cucumber/usage.txt` | A text editor |

## Configuration

| Setting | Default | Override |
| --- | --- | --- |
| `browser` | `chrome` | `-Dbrowser=edge` or `BROWSER=edge` |
| `headless` | `true` | `-Dheadless=false` |
| `timeout.seconds` | `20` | `-Dtimeout.seconds=30` |
| `highlight.elements` | `false` | `-Dhighlight.elements=true` |
| `remote.url` | unset (local browser) | `-Dremote.url=http://localhost:4444` |
| `practice.site` | `live` | `-Dpractice.site=local` or `PRACTICE_SITE=local` for the offline copies |
| `practice.site.host` | `127.0.0.1` | `-Dpractice.site.host=host.docker.internal` for Docker browsers (local copies only) |
| `app.url` | OrangeHRM demo login | `-Dapp.url=...` |
| `ORANGEHRM_USERNAME`, `ORANGEHRM_PASSWORD` | the demo's public login (`orangehrm.demo.*` in `config.properties`) | Environment, CI secret or `.env.local` |
| `OPENAI_API_KEY`, `OPENAI_MODEL` | none, `gpt-5-mini` | Environment or `.env.local` |

Copy [`.env.example`](.env.example) to `.env.local` for local secrets. It is ignored by git.

## Continuous integration

The [CI workflow](.github/workflows/ci.yml) runs on every push and pull request, weekly (Monday) and by hand:

1. **Build and framework checks:** the offline suite.
2. **Browser lessons:** every `@lab` scenario in parallel on Chrome, Firefox and Edge, on the local copies of the practice pages (fast and repeatable).
3. **Selenium Grid:** the same lessons through a `selenium/standalone-chrome` service container.
4. **Live sites:** every browser scenario (`-Plive`: all lessons and the OrangeHRM login) on its live site, on pull requests, weekly and by hand (not on pushes to main, because the sites are not ours). It uses the `ORANGEHRM_USERNAME` and `ORANGEHRM_PASSWORD` repository secrets when they are set and the demo's public login otherwise, and writes the scenario totals to the job summary.

Reports are uploaded as artifacts even when a job fails. The AI key is never given to CI.

## Best practices this repository follows

- Explicit waits only; implicit wait is zero and there are no sleeps.
- Page objects return data; steps assert.
- No static driver or static scenario state; one browser per thread and one `TestContext` per scenario.
- Secrets only from the environment; nothing secret in code, config or reports.
- Visible reruns instead of silent retries.
- Pinned versions with weekly Dependabot updates.

More in [Enterprise notes](docs/enterprise-notes.md).

## Interview preparation

Seven guides with beginner, intermediate and advanced questions, enterprise scenarios, common mistakes, trade-offs and official references. Start with [How to explain this repo in an interview](docs/interview-prep/00-how-to-explain-this-repo.md): a two-minute walkthrough of the framework's layers, design choices, one problem solved and follow-up questions.

1. [Foundations](docs/interview-prep/01-foundations.md)
2. [Cucumber and BDD](docs/interview-prep/02-cucumber-bdd.md)
3. [Selenium core](docs/interview-prep/03-selenium-core.md)
4. [Browser interactions](docs/interview-prep/04-browser-interactions.md)
5. [Framework design](docs/interview-prep/05-framework-design.md)
6. [Execution, reporting and CI/CD](docs/interview-prep/06-execution-ci.md)
7. [AI-assisted testing](docs/interview-prep/07-ai-assisted-testing.md)

## Project documents

- [Learning roadmap](docs/learning-roadmap.md)
- [Setup, execution and troubleshooting](docs/setup-and-troubleshooting.md)
- [Enterprise notes](docs/enterprise-notes.md)
- [Validation report](docs/validation-report.md)
- [Migration notes](docs/migration-notes.md)
- [Changelog](CHANGELOG.md)
- [Contributing](CONTRIBUTING.md) and [Security policy](SECURITY.md)

## Future enhancements

- OrangeHRM versions of a custom drop-down and an autocomplete lesson, once a stable demo record exists.
- Visual comparison and accessibility checks (axe-core) as optional lessons.
- WebDriver BiDi examples: console logs, network interception, basic authentication.
- Managed downloads on Selenium Grid so the download lesson also runs remotely.

## License

[MIT](LICENSE)

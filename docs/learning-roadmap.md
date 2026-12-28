# Learning roadmap

Work through the stages in order. Each step names where to look in this repository and which interview guide goes with it. Steps marked *docs* are covered in writing rather than by a scenario.

| # | Topic | Where in the repository | Interview guide |
| --- | --- | --- | --- |
| 1 | Installation | [Setup guide](setup-and-troubleshooting.md): JDK 25, Maven 3.9, a browser, an IDE | [Foundations](interview-prep/01-foundations.md) |
| 2 | Project setup | `pom.xml`, `src/main` vs `src/test`, `cucumber.properties`, `CucumberRunner` | [Foundations](interview-prep/01-foundations.md) |
| 3 | Basics: Gherkin and BDD | `00-framework/framework-configuration.feature`, tags, Background, Scenario Outline | [Cucumber and BDD](interview-prep/02-cucumber-bdd.md) |
| 4 | Locators | `04-locators/locators.feature`, `LocatorType`, `LocatorsPage` | [Selenium core](interview-prep/03-selenium-core.md) |
| 5 | Assertions | `05-assertions/soft-assertions.feature`, AssertJ `SoftAssertions` | [Selenium core](interview-prep/03-selenium-core.md) |
| 6 | Waits | `06-waits/dynamic-loading.feature`, `BasePage.visible`, `FluentWait` in `FilesPage` | [Selenium core](interview-prep/03-selenium-core.md) |
| 7 | Actions | `07-actions/mouse-and-keyboard-actions.feature`, `ActionsPage` | [Browser interactions](interview-prep/04-browser-interactions.md) |
| 8 | Frames | `08-frames/frames.feature`, `FramesPage` | [Browser interactions](interview-prep/04-browser-interactions.md) |
| 9 | Windows | `09-windows/windows-and-tabs.feature`, `WindowsPage` | [Browser interactions](interview-prep/04-browser-interactions.md) |
| 10 | Alerts | `10-alerts/alerts.feature`, `AlertsPage` | [Browser interactions](interview-prep/04-browser-interactions.md) |
| 11 | JavaScript execution | `11-javascript/javascript-execution.feature`, `JavaScriptUtils` | [Browser interactions](interview-prep/04-browser-interactions.md) |
| 12 | Shadow DOM | `12-shadow-dom/shadow-dom.feature`, `ShadowDomPage` | [Browser interactions](interview-prep/04-browser-interactions.md) |
| 13 | Tables | `13-tables/tables.feature`, `TablesPage` | [Browser interactions](interview-prep/04-browser-interactions.md) |
| 14 | Forms | `14-forms-dropdowns/native-dropdown.feature`, `16-data-driven/registration.feature`, `DropdownStrategy` | [Browser interactions](interview-prep/04-browser-interactions.md) |
| 15 | File upload and download | `15-upload-download/upload-and-download.feature`, download preferences in `DriverManager` | [Browser interactions](interview-prep/04-browser-interactions.md) |
| 16 | Data-driven testing | `16-data-driven/registration.feature`: data tables, Scenario Outline, named Examples | [Cucumber and BDD](interview-prep/02-cucumber-bdd.md) |
| 17 | Page Object Model | `BasePage`, `pages/practice/`, fluent page methods, `TestContext.page(...)` factory | [Framework design](interview-prep/05-framework-design.md) |
| 18 | API testing | *docs*: this repository is UI-only. See the RestAssured learning repositories for API work | [Framework design](interview-prep/05-framework-design.md) |
| 19 | Reporting | Cucumber HTML/JSON/JUnit XML, Allure (`mvn allure:report`), failure screenshots in `BrowserHooks` | [Execution and CI](interview-prep/06-execution-ci.md) |
| 20 | Parallel execution | `-Dcucumber.parallel=true`, `ThreadLocal<WebDriver>`, PicoContainer per scenario | [Execution and CI](interview-prep/06-execution-ci.md) |
| 21 | Docker | `docker-compose.yml` | [Execution and CI](interview-prep/06-execution-ci.md) |
| 22 | Selenium Grid | `remote.url`, `RemoteWebDriver`, `LocalFileDetector`, the Grid CI job | [Execution and CI](interview-prep/06-execution-ci.md) |
| 23 | CI/CD | `.github/workflows/ci.yml`: offline checks, browser matrix, Grid job, manual live job | [Execution and CI](interview-prep/06-execution-ci.md) |
| 24 | Enterprise framework | `24-live-orangehrm/orangehrm-login.feature`, secrets through the environment, profiles | [Framework design](interview-prep/05-framework-design.md) |
| 25 | Best practices | [Enterprise notes](enterprise-notes.md) | All guides, "Best practices" sections |
| 26 | Interview questions | [docs/interview-prep](interview-prep/) | |
| 27 | Real-world scenarios | "Real enterprise scenarios" in each interview guide; `ai/ai-gherkin-drafting.feature` | [AI-assisted testing](interview-prep/07-ai-assisted-testing.md) |
| 28 | Advanced Gherkin and Cucumber | `28-gherkin-advanced/checkout-rules.feature`, `CheckoutTypes`, `CheckoutSteps`: `Rule`, `@ParameterType`, `@DataTableType`, `@DocStringType`, `@BeforeAll`/`@AfterAll` (no browser) | [Cucumber and BDD](interview-prep/02-cucumber-bdd.md) |

## Suggested pace

- **Week 1:** steps 1 to 6. Run `mvn verify`, then `mvn verify -Plab -Dheadless=false -Dhighlight.elements=true` and watch each lesson.
- **Week 2:** steps 7 to 16. For each lesson, break the page object on purpose and read the failure.
- **Week 3:** steps 17 to 24. Run in parallel, start the Grid with Docker, open an Allure report, read the CI workflow line by line.
- **Week 4:** steps 25 to 27. Answer every interview question aloud without looking, then check yourself.

# Migration notes

What changed for anyone who knew an older version of this repository, and what to do about it.

## From the original framework (before November 2026)

| Before | Now | What to do |
| --- | --- | --- |
| JUnit 4 `@RunWith(Cucumber.class)` runners `TestRunner` and `ReRunner` | JUnit Platform `@Suite` `CucumberRunner`; rerun through `scripts/rerun-failed.*` | Run with `mvn verify`; select scenarios with tags or `cucumber.features` |
| WebDriverManager `setup()` calls | Selenium Manager (built into Selenium) | Nothing; drivers are resolved automatically |
| Singleton page objects with `PageFactory` and `@FindBy` fields | Page objects built per use, `By` locators, explicit waits in `BasePage` | Pass the driver to the constructor, or use `context.page(SomePage::new)` |
| `CommonUtils` singleton (properties, screenshots, highlight, drop-downs) | `FrameworkConfig`, `BrowserHooks` screenshots, `JavaScriptUtils`, `DropdownStrategy` | Use the focused class instead of the catch-all |
| `Constants` static fields loaded from `config.properties`, including the demo password | Immutable `FrameworkConfig`; credentials only from the environment or `.env.local` | Set `ORANGEHRM_USERNAME` and `ORANGEHRM_PASSWORD` |
| Steps that logged a match and passed whatever the page showed | Steps that assert | Expect real failures when results are wrong |
| Extent Reports (Spark and PDF) and Allure 2 for Cucumber 7 | Cucumber HTML/JSON/JUnit XML and Allure for Cucumber 8 | `mvn allure:report` |
| Live OrangeHRM Directory and Timesheet scenarios | Since December 2026: the same `Select` and wait lessons on the-internet's Dropdown and Dynamic Loading pages (`14-forms-dropdowns`, `06-waits`) | Run with `-Plab` |
| Opera and Chromium browser options | Chrome, Edge and Firefox | Use `-Dbrowser=chrome|edge|firefox` |

## From the November 2026 version

| Before | Now | What to do |
| --- | --- | --- |
| Default tags `not @ui and not @ai` | Default tags `@framework`; browser lessons need `-Plab` | Add `-Plab` to run browser lessons |
| `UiHooks` in `com.steps` | `BrowserHooks` in `com.support`, for `@lab` and `@ui` (since the naming convention change: `io.github.logeshlodi.cucumberui.support`) | Glue now includes the `support` package |
| Features in one folder | Numbered folders in learning order | Update any IDE run configurations that pointed at old paths |
| `FrameworkConfig` with seven fields | Adds `highlightElements`, `remoteUrl`, `practiceSiteHost` | Code that built the record by hand needs the new fields; use `FrameworkConfig.load()` |
| No licence | MIT licence | None |

## From the December 2026 version (before the live sites)

| Before | Now | What to do |
| --- | --- | --- |
| Every lesson on pages that only existed in `practice-site/` | Lessons open public practice pages by default (`practice.site=live`); `practice-site/the-internet/` and `practice-site/selenium/` hold copies of those pages | Nothing for a live run; add `-Dpractice.site=local` to run offline |
| Lesson page names like `alerts.html` | Names like `the-internet/javascript_alerts` or `selenium/web-form.html` (site key, then the path on that site; see `PracticeSiteUrls`) | Use the new names in `Given the practice page "..." is open` |
| `06_waits/Pending_Timesheet.feature`, `TimesheetPage`, `TimesheetSteps` | `06-waits/dynamic-loading.feature`, `DynamicLoadingPage`, `WaitSteps` | Update IDE run configurations |
| `14_forms_dropdowns/Directory_Search.feature`, `DirectoryPage`, `DirectorySteps` | `14-forms-dropdowns/native-dropdown.feature`, `DropdownPage`, `DropdownSteps` | Update IDE run configurations |
| `@ui` needed `ORANGEHRM_USERNAME` and `ORANGEHRM_PASSWORD` | Falls back to the OrangeHRM demo's public login (`orangehrm.demo.*` in `config.properties`) | Set the variables only for another account |
| Live job manual only (`run_ui=true`) | "Live sites" job (`-Plive`) on pull requests, weekly and by hand | None |
| `FrameworkConfig` without a practice-site mode | Adds `practiceSite` (`PracticeSiteMode`) and `usesLivePracticeSites()` | Use `FrameworkConfig.load()` |


## Naming convention (December 2026)

Folder, class and file names now follow the naming convention shared by every learning repository: one reverse-domain base package, lowercase package names, class names that end in their role, and kebab-case file names. Behaviour, step text, locators and the scenarios CI runs are unchanged.

| Before | Now | What to do |
| --- | --- | --- |
| Packages `com.ai`, `com.config`, `com.utilities`, `com.steps`, `com.support`, `com.runner` | The same names under `io.github.logeshlodi.cucumberui` (for example `io.github.logeshlodi.cucumberui.steps`) | Update imports and IDE glue settings |
| `com.page_objects`, `com.page_objects.practice` | `io.github.logeshlodi.cucumberui.pages`, `...pages.practice` | Update imports |
| `com.webdriver.manager.DriverManager` | `io.github.logeshlodi.cucumberui.driver.DriverManager` | Update imports |
| `RunCucumberTest` | `runner/CucumberRunner` (Surefire includes `**/*Runner.java`) | Run `CucumberRunner` from the IDE |
| `JavaScriptActions` | `JavaScriptUtils` | None |
| `PracticeSite` (local web server), `PracticeSites` (page names to addresses) | `PracticeSiteServer`, `PracticeSiteUrls` | None |
| Feature folders `00_framework` ... `24_live_orangehrm` | `00-framework` ... `24-live-orangehrm` | Update IDE run configurations |
| Feature files such as `Framework_Configuration.feature`, `OrangeHRM_Login.feature`, `Shadow_DOM.feature` | Kebab-case: `framework-configuration.feature`, `orangehrm-login.feature`, `shadow-dom.feature` | Update `-Dcucumber.features` paths |
| `docs/LEARNING_ROADMAP.md`, `SETUP.md`, `ENTERPRISE_PERSPECTIVE.md`, `MIGRATION_NOTES.md`, `VALIDATION_REPORT.md`, `docs/interview/` | `learning-roadmap.md`, `setup-and-troubleshooting.md`, `enterprise-notes.md`, `migration-notes.md`, `validation-report.md`, `docs/interview-prep/` | Update bookmarks |
| Maven `com.logeshlodi.automation:ui-automation-cucumber` | `io.github.logeshlodi:project-cucumber-ui-framework` | None |

## Restored from the old version (December 2026)

A check of the 2022 framework (before November 2026) and the November 2026 version against `main` found these left out. They are back, in the current layout, and run in CI.

| Old item | Now | Runs in |
| --- | --- | --- |
| `Verify_CEO_Name.feature` (`@GetCEOName`): log in, Directory from the menu, job title from the drop-down by text, Search, CEO name | `14-forms-dropdowns/directory-search.feature`, same steps and tag; the drop-down also by value and index, and an empty result | `lab` (local copy), Grid, Live sites |
| `Verify_Pending_TimeSheet.feature` (`@timesheets`): log in, Time from the menu, employee name, View, "No Timesheets Found" | `06-waits/pending-timesheet.feature`, same steps and tag, plus an employee with a pending timesheet | `lab` (local copy), Grid, Live sites |
| `LoginPage`, `HomePage`, `DirectoryPage`, `TimesheetPage` (OrangeHRM 4 locators such as `searchDirectory_job_title`, `searchBtn`, `//ul/li/b`, `Type for hints...`) | `pages/practice/ClassicHomePage`, `DirectoryPage`, `TimesheetPage` with the same locators, on `practice-site/orangehrm-classic/` | as above |
| The same Directory and Time flows on the live OrangeHRM site | `24-live-orangehrm/orangehrm-directory-and-time.feature` on today's OrangeHRM 5 demo (`OrangeHrmMenuPage`, `OrangeHrmDirectoryPage`, `OrangeHrmTimesheetPage`) | `ui`, Live sites |
| `TestRunner` plugin `usage` | `usage:target/cucumber/usage.txt` in `cucumber.properties` | every run |

`orangehrm-classic/` pages have no live address (`PracticeSiteUrls.isLocalOnly`), so scenarios tagged `@local-copy` start the local practice server also when `practice.site=live`. The copy accepts any login and the steps type a placeholder user, not a real one.

Still not carried over, on purpose: Extent Reports (see below), `publish = true` (it uploads the report to reports.cucumber.io), Opera and Chromium, the singleton page objects and `CommonUtils`, the demo login in `Constants`/`config.properties` (now a documented fallback), the two extra log4j2 `.properties` examples (`log4j2.xml` does the same job), and committed screenshots, logs and report output.

## Not carried over, on purpose

- **Extent Reports:** Allure covers the same need with less configuration, and Cucumber's own HTML report needs nothing extra. Extent remains a valid choice; see the ExtentReports_WithPOM repository for that lesson.
- **Azure Application Insights logging, JavaMail and Apache HttpClient dependencies:** they were declared but unused.
- **Committed screenshots, logs and report output:** generated files belong in `target/` and CI artifacts.

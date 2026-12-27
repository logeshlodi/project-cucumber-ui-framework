# Migration notes

What changed for anyone who knew an older version of this repository, and what to do about it.

## From the original framework (before November 2026)

| Before | Now | What to do |
| --- | --- | --- |
| JUnit 4 `@RunWith(Cucumber.class)` runners `TestRunner` and `ReRunner` | JUnit Platform `@Suite` `RunCucumberTest`; rerun through `scripts/rerun-failed.*` | Run with `mvn verify`; select scenarios with tags or `cucumber.features` |
| WebDriverManager `setup()` calls | Selenium Manager (built into Selenium) | Nothing; drivers are resolved automatically |
| Singleton page objects with `PageFactory` and `@FindBy` fields | Page objects built per use, `By` locators, explicit waits in `BasePage` | Pass the driver to the constructor, or use `context.page(SomePage::new)` |
| `CommonUtils` singleton (properties, screenshots, highlight, drop-downs) | `FrameworkConfig`, `BrowserHooks` screenshots, `JavaScriptActions`, `DropdownStrategy` | Use the focused class instead of the catch-all |
| `Constants` static fields loaded from `config.properties`, including the demo password | Immutable `FrameworkConfig`; credentials only from the environment or `.env.local` | Set `ORANGEHRM_USERNAME` and `ORANGEHRM_PASSWORD` |
| Steps that logged a match and passed whatever the page showed | Steps that assert | Expect real failures when results are wrong |
| Extent Reports (Spark and PDF) and Allure 2 for Cucumber 7 | Cucumber HTML/JSON/JUnit XML and Allure for Cucumber 8 | `mvn allure:report` |
| Live OrangeHRM Directory and Timesheet scenarios | Since December 2026: the same `Select` and wait lessons on the-internet's Dropdown and Dynamic Loading pages (`14_forms_dropdowns`, `06_waits`) | Run with `-Plab` |
| Opera and Chromium browser options | Chrome, Edge and Firefox | Use `-Dbrowser=chrome|edge|firefox` |

## From the November 2026 version

| Before | Now | What to do |
| --- | --- | --- |
| Default tags `not @ui and not @ai` | Default tags `@framework`; browser lessons need `-Plab` | Add `-Plab` to run browser lessons |
| `UiHooks` in `com.steps` | `BrowserHooks` in `com.support`, for `@lab` and `@ui` | Glue now includes `com.support` |
| Features in one folder | Numbered folders in learning order | Update any IDE run configurations that pointed at old paths |
| `FrameworkConfig` with seven fields | Adds `highlightElements`, `remoteUrl`, `practiceSiteHost` | Code that built the record by hand needs the new fields; use `FrameworkConfig.load()` |
| No licence | MIT licence | None |

## From the December 2026 version (before the live sites)

| Before | Now | What to do |
| --- | --- | --- |
| Every lesson on pages that only existed in `practice-site/` | Lessons open public practice pages by default (`practice.site=live`); `practice-site/the-internet/` and `practice-site/selenium/` hold copies of those pages | Nothing for a live run; add `-Dpractice.site=local` to run offline |
| Lesson page names like `alerts.html` | Names like `the-internet/javascript_alerts` or `selenium/web-form.html` (site key, then the path on that site; see `PracticeSites`) | Use the new names in `Given the practice page "..." is open` |
| `06_waits/Pending_Timesheet.feature`, `TimesheetPage`, `TimesheetSteps` | `06_waits/Dynamic_Loading.feature`, `DynamicLoadingPage`, `WaitSteps` | Update IDE run configurations |
| `14_forms_dropdowns/Directory_Search.feature`, `DirectoryPage`, `DirectorySteps` | `14_forms_dropdowns/Native_Dropdown.feature`, `DropdownPage`, `DropdownSteps` | Update IDE run configurations |
| `@ui` needed `ORANGEHRM_USERNAME` and `ORANGEHRM_PASSWORD` | Falls back to the OrangeHRM demo's public login (`orangehrm.demo.*` in `config.properties`) | Set the variables only for another account |
| Live job manual only (`run_ui=true`) | "Live sites" job (`-Plive`) on pull requests, weekly and by hand | None |
| `FrameworkConfig` without a practice-site mode | Adds `practiceSite` (`PracticeSiteMode`) and `usesLivePracticeSites()` | Use `FrameworkConfig.load()` |

## Not carried over, on purpose

- **Extent Reports:** Allure covers the same need with less configuration, and Cucumber's own HTML report needs nothing extra. Extent remains a valid choice; see the ExtentReports_WithPOM repository for that lesson.
- **Azure Application Insights logging, JavaMail and Apache HttpClient dependencies:** they were declared but unused.
- **Committed screenshots, logs and report output:** generated files belong in `target/` and CI artifacts.

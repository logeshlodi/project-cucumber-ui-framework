# Changelog

## Unreleased

### Interview notes (December 29, 2026)

- `docs/interview-prep/00-how-to-explain-this-repo.md`: a starting guide with a two-minute answer that walks through the config, driver, page, step, hook, reporting and CI layers, design choices, one problem solved, follow-up questions and improvements. Linked first from the README's Interview preparation list.

- Lessons 17 to 21, for every common control, in the framework's own pattern (feature, step class, page object, local copy of each live page): `17-more-form-fields` (password, text area, datalist, colour, date, range, disabled and read-only inputs, a multiple select; `FormFieldsPage`), `18-dynamic-content` (a control removed or enabled later, a modal that opens by itself, endless scroll; `DynamicContentPage`), `19-widgets` (jQuery UI date picker, autocomplete, select menu, submenu, tooltip, modal dialog; `WidgetsPage`, new `jqueryui` site in `PracticeSiteUrls`), `20-page-health` (broken images, link status codes, location, HTTP Basic auth; `PageHealthPage`, and `PracticeSiteServer` serves the local Basic Auth page behind admin/admin), `21-browser-state` (cookies, local storage, screenshots attached to the report; `BrowserStatePage`). All tagged `@lab`: the lab jobs run them on the local copies in Chrome, Firefox, Edge and on the Grid, and the Live sites job on the real pages.

- Lesson 28, `28-gherkin-advanced/checkout-rules.feature` (tags `@framework @gherkin`, no browser, runs in the default build): `Rule` groups, `@ParameterType` for rupee amounts and card brands, `@DataTableType` and `@DocStringType` turning tables and doc strings into records, and run-once `@BeforeAll`/`@AfterAll` hooks, in `CheckoutTypes` and `CheckoutSteps`. Seven scenarios. Topics drawn from the bookmarked Cucumber tutorials (Arulprasath36/cucumber_tutorials, amuthansakthivel/CucumberJavaProject); the scenarios are new.
- Restored from the old version (2022): the original "Verify CEO name" and "Verify pending timesheet" scenarios with their own steps and tags (`@GetCEOName`, `@timesheets`): `14-forms-dropdowns/directory-search.feature` and `06-waits/pending-timesheet.feature`, on a local copy of the OrangeHRM 4 screens (`practice-site/orangehrm-classic/`: log in, Directory and Time menu, the original locators). Both flows also run on today's OrangeHRM demo (`24-live-orangehrm/orangehrm-directory-and-time.feature`). The `usage` report of the old `TestRunner` is back (`target/cucumber/usage.txt`). See the [migration notes](docs/migration-notes.md#restored-from-the-old-version-december-2026).
- Naming convention (shared by every learning repository): packages moved from `com.*` to `io.github.logeshlodi.cucumberui` (`pages` for `page_objects`, `driver` for `webdriver.manager`); `RunCucumberTest` is now `runner/CucumberRunner`, `JavaScriptActions` is `JavaScriptUtils`, `PracticeSite` and `PracticeSites` are `PracticeSiteServer` and `PracticeSiteUrls`; feature folders and files are kebab-case (`24-live-orangehrm/orangehrm-login.feature`); docs are lowercase kebab-case (`docs/learning-roadmap.md`, `docs/interview-prep/`); Maven coordinates are `io.github.logeshlodi:project-cucumber-ui-framework`. Behaviour, step text and the scenarios CI runs are unchanged. See the [migration notes](docs/migration-notes.md#naming-convention-december-2026).

## 2.1.0 (December 2026): live practice sites

- Every browser lesson now opens a live public practice page by default: the-internet.herokuapp.com (alerts, tables, dynamic loading, hovers, key presses, windows, nested frames, drop-down, login) and Selenium's own test pages at www.selenium.dev/selenium/web/ (web form, mouse interaction, iframes, shadow root, downloads). Each feature file says what moved and why.
- `practice-site/` now holds copies of those live pages (`the-internet/`, `selenium/`) for `-Dpractice.site=local`; the fast CI jobs use them.
- Lessons 06 and 14 moved from the OrangeHRM-style Timesheet and Directory pages to the-internet's Dynamic Loading and Dropdown pages, keeping what they teach.
- The OrangeHRM scenario falls back to the demo's public login, so it runs without secrets.
- New `live` profile and "Live sites" CI job: every browser scenario on its live site, on pull requests, weekly and by hand.

## 2.0.0 (December 2026)

A full modernization that keeps the learning flow. See [migration notes](docs/migration-notes.md) and the [validation report](docs/validation-report.md).

### Phase 4: documentation
- README rewrite, learning roadmap, setup and troubleshooting guide, enterprise perspective, seven interview guides, validation report, migration notes.
- MIT licence, security policy, contributing guide, code owners, issue and pull request templates.

### Phase 3: enterprise execution (#11)
- Parallel scenarios, Selenium Grid through `remote.url`, `docker-compose.yml` with Chrome, Firefox and Edge nodes.
- CI matrix on Chrome, Firefox and Edge plus a Grid job.
- Allure reports and a deliberate rerun script.

### Phase 2: learning topics (#10)
- Lessons 04 to 16 on the bundled practice site: locators, soft assertions, actions, frames, windows, alerts, JavaScript, Shadow DOM, tables, upload and download, data-driven forms.

### Phase 1: foundation (#9)
- Restored the Directory (CEO name) and Pending Timesheet lessons with real assertions on a local practice site.
- PicoContainer dependency injection, `DropdownStrategy`, opt-in element highlighting, enforcer rules, browser CI job.

## 1.0.0 (November 2026)
- Java 25, Cucumber 8 on the JUnit Platform, Selenium 4 with Selenium Manager, optional AI Gherkin drafting, GitHub Actions and Dependabot.

## 0.x (2022 to 2025)
- Original Cucumber 7 + JUnit 4 framework against the OrangeHRM demo, with Extent and Allure reports.

# Interview guide 0: How to explain this repo in an interview

Read this first. Use it when the interviewer says "walk me through your framework", and open the files as you talk.

## Two-minute answer

"This is my Cucumber and Selenium framework in Java. It began as a 2022 OrangeHRM project, and I modernized it in phases in November and December 2026. It is a learning and portfolio repo, not a company project. The stack is Java 25, Maven 3.9 or later (checked by the enforcer), Cucumber 8.1.0 on JUnit Platform 6.1.3 with PicoContainer, Selenium 4.55.0, AssertJ 3.27.7 and Allure 3.2.0. Config is `FrameworkConfig`, an immutable record that reads a `-D` property, then an environment variable, then `.env.local`, then `config.properties`. The driver layer is `DriverManager`, one browser per thread, local or Selenium Grid when `remote.url` is set. Pages extend `BasePage`, which holds the explicit waits. Feature files are numbered by topic, and the step classes share one `TestContext` per scenario through constructor injection. `BrowserHooks` starts the browser only for `@lab` and `@ui` scenarios and attaches a screenshot when a step fails. Reports are Cucumber HTML, JSON and JUnit XML, plus Allure. The default `mvn verify` runs only offline `@framework` scenarios. CI runs the browser lessons in parallel on Chrome, Firefox and Edge against local copies of the practice pages, the same lessons on a Grid service container, and a separate live-sites job. It shows I want tests that fail when the app is wrong, and runs that repeat."

## Design choices and why

- **Tags pick what runs, through Maven profiles** (`pom.xml`): the default is `@framework`, `-Plab` adds the browser lessons, `-Pui` the live OrangeHRM demo, `-Pai` the paid AI example. Nobody starts a browser or a paid call by accident; you must remember the profile.
- **`TestContext` with PicoContainer instead of static state.** Every step class and hook in one scenario gets the same objects, and parallel scenarios never share them.
- **Page objects return data, steps assert.** Pages such as `pages/practice/` stay reusable; the failure message is written where the business rule lives.
- **`PracticeSiteUrls` maps a lesson page to the live site or to the local copy** (`-Dpractice.site=local`, served by `PracticeSiteServer`). Fast CI is repeatable, and the live job still proves the real pages. The cost is keeping the copies in step.
- **Visible reruns instead of silent retries** (`scripts/rerun-failed.*`), so a flaky scenario is seen, not hidden.

## One problem I solved

- **Situation:** the original Directory and Timesheet steps logged a match and passed whatever the page showed.
- **Task:** make the scenarios able to fail when the result is wrong.
- **Action:** I rewrote the steps so they assert, and added negative scenarios.
- **Result:** the tests now fail on wrong results; it is the first row of "Problems the validation found and fixed" in the [validation report](../validation-report.md) and is listed in the [migration notes](../migration-notes.md).

## Follow-up questions to expect

1. **How do you run on Selenium Grid?**
   `docker compose up -d`, then `-Dremote.url=http://localhost:4444`. `DriverManager` switches to a `RemoteWebDriver` when `remote.url` is set.
2. **Where do credentials come from?**
   From the environment, a CI secret or `.env.local`, which git ignores. The OrangeHRM scenario falls back to the demo's public login, so it runs without secrets.
3. **How do you run in parallel?**
   `-Dcucumber.parallel=true -Dcucumber.threads=4`. It is safe because the driver is a `ThreadLocal` and `TestContext` is per scenario.
4. **What does the AI part do, and is it safe in CI?**
   `AiGherkinGenerator` drafts Gherkin with the OpenAI Java SDK under `-Pai`. It makes a paid call, so the key is never given to CI (see [guide 7](07-ai-assisted-testing.md)).

## If they ask what you would improve

- Accessibility checks with axe-core and a visual comparison lesson.
- WebDriver BiDi examples: console logs, network interception, basic authentication.
- Managed downloads on Selenium Grid so the download lesson also runs remotely (README "Future enhancements").

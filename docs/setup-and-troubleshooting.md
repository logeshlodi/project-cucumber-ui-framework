# Setup, execution and troubleshooting

## 1. Install the tools

| Tool | Version | Check |
| --- | --- | --- |
| JDK | 25 or later (Temurin recommended) | `java -version` |
| Maven | 3.9 or later | `mvn -version` (shows the JDK Maven uses) |
| Git | any recent | `git --version` |
| Browser | Chrome, Edge or Firefox | Selenium Manager finds the driver |
| Docker Desktop | optional, for Selenium Grid | `docker compose version` |

On Windows, set `JAVA_HOME` to the JDK folder and add `%JAVA_HOME%\bin` and Maven's `bin` to `Path`. Open a new terminal afterwards.

## 2. Get the code and build it

```powershell
git clone https://github.com/logeshlodi/project-cucumber-ui-framework.git
cd project-cucumber-ui-framework
mvn --batch-mode --no-transfer-progress verify
```

## 3. Commands

| Goal | Command |
| --- | --- |
| Offline checks only | `mvn verify` |
| All browser lessons (live practice sites) | `mvn verify -Plab` |
| The same, offline on the local copies | `mvn verify -Plab -Dpractice.site=local` |
| Every browser scenario, lessons and OrangeHRM | `mvn verify -Plive` |
| Watch them run | `mvn verify -Plab -Dheadless=false -Dhighlight.elements=true` |
| Another browser | `mvn verify -Plab -Dbrowser=firefox` (or `edge`) |
| One lesson by tag | `mvn verify -Plab -Dcucumber.filter.tags="@frames"` |
| One feature file | `mvn verify -Plab -Dcucumber.features=classpath:features/08-frames/frames.feature` |
| In parallel | `mvn verify -Plab -Dcucumber.parallel=true -Dcucumber.threads=4` |
| On Selenium Grid | `docker compose up -d`, then `mvn verify -Plab -Dremote.url=http://localhost:4444` (for the local copies add `-Dpractice.site=local -Dpractice.site.host=host.docker.internal`) |
| Re-run failures | `.\scripts\rerun-failed.ps1 -Plab` or `scripts/rerun-failed.sh -Plab` |
| Allure report | `mvn allure:report` then open `target/site/allure-maven-plugin/index.html`, or `mvn allure:serve` |
| Live OrangeHRM | `mvn verify -Pui` (the demo's public login; set `ORANGEHRM_USERNAME` and `ORANGEHRM_PASSWORD` for another account) |
| AI drafting (billable) | set `OPENAI_API_KEY`, then `mvn verify -Pai` |
| Check every step is defined | `mvn verify -Plab -Dcucumber.execution.dry-run=true` |

## 4. IDE configuration

### IntelliJ IDEA

1. Open the folder; IntelliJ imports `pom.xml` as a Maven project.
2. File > Project Structure > Project SDK: JDK 25. Language level: 25.
3. Install the **Cucumber for Java** and **Gherkin** plugins.
4. Run a feature: right-click it > Run. If steps show as undefined, set the run configuration's glue to `io.github.logeshlodi.cucumberui.steps io.github.logeshlodi.cucumberui.support`.
5. To run with a profile, use the Maven tool window: Profiles > tick `lab`, then Lifecycle > verify.

### Eclipse

1. File > Import > Maven > Existing Maven Projects.
2. Window > Preferences > Java > Installed JREs: add JDK 25 and select it.
3. Install **Cucumber Eclipse Plugin** from the Marketplace for Gherkin editing.
4. Run As > Maven build... with goals `verify` and profiles `lab`.

### VS Code

1. Install the **Extension Pack for Java** and **Cucumber (Gherkin) Full Support**.
2. In settings, point `cucumberautocomplete.steps` at `src/test/java/io/github/logeshlodi/cucumberui/steps/*.java`.
3. Run Maven goals from the Maven panel or the terminal.

## 5. Troubleshooting

| Symptom | Cause and fix |
| --- | --- |
| `JDK 25 or later is required` | Maven runs on an older JDK. Fix `JAVA_HOME`; check with `mvn -version`. |
| `Unable to obtain: chromedriver` | Selenium Manager could not download the driver, often behind a proxy. Set `HTTPS_PROXY`, or install the browser and driver and put the driver on `PATH`. |
| `session not created: ... instance exited` on Linux or Docker | The browser needs `--no-sandbox` and `--disable-dev-shm-usage` (already set in `DriverManager`) and enough `/dev/shm` (`shm_size: 2gb` in Compose). |
| Steps marked undefined | Glue path wrong. It must include `io.github.logeshlodi.cucumberui.steps` and `io.github.logeshlodi.cucumberui.support` (see `cucumber.properties`). |
| Scenarios "skipped" | The tag filter did not match. Default runs only `@framework`; add `-Plab`. |
| `@ui` scenario skipped | `ORANGEHRM_USERNAME`/`ORANGEHRM_PASSWORD` set to blank and the demo login removed from `config.properties`. |
| Lessons fail with "ERR_NAME_NOT_RESOLVED" or time out | No internet, or a proxy blocks the practice sites. Run `-Dpractice.site=local`, or set `HTTPS_PROXY`. |
| A lesson fails on its live page but passes with `-Dpractice.site=local` | The public page changed. Compare it with the copy under `practice-site/` and update the page object and the copy. |
| Grid run cannot open the local copies | Pass `-Dpractice.site.host=host.docker.internal`; on Linux Docker Engine the Compose file maps it with `host-gateway`. |
| Download lesson fails on Grid | Expected: files land on the node. The Grid job excludes `@local-browser`. |
| Check marks show as `?` in the console | The terminal is not UTF-8. On Windows run `chcp 65001`. |

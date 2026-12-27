# Contributing

Thanks for helping improve this learning lab. The aim is examples that a beginner can read top to bottom and an interviewer would recognise as current practice.

## Ground rules

1. **Keep the learning order.** Features live in numbered folders that follow [the learning roadmap](docs/learning-roadmap.md). Put a new lesson in the folder for its topic.
2. **Use a well-known practice site, and keep a local copy.** Browser lessons open public practice pages (the-internet.herokuapp.com, www.selenium.dev/selenium/web/) by default, named like `the-internet/tables` (see `PracticeSiteUrls`). Each one has a copy with the same path under `src/test/resources/practice-site/` for offline runs (`-Dpractice.site=local`) and the fast CI jobs. Never submit real data to a public site.
3. **Assert, don't log.** Every `Then` step must fail when the result is wrong.
4. **No secrets.** Read credentials from the environment through `LocalEnvironment`. Never commit `.env.local`.
5. **Explain the why.** A short comment on the class says what the lesson teaches and when not to use the technique.

## Before opening a pull request

```bash
mvn --batch-mode verify            # offline checks
mvn --batch-mode verify -Plab      # browser lessons on the live sites (needs Chrome, Edge or Firefox)
mvn --batch-mode verify -Plab -Dpractice.site=local   # the same lessons on the local copies
```

Fill in the pull request template, including which commands you ran. CI runs the lessons in Chrome, Firefox, Edge and on a Selenium Grid.

## Adding a lesson

1. Pick a live practice page (add its site to `PracticeSiteUrls` if it is new), then add a copy with the same ids, names and texts under `src/test/resources/practice-site/<site>/<path>` and link it from `index.html`.
2. Add a page object under `src/main/java/io/github/logeshlodi/cucumberui/pages/practice/` that extends `BasePage`.
3. Add step definitions under `src/test/java/io/github/logeshlodi/cucumberui/steps/` that take `TestContext` in their constructor.
4. Add a feature under the right numbered folder, tagged `@lab` plus a topic tag.
5. Add interview questions for the topic under `docs/interview-prep/`.

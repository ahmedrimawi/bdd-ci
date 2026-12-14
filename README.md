# Java • Cucumber + Selenium + JUnit 4

Install Chrome and JDK 17 or 21. Allow internet for Maven dependencies and driver setup.
In IntelliJ IDEA choose File → Open → java-bdd. Load the Maven project and set the Project SDK under File → Project Structure.
Wait for Maven sync. Open src/test/java/qa/RunTest.java and click the green Run icon beside the class.
Alternatively, open the Maven tool window → Lifecycle → test, or run mvn test with Maven installed.

Expect two passed scenarios. Open target/cucumber.html for the report.

## Follow a test

1. src/test/resources/features/login.feature defines behavior. Each Examples row runs separately.
2. RunTest selects features and the qa glue package.
3. LoginSteps starts a fresh browser, maps the sentences to methods, checks the result and quits Chrome.
4. LoginPage contains all Selenium selectors, explicit waits and actions. Its open method loads src/test/resources/login.html, a simulation using dummy data only.

Try adding a row under Examples with username guest, case valid, password practice and message Invalid credentials. Rerun to check the username rule.
For your own test site, change open and selectors in LoginPage, then update feature data and expectations. Keep real secrets out of feature files and reports.
# bdd-ci

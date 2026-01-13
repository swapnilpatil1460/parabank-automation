# ParaBank Automation (mid-level)

Structure: Selenium + Java + TestNG + ExtentReports
Browsers: Chrome, Edge
Parallel: class-level (configured in testng.xml)

How to run:
1. Import as Maven project.
2. Ensure JDK 11+ installed.
3. Run `mvn clean test` or run TestNG suite from IDE.
4. Results: `reports/extent-report.html`

Notes:
- You may need to update locators depending on ParaBank site changes.
- Replace demo credentials in tests with a real test user you create on the site.

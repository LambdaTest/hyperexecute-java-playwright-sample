import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import com.google.gson.JsonObject;
import com.microsoft.playwright.Page;

public class SampleTest2 extends BaseTest {
  String testURL = "https://playwright.dev/";
  String testURLTitle = "Fast and reliable end-to-end testing for modern web apps | Playwright";

  @ParameterizedTest
  @MethodSource("LTCapability#getDefaultTestCapability")
  public void sampleTest1(JsonObject capability) {
    Driver driver = null;
    Page page = null;
    try {
      driver = super.createConnection(capability);
      page = driver.getPage();
      page.navigate(testURL);
      Thread.sleep(200);
      page.setViewportSize(1900, 1050);

      page.locator("text = Get Started").click();
      page.locator("text=Installation").first().isVisible();
      page.locator("text=Trace viewer").first().click();
      page.locator("text=Test Generator").first().click();
      page.locator("text=Release notes").first().click();
      page.locator("text=Annotations").first().click();
      page.locator("text=API testing").first().click();
      page.locator("text=Authentication").first().click();
      page.locator("text=Command line").first().click();
      page.locator("text=Configuration").first().click();
      page.locator("text=Page Object Models").first().click();

      page.locator("text=Parameterize tests").first().click();
      page.locator("text=Reporters").first().click();
      page.locator("text=Retries").first().click();
      page.locator("text=Timeouts").first().click();
      page.locator("text=Visual comparisons").first().click();
      page.locator("text=Fixtures").first().click();
      page.locator("text=TypeScript").first().click();
      page.locator("text=Component testing").first().click();
      page.locator("text=Library").first().click();
      page.locator("text=Auto-waiting").first().click();
      page.locator("text=Authentication").first().click();
      page.locator("text=Browsers").first().click();
      page.locator("text=Chrome Extensions").first().click();
      page.locator("text=Command line").first().click();
      page.locator("text=Dialogs").first().click();
      page.locator("text=Downloads").first().click();
      page.locator("text=Emulation").first().click();
      page.locator("text=Evaluating JavaScript").first().click();
      page.locator("text=Events").first().click();
      page.locator("text=Extensibility").first().click();
      page.locator("text=Frames").first().click();
      page.locator("text=Handles").first().click();
      page.locator("text=Locators").first().click();
      page.locator("text=Navigations").first().click();
      page.locator("text=Network").first().click();
      page.locator("text=Pages").first().click();
      page.locator("text=Page Object Model").first().click();
      page.locator("text=Screenshots").first().click();
      page.locator("text=Videos").first().click();
      page.locator("text=Migration").first().click();
      page.locator("text=Migrating from Protractor").first().click();
      page.locator("text=Integrations").first().click();
      page.locator("text=Docker").first().click();
      page.locator("text=Continuous Integration").first().click();
      page.locator("text=Selenium Grid").first().click();
      page.locator("text=Supported languages").first().click();
      Thread.sleep(2000);
      if (page.title().equalsIgnoreCase("Supported languages | Playwright")) {
        super.setTestStatus("passed", "Title matched", page);
      } else {
        super.setTestStatus("failed", "Title not matched", page);
        fail("Title not matched: " + page.title());
      }
    } catch (Exception e) {
      e.printStackTrace();
      if (page != null) {
        super.setTestStatus("failed", e.getMessage(), page);
      }
      throw new AssertionError(e);
    } finally {
      if (driver != null) {
        super.closeConnection(driver);
      }
    }
  }
}

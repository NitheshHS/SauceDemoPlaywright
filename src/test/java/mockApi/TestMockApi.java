package mockApi;

import com.microsoft.playwright.*;
import org.saucedemo.pages.BasePage;
import org.testng.annotations.Test;


import java.nio.file.Path;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class TestMockApi {

    @Test
    public void testMockApi(){
        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        BrowserContext context = browser.newContext(new Browser.NewContextOptions().setIgnoreHTTPSErrors(true));
        context.tracing().start();
        Page page=context.newPage();
        page.navigate("https://demo.playwright.dev/api-mocking/");
        BasePage basePage=new BasePage(page);
        String body = "[{\"name\":\"Loquat\",\"id\":100}]";
        basePage.mock_api_response( "https://demo.playwright.dev/api-mocking/api/v1/fruits", body);
        page.navigate("https://demo.playwright.dev/api-mocking/");
        assertThat(page.getByText("Strawberry")).isVisible();
        context.tracing().stop(new Tracing.StopOptions().setPath(Path.of("./trace.zip")));
    }
}

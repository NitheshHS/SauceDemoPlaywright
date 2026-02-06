package saucedemo;

import com.microsoft.playwright.*;
import org.saucedemo.fileUtil.Properties;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

public class BaseTest {

    Playwright playwright;
    Browser browser;
    BrowserContext context;
    Page page;
    public Properties prop=null;

    @BeforeSuite
    public void loadUtils(){
        prop=new Properties("./TestData/data.properties");

    }

    @BeforeMethod
    public void setupBrowser() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        context = browser.newContext();
        page = context.newPage();
        page.navigate(prop.getProperty("url"));
    }

    @AfterMethod
    public void tearDown() {
        page.close();
        browser.close();
        playwright.close();
    }

    @AfterSuite
    public void closeUtils(){
        prop.close();
    }


}

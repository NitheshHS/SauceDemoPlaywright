package org.saucedemo.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.qameta.allure.Step;
import org.saucedemo.enums.LocatorStrategy;

import java.util.List;

public class HomePage extends BasePage {

    private Page page;
    private final Locator allProductNames;
    private final Locator jacketProduct;


    public HomePage(Page page) {
        super(page);
        this.page = page;
        this.allProductNames = page.locator("//a[contains(@id, 'product')]/h3");
        this.jacketProduct = getLocator(LocatorStrategy.BY_ALT_TEXT, "Noir jacket");
    }

    @Step("Verify all products are displayed")
    public List<String> verifyAllProductNameDisplayed() {
        return getAllText(allProductNames);
    }

    @Step("select Product {productName}")
    public ProductPage selectProduct(String productName) {
        getLocator(LocatorStrategy.BY_ALT_TEXT, productName).click();
        return new ProductPage(page);
    }
}

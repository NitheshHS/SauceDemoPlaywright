package org.saucedemo.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.qameta.allure.Step;
import org.saucedemo.enums.LocatorStrategy;
import org.testng.Assert;

import java.util.function.LongConsumer;

public class ProductPage extends BasePage{

    private final Locator productSize;
    private final Locator productColor;
    private final Locator addToCartButton;
    private final Locator cartNumber;
    private final Locator checkoutLink;
    private Page page;

    public ProductPage(Page page) {
        super(page);
        this.page=page;
        this.productSize = page.locator("//select[@id='product-select-option-0']");
        this.productColor = page.locator("//select[@id='product-select-option-1']");
        this.addToCartButton = page.locator("input[value='Add to Cart']");
        this.cartNumber = page.locator("//span[@id='cart-target-desktop']/span");
        this.checkoutLink = getLocator(LocatorStrategy.BY_TEXT, "Check Out");
    }

    @Step("Choose product size and color")
    public void chooseProductSizeAndColor(String size, String color){
        selectOption(productSize, size);
        selectOption(productColor, color);
    }

    @Step("click on cart button")
    public void clickOnCart(){
        click(addToCartButton);
    }

    @Step("verify Cart Product count")
    public void verifyCartProductCount(String noOfProduct){
        noOfProduct = String.format("(%s)", noOfProduct);
        String count = cartNumber.innerText(new Locator.InnerTextOptions().setTimeout(2000));
        Assert.assertEquals(count, noOfProduct, String.format("Expected cart count %s, but found %s", noOfProduct, count));
    }

    @Step("click on checkout link")
    public CheckoutPage clickOnCheckoutLink(){
        click(checkoutLink);
        return new CheckoutPage(page);
    }

}

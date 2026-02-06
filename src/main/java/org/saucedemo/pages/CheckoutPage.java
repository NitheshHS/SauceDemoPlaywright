package org.saucedemo.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.qameta.allure.Step;
import org.testng.Assert;

public class CheckoutPage extends  BasePage{


    private final Locator cartProductName;
    private final Locator checkoutButton;
    private Page page;

    public CheckoutPage(Page page) {
        super(page);
        this.page = page;
        this.cartProductName = page.locator("//section[@id='cart']/descendant::div[@class='info']/descendant::a");
        this.checkoutButton  = page.locator("input#checkout");
    }

    @Step("verify the product name in cart")
    public void verifyProductNameInCart(String expectedProductName){
        Assert.assertTrue(getText(cartProductName).contains(expectedProductName));
    }

    @Step("click on checkout button")
    public BillingPage clickOnCheckoutButton(){
        click(checkoutButton);
        return new BillingPage(this.page);
    }

}

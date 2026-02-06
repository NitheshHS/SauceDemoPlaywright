package saucedemo;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.ScreenSize;
import io.qameta.allure.*;
import org.saucedemo.pages.BillingPage;
import org.saucedemo.pages.CheckoutPage;
import org.saucedemo.pages.HomePage;
import org.saucedemo.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;



public class TestProductPage extends BaseTest{


    @Test
    @Description("This test is to verify the product names")
    @Severity(SeverityLevel.MINOR)
    @Owner("Nithesh")
    public void displayAllProductTest() {
        HomePage homePage=new HomePage(page);
        List<String> actualProductNames = homePage.verifyAllProductNameDisplayed();
        List<String> expectedProductNames = List.of("Grey jacket", "Noir jacket", "Striped top");
        Assert.assertEquals(actualProductNames, expectedProductNames);
    }

    @Test
    @Description("This test is to verify the buy functionality")
    @Severity(SeverityLevel.CRITICAL)
    @Owner("Nithesh")
    public void addProductToCartTest() throws InterruptedException {
        //select a product by name
        HomePage homePage=new HomePage(page);
        ProductPage productPage = homePage.selectProduct("Noir jacket");
        productPage.chooseProductSizeAndColor("L","Red");
        //Add product to cart
        productPage.clickOnCart();
        Thread.sleep(3000);
        // verify the product cart count
        productPage.verifyCartProductCount("1");
        // navigate to checkout page
        CheckoutPage checkoutPage = productPage.clickOnCheckoutLink();
        checkoutPage.verifyProductNameInCart("Noir jacket");
        // navigate to Billing page
        BillingPage billingPage = checkoutPage.clickOnCheckoutButton();
        //fill billing address details
        billingPage.enterBillingAddress("nithesh@gmail.com",
                "Nithesh", "Gowda",
                "Bengaluru",
                "Bengaluru Palace, Bengaluru, Karnataka, India",
                "560016");
        // enter card details
        billingPage.enterCardDetails("1263278367626399", "1130", "344");
        // pay
        billingPage.clickOnPayButton();
    }

}

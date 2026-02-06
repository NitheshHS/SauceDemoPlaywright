package org.saucedemo.pages;

import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.qameta.allure.Step;

import java.util.List;

public class BillingPage extends  BasePage{

    private Page page;
    private Locator emailTextField;
    private Locator firstNameTextField;
    private Locator lastNameTextField;
    private Locator addressTextField;
    private Locator addressSuggestionSelectOptions;
    private Locator pinCodeTextField;
    private FrameLocator creditCardNumberFrame;
    private Locator creditCardNumberTextField;
    private FrameLocator cardExpirationDateFrame;
    private Locator cardExpirationDateTextField;
    private FrameLocator cardSecurityCodeFrame;
    private Locator securityCodeTextField;
    private Locator payButton;


    public BillingPage(Page page) {
        super(page);
        this.page = page;
        this.emailTextField = page.locator("input#email");
        this.firstNameTextField = page.getByPlaceholder("First name (optional)");
        this.lastNameTextField = page.getByPlaceholder("Last name");
        this.addressTextField = page.getByPlaceholder("Address");
        this.addressSuggestionSelectOptions = page.locator("ul[id='shipping-address1-options'] span");
        this.pinCodeTextField = page.getByPlaceholder("PIN code");
        this.creditCardNumberFrame = page.frameLocator("//iframe[@title='Field container for: Card number']");
        this.creditCardNumberTextField = this.creditCardNumberFrame.getByPlaceholder("Card number");
        this.cardExpirationDateFrame = page.frameLocator("//iframe[@title='Field container for: Expiration date (MM / YY)']");
        this.cardExpirationDateTextField = this.cardExpirationDateFrame.getByPlaceholder("Expiration date (MM / YY)");
        this.cardSecurityCodeFrame = page.frameLocator("//iframe[@title='Field container for: Security code']");
        this.securityCodeTextField = this.cardSecurityCodeFrame.getByPlaceholder("Security code");
        this.payButton = page.locator("button#checkout-pay-button");
    }

    @Step("enter billing address")
    public void enterBillingAddress(String emailAddress, String firstName, String lastName,
    String address, String selectAddressSelectionText, String pincode) throws InterruptedException {
        typeText(emailTextField, emailAddress);
        typeText(firstNameTextField, firstName);
        typeText(lastNameTextField, lastName);
        typeTextSequentially(addressTextField,address,200);
        waitForLocator("ul[id='shipping-address1-options'] span", 5000);
        List<Locator> addressSuggestions = addressSuggestionSelectOptions.all();
        Thread.sleep(2000);
        for (Locator selectAddress : addressSuggestions) {
            if (selectAddress.innerText().contains(selectAddressSelectionText)) {
                selectAddress.click();
                break;
            }
        }
        Thread.sleep(1000);
        typeText(pinCodeTextField, pincode);
    }

    @Step("Enter card details")
    public void enterCardDetails(String cardNumber, String ExpirationDate, String securityCode){
        typeText(creditCardNumberTextField, cardNumber);
        switchToMainFrame();
        typeTextSequentially(cardExpirationDateTextField, ExpirationDate, 200);
        switchToMainFrame();
        typeText(securityCodeTextField,securityCode);
    }

    @Step("click on pay button")
    public void clickOnPayButton(){
        click(payButton);
    }



}

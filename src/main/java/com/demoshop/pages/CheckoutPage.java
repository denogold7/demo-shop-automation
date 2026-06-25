package com.demoshop.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.qameta.allure.Step;

public class CheckoutPage extends BasePage {

    private static final String URL = "/onepagecheckout";

    private static final String BILLING_NEWSLETTER = "input#Newsletter";
    private static final String BILLING_FIRST_NAME = "input#BillingNewAddress_FirstName";
    private static final String BILLING_LAST_NAME = "input#BillingNewAddress_LastName";
    private static final String BILLING_EMAIL = "input#BillingNewAddress_Email";
    private static final String BILLING_COMPANY = "input#BillingNewAddress_Company";
    private static final String BILLING_COUNTRY = "select#BillingNewAddress_CountryId";
    private static final String BILLING_STATE = "select#BillingNewAddress_StateProvinceId";
    private static final String BILLING_CITY = "input#BillingNewAddress_City";
    private static final String BILLING_ADDRESS1 = "input#BillingNewAddress_Address1";
    private static final String BILLING_ADDRESS2 = "input#BillingNewAddress_Address2";
    private static final String BILLING_ZIP = "input#BillingNewAddress_ZipPostalCode";
    private static final String BILLING_PHONE = "input#BillingNewAddress_PhoneNumber";
    private static final String BILLING_FAX = "input#BillingNewAddress_FaxNumber";
    private static final String BILLING_CONTINUE = "//div[@id='billing-buttons-container']//input[@value='Continue']";

    private static final String SHIPPING_SAME_AS_BILLING = "input#ShipToSameAddress";
    private static final String SHIPPING_CONTINUE = "//div[@id='shipping-buttons-container']//input[@value='Continue']";

    private static final String SHIPPING_METHOD_CONTINUE = "//div[@id='shipping-method-buttons-container']//input[@value='Continue']";

    private static final String PAYMENT_METHOD_CONTINUE = "//div[@id='payment-method-buttons-container']//input[@value='Continue']";
    private static final String PAYMENT_INFO_CONTINUE = "//div[@id='payment-info-buttons-container']//input[@value='Continue']";

    private static final String CONFIRM_ORDER = "//input[@value='Confirm']";
    private static final String ORDER_COMPLETED = "//div[contains(@class,'order-completed')]";
    private static final String ORDER_CONFIRMED_MSG = "//div[contains(@class,'order-completed')]//strong[contains(text(),'successfully')]";
    private static final String CONTINUE_BUTTON = "//input[@value='Continue']";

    private static final String CHECKOUT_AS_GUEST = "input[value='Checkout as Guest']";

    public CheckoutPage(Page page) {
        super(page);
    }

    @Override
    protected String getPageUrl() {
        return URL;
    }

    @Step("Enter billing address: {city}, {country}")
    public CheckoutPage fillBillingAddress(String firstName, String lastName, String email,
                                            String country, String city, String address,
                                            String zip, String phone) {
        if (actions.isVisible(BILLING_FIRST_NAME)) {
            actions.fill(BILLING_FIRST_NAME, firstName);
            actions.fill(BILLING_LAST_NAME, lastName);
            actions.fill(BILLING_EMAIL, email);
            actions.selectOption(BILLING_COUNTRY, country);
            actions.fill(BILLING_CITY, city);
            actions.fill(BILLING_ADDRESS1, address);
            actions.fill(BILLING_ZIP, zip);
            actions.fill(BILLING_PHONE, phone);
        }
        return this;
    }

    @Step("Continue from billing")
    public CheckoutPage continueBilling() {
        page.locator(BILLING_CONTINUE).waitFor(new Locator.WaitForOptions().setTimeout(5000));
        page.waitForTimeout(5000);
        page.locator(BILLING_CONTINUE).scrollIntoViewIfNeeded();
        page.waitForTimeout(2000);
        page.locator(BILLING_CONTINUE).click();
        page.waitForTimeout(5000);
        return this;
    }

    @Step("Continue from shipping address")
    public CheckoutPage continueShipping() {
        page.waitForTimeout(5000);
        if (page.locator(SHIPPING_CONTINUE).isVisible()) {
            page.locator(SHIPPING_CONTINUE).scrollIntoViewIfNeeded();
            page.waitForTimeout(2000);
            page.locator(SHIPPING_CONTINUE).click();
            page.waitForTimeout(5000);
        }
        return this;
    }

    @Step("Select shipping method: {method}")
    public CheckoutPage selectShippingMethod(String method) {
        page.waitForTimeout(5000);
        String radio = String.format("//label[contains(normalize-space(),'%s')]/preceding-sibling::input[@type='radio']", method);
        if (page.locator(radio).first().isVisible()) {
            page.waitForTimeout(2000);
            page.locator(radio).first().click();
        }
        page.locator(SHIPPING_METHOD_CONTINUE).scrollIntoViewIfNeeded();
        page.waitForTimeout(2000);
        page.locator(SHIPPING_METHOD_CONTINUE).click();
        page.waitForTimeout(5000);
        return this;
    }

    @Step("Select payment method: {method}")
    public CheckoutPage selectPaymentMethod(String method) {
        page.waitForTimeout(5000);
        String radio = String.format("//label[contains(normalize-space(),'%s')]/preceding-sibling::input[@type='radio']", method);
        if (page.locator(radio).first().isVisible()) {
            page.waitForTimeout(2000);
            page.locator(radio).first().click();
        }
        page.locator(PAYMENT_METHOD_CONTINUE).scrollIntoViewIfNeeded();
        page.waitForTimeout(2000);
        page.locator(PAYMENT_METHOD_CONTINUE).click();
        page.waitForTimeout(5000);
        return this;
    }

    @Step("Continue payment info")
    public CheckoutPage continuePaymentInfo() {
        page.waitForTimeout(5000);
        page.locator(PAYMENT_INFO_CONTINUE).waitFor(new Locator.WaitForOptions().setTimeout(10000));
        page.locator(PAYMENT_INFO_CONTINUE).scrollIntoViewIfNeeded();
        page.waitForTimeout(2000);
        page.locator(PAYMENT_INFO_CONTINUE).click();
        page.locator(CONFIRM_ORDER).waitFor(new Locator.WaitForOptions().setTimeout(10000));
        page.waitForTimeout(5000);
        return this;
    }

    @Step("Confirm order")
    public CheckoutPage confirmOrder() {
        page.waitForTimeout(5000);
        page.locator(CONFIRM_ORDER).scrollIntoViewIfNeeded();
        page.waitForTimeout(2000);
        page.locator(CONFIRM_ORDER).click();
        page.locator(ORDER_CONFIRMED_MSG).waitFor(new Locator.WaitForOptions().setTimeout(10000));
        page.waitForTimeout(5000);
        return this;
    }

    @Step("Place full order as logged-in user")
    public CheckoutPage placeOrder(String country, String city, String address,
                                    String zip, String phone) {
        continueBilling();
        continueShipping();
        page.waitForTimeout(1000);
        selectShippingMethod("Ground (0.00)");
        selectPaymentMethod("Money order");
        continuePaymentInfo();
        return confirmOrder();
    }

    public String getOrderNumber() {
        page.locator(ORDER_COMPLETED).waitFor(new Locator.WaitForOptions().setTimeout(15000));
        String text = page.locator(ORDER_COMPLETED).textContent();
        java.util.regex.Matcher m = java.util.regex.Pattern.compile("\\d+").matcher(text);
        return m.find() ? m.group() : "";
    }

    public String getConfirmationMessage() {
        page.locator(ORDER_CONFIRMED_MSG).waitFor(new Locator.WaitForOptions().setTimeout(15000));
        return page.locator(ORDER_CONFIRMED_MSG).textContent();
    }

    @Step("Continue after order completion")
    public HomePage continueAfterOrder() {
        actions.click(CONTINUE_BUTTON);
        wait.forPageLoad();
        return new HomePage(page);
    }

    public boolean isCheckoutVisible() {
        return actions.isVisible(BILLING_FIRST_NAME) || actions.isVisible(CHECKOUT_AS_GUEST);
    }
}

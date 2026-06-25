package com.demoshop.pages;

import com.microsoft.playwright.Page;
import io.qameta.allure.Step;

import java.util.List;

public class CartPage extends BasePage {

    private static final String URL = "/cart";

    private static final String CART_ITEMS = "//table[@class='cart']/tbody/tr";
    private static final String PRODUCT_NAME = "//a[@class='product-name']";
    private static final String PRODUCT_PRICE = "//span[@class='product-unit-price']";
    private static final String PRODUCT_QTY = "//input[contains(@name,'itemquantity')]";
    private static final String PRODUCT_TOTAL = "//span[@class='product-subtotal']";
    private static final String UPDATE_CART = "input[name='updatecart']";
    private static final String CONTINUE_SHOPPING = "//input[@value='Continue shopping']";
    private static final String ESTIMATE_SHIPPING = "//a[@href='#estimate-shipping-popup']";
    private static final String DISCOUNT_CODE = "input#discountcouponcode";
    private static final String APPLY_DISCOUNT = "input[value='Apply coupon']";
    private static final String GIFT_CARD = "input#giftcardcouponcode";
    private static final String APPLY_GIFT_CARD = "input[value='Apply gift card']";
    private static final String CHECKOUT_BUTTON = "//*[@value='Checkout' or @name='checkout' or contains(@class,'checkout-button')]";
    private static final String TERMS_CHECKBOX = "input#termsofservice";
    private static final String EMPTY_CART_MSG = "//div[@class='order-summary-content']";
    private static final String TOTAL_PRICE = "//span[@class='product-subtotal']";
    private static final String REMOVE_CHECKBOX = "//input[@name='removefromcart']";
    private static final String CART_TOTAL = "//span[@class='value-summary']//strong";

    public CartPage(Page page) {
        super(page);
    }

    @Override
    protected String getPageUrl() {
        return URL;
    }

    @Step("Accept terms of service")
    public CartPage acceptTerms() {
        actions.check(TERMS_CHECKBOX);
        return this;
    }

    @Step("Proceed to checkout")
    public CheckoutPage proceedToCheckout() {
        acceptTerms();
        page.waitForTimeout(5000);
        page.locator(CHECKOUT_BUTTON).first().click();
        wait.forPageLoad();
        page.waitForTimeout(5000);
        return new CheckoutPage(page);
    }

    @Step("Update quantity for item {index} to {quantity}")
    public CartPage updateQuantity(int index, String quantity) {
        actions.fill(String.format("(//input[contains(@name,'itemquantity')])[%d]", index + 1), quantity);
        return this;
    }

    @Step("Click Update Shopping Cart")
    public CartPage updateCart() {
        actions.click(UPDATE_CART);
        wait.forPageLoad();
        return this;
    }

    @Step("Remove item {index}")
    public CartPage removeItem(int index) {
        actions.check(String.format("(//input[@name='removefromcart'])[%d]", index + 1));
        actions.click(UPDATE_CART);
        wait.forPageLoad();
        return this;
    }

    @Step("Remove all items")
    public CartPage removeAllItems() {
        List<Boolean> checkboxes = page.locator(REMOVE_CHECKBOX).all().stream()
                .peek(locator -> locator.check())
                .map(locator -> true)
                .toList();
        if (!checkboxes.isEmpty()) {
            actions.click(UPDATE_CART);
            wait.forPageLoad();
        }
        return this;
    }

    public List<String> getProductNames() {
        return actions.getTexts(CART_ITEMS + PRODUCT_NAME);
    }

    public List<String> getProductPrices() {
        return page.locator(CART_ITEMS + PRODUCT_PRICE).allTextContents();
    }

    public String getTotal() {
        return actions.getText(CART_TOTAL);
    }

    public boolean isEmpty() {
        return actions.isVisible(EMPTY_CART_MSG);
    }

    public int getItemCount() {
        return page.locator(CART_ITEMS).count();
    }

    @Step("Apply discount code: {code}")
    public CartPage applyDiscountCode(String code) {
        actions.fill(DISCOUNT_CODE, code);
        actions.click(APPLY_DISCOUNT);
        wait.forPageLoad();
        return this;
    }

    @Step("Continue shopping")
    public void continueShopping() {
        actions.click(CONTINUE_SHOPPING);
        wait.forPageLoad();
    }

    @Step("Clear cart for fresh state")
    public void clearCart() {
        navigate();
        if (!isEmpty()) {
            removeAllItems();
        }
    }
}

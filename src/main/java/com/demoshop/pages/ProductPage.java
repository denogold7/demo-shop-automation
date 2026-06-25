package com.demoshop.pages;

import com.microsoft.playwright.Page;
import io.qameta.allure.Step;

import java.util.List;

public class ProductPage extends BasePage {

    private static final String PRODUCT_NAME = "div.product-name h1";
    private static final String PRODUCT_PRICE = "span#price-value-\\d+";
    private static final String PRODUCT_SKU = "div.sku span";
    private static final String PRODUCT_DESCRIPTION = "div.product-desc";
    private static final String ADD_TO_CART = "input#add-to-cart-button-\\d+";
    private static final String ADD_TO_WISHLIST = "input#add-to-wishlist-button-\\d+";
    private static final String EMAIL_A_FRIEND = "input[value='Email a friend']";
    private static final String ADD_YOUR_REVIEW = "a[href$='/productreviews/\\d+']";
    private static final String QUANTITY_INPUT = "input.qty-input";
    private static final String MINI_CART_QTY = "span.cart-qty";
    private static final String PRODUCT_RETAIL_PRICE = "//span[@class='price-value-\\d+']";
    private static final String BAR_NOTIFICATION = "div#bar-notification";
    private static final String BAR_NOTIFICATION_CONTENT = "div#bar-notification p";
    private static final String CLOSE_NOTIFICATION = "span.close";

    public ProductPage(Page page) {
        super(page);
    }

    @Override
    protected String getPageUrl() {
        return "";
    }

    public String getProductName() {
        return actions.getText(PRODUCT_NAME);
    }

    public String getProductPrice() {
        return actions.getText(PRODUCT_PRICE);
    }

    public String getProductSku() {
        return actions.getText(PRODUCT_SKU);
    }

    public String getProductDescription() {
        return actions.getText(PRODUCT_DESCRIPTION);
    }

    @Step("Set quantity: {quantity}")
    public ProductPage setQuantity(String quantity) {
        actions.fill(QUANTITY_INPUT, quantity);
        return this;
    }

    @Step("Add to cart")
    public ProductPage addToCart() {
        actions.click("//input[contains(@id,'add-to-cart-button')]");
        page.waitForTimeout(5000);
        return this;
    }

    @Step("Add to wishlist")
    public ProductPage addToWishlist() {
        actions.click(ADD_TO_WISHLIST);
        wait.forElementVisible(BAR_NOTIFICATION);
        return this;
    }

    @Step("Close notification bar")
    public ProductPage closeNotification() {
        if (actions.isVisible(CLOSE_NOTIFICATION)) {
            actions.click(CLOSE_NOTIFICATION);
        }
        return this;
    }

    @Step("Navigate to cart from notification")
    public CartPage goToCartFromNotification() {
        actions.click(BAR_NOTIFICATION + " a");
        wait.forPageLoad();
        return new CartPage(page);
    }

    public String getNotificationText() {
        return actions.getText(BAR_NOTIFICATION_CONTENT);
    }

    public boolean isNotificationVisible() {
        return actions.isVisible(BAR_NOTIFICATION);
    }

    @Step("Go to shopping cart")
    public CartPage goToCart() {
        actions.click("a.ico-cart");
        wait.forPageLoad();
        return new CartPage(page);
    }

    public String getCartQuantity() {
        return actions.getText(MINI_CART_QTY).replaceAll("[()]", "");
    }
}

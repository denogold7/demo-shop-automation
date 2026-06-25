package com.demoshop.factories;

import com.demoshop.pages.*;
import com.microsoft.playwright.Page;

public class PageFactory {

    private final Page page;

    public PageFactory(Page page) {
        this.page = page;
    }

    public HomePage createHomePage() {
        return new HomePage(page);
    }

    public LoginPage createLoginPage() {
        return new LoginPage(page);
    }

    public RegisterPage createRegisterPage() {
        return new RegisterPage(page);
    }

    public ProductListingPage createProductListingPage() {
        return new ProductListingPage(page);
    }

    public ProductPage createProductPage() {
        return new ProductPage(page);
    }

    public CartPage createCartPage() {
        return new CartPage(page);
    }

    public CheckoutPage createCheckoutPage() {
        return new CheckoutPage(page);
    }
}

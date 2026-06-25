package com.demoshop.pages;

import com.demoshop.domain.enums.ProductCategory;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.qameta.allure.Step;

import java.util.List;

public class HomePage extends BasePage {

    private static final String URL = "/";

    private static final String LOGIN_LINK = "a.ico-login";
    private static final String REGISTER_LINK = "a.ico-register";
    private static final String CART_LINK = "a.ico-cart";
    private static final String CART_QTY = "span.cart-qty";
    private static final String SEARCH_INPUT = "input#small-searchterms";
    private static final String SEARCH_BUTTON = "input[value='Search']";
    private static final String CATEGORY_LINK = "//ul[@class='top-menu']//a[contains(text(),'%s')]";
    private static final String FEATURED_PRODUCT = "div.product-grid .product-item";
    private static final String PRODUCT_TITLE = ".product-title a";
    private static final String LOGGED_USER = "a.account";
    private static final String LOGOUT_LINK = "a.ico-logout";
    private static final String WISHLIST_LINK = "a.ico-wishlist";
    private static final String ADD_TO_CART_BUTTON = "input[value='Add to cart']";

    public HomePage(Page page) {
        super(page);
    }

    @Override
    protected String getPageUrl() {
        return URL;
    }

    @Step("Click Login link")
    public LoginPage clickLogin() {
        actions.click(LOGIN_LINK);
        return new LoginPage(page);
    }

    @Step("Click Register link")
    public RegisterPage clickRegister() {
        actions.click(REGISTER_LINK);
        return new RegisterPage(page);
    }

    @Step("Open category: {category}")
    public ProductListingPage openCategory(ProductCategory category) {
        String xpath = String.format(CATEGORY_LINK, category.name().charAt(0) + category.name().substring(1).toLowerCase().replace("_and_", " & ").replace("_", " "));
        actions.click(xpath);
        wait.forPageLoad();
        return new ProductListingPage(page);
    }

    @Step("Search for product: {query}")
    public void search(String query) {
        actions.fill(SEARCH_INPUT, query);
        actions.click(SEARCH_BUTTON);
        wait.forPageLoad();
    }

    @Step("Get featured product names")
    public List<String> getFeaturedProductNames() {
        return actions.getTexts(FEATURED_PRODUCT + " " + PRODUCT_TITLE);
    }

    @Step("Click on product: {productName}")
    public ProductPage clickProduct(String productName) {
        page.locator(PRODUCT_TITLE).filter(new Locator.FilterOptions().setHasText(productName)).click();
        wait.forPageLoad();
        return new ProductPage(page);
    }

    @Step("Add first featured product to cart")
    public ProductPage addFirstProductToCart() {
        actions.click(FEATURED_PRODUCT + " " + ADD_TO_CART_BUTTON);
        return new ProductPage(page);
    }

    @Step("Go to shopping cart")
    public CartPage goToCart() {
        actions.click(CART_LINK);
        wait.forPageLoad();
        return new CartPage(page);
    }

    public String getCartQuantity() {
        return actions.getText(CART_QTY).replaceAll("[()]", "");
    }

    public String getLoggedUserName() {
        return actions.getText(LOGGED_USER);
    }

    public boolean isLoggedIn() {
        return actions.isVisible(LOGGED_USER);
    }

    public boolean isLogoutVisible() {
        return actions.isVisible(LOGOUT_LINK);
    }

    @Step("Logout")
    public void logout() {
        actions.click(LOGOUT_LINK);
        wait.forPageLoad();
    }

    @Step("Go to wishlist")
    public void goToWishlist() {
        actions.click(WISHLIST_LINK);
        wait.forPageLoad();
    }
}

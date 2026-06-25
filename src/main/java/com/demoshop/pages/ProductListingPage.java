package com.demoshop.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.qameta.allure.Step;

import java.util.List;

public class ProductListingPage extends BasePage {

    private static final String URL_PATTERN = "/%s";

    private static final String PRODUCT_ITEMS = "div.product-item";
    private static final String PRODUCT_TITLE = ".product-title a";
    private static final String PRODUCT_PRICE = "span.price.actual";
    private static final String ADD_TO_CART_BUTTON = "input[value='Add to cart']";
    private static final String ADD_TO_WISHLIST_BUTTON = "input[value='Add to wishlist']";
    private static final String PRODUCT_COMPARE_BUTTON = "input[value='Add to compare list']";
    private static final String SORT_BY_DROPDOWN = "select#products-orderby";
    private static final String DISPLAY_PER_PAGE = "select#products-pagesize";
    private static final String VIEW_AS = "select#products-viewmode";
    private static final String PAGE_TITLE = "div.page-title h1";
    private static final String BREADCRUMB = "div.breadcrumb";

    private final String categorySlug;

    public ProductListingPage(Page page) {
        super(page);
        this.categorySlug = "";
    }

    public ProductListingPage(Page page, String categorySlug) {
        super(page);
        this.categorySlug = categorySlug;
    }

    @Override
    protected String getPageUrl() {
        return categorySlug.isEmpty() ? "" : String.format(URL_PATTERN, categorySlug);
    }

    public List<String> getProductNames() {
        return actions.getTexts(PRODUCT_TITLE);
    }

    public List<String> getProductPrices() {
        return actions.getTexts(PRODUCT_PRICE);
    }

    @Step("Select product by name: {productName}")
    public ProductPage selectProduct(String productName) {
        page.locator(PRODUCT_TITLE)
                .filter(new Locator.FilterOptions().setHasText(productName))
                .first()
                .click();
        wait.forPageLoad();
        return new ProductPage(page);
    }

    @Step("Add product to cart: {productName}")
    public ProductListingPage addToCart(String productName) {
        page.locator(PRODUCT_ITEMS)
                .filter(new Locator.FilterOptions().setHasText(productName))
                .locator(ADD_TO_CART_BUTTON)
                .click();
        wait.forElementVisible("//div[@id='bar-notification' and contains(@style,'display: block')]");
        return this;
    }

    @Step("Get category page title")
    public String getCategoryTitle() {
        return actions.getText(PAGE_TITLE);
    }

    public int getProductCount() {
        return page.locator(PRODUCT_ITEMS).count();
    }

    @Step("Sort products by: {sortBy}")
    public ProductListingPage sortBy(String sortBy) {
        actions.selectOption(SORT_BY_DROPDOWN, sortBy);
        wait.forPageLoad();
        return this;
    }

    @Step("Set products per page: {count}")
    public ProductListingPage setPageSize(String count) {
        actions.selectOption(DISPLAY_PER_PAGE, count);
        wait.forPageLoad();
        return this;
    }
}

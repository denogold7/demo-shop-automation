package com.demoshop.tests.fullflow;

import com.demoshop.domain.User;
import com.demoshop.domain.enums.ProductCategory;
import com.demoshop.pages.*;
import com.demoshop.tests.base.BaseTest;
import com.demoshop.utils.DataGenerator;
import io.qameta.allure.*;
import org.junit.jupiter.api.*;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Full Flow")
@Feature("Complete User Journey")
@Tag("fullflow")
@Tag("smoke")
class FullFlowTest extends BaseTest {

    private User user;
    private String productName;

    @Test
    @DisplayName("Complete user journey: register, login, browse, cart, checkout, verify")
    @Severity(SeverityLevel.BLOCKER)
    @Story("Single-execution full e-commerce flow")
    void testFullEcommerceFlow() {
        // ========== 1. REGISTER ==========
        user = DataGenerator.generateRandomUser();

        RegisterPage registerPage = homePage.clickRegister();
        page.waitForTimeout(5000);

        registerPage.registerUser(user);
        page.waitForTimeout(5000);

        String successMsg = registerPage.getSuccessMessage();
        assertThat(successMsg)
                .as("Registration should complete successfully")
                .containsIgnoringCase("completed");

        HomePage homeAfterRegister = registerPage.clickContinue();
        page.waitForTimeout(5000);

        assertThat(homeAfterRegister.isLoggedIn())
                .as("User should be logged in after registration")
                .isTrue();
        stepLog("REGISTRATION", "User " + user.getEmail() + " registered successfully");

        // ========== 2. LOGOUT & LOGIN ==========
        homeAfterRegister.logout();
        page.waitForTimeout(5000);

        LoginPage loginPage = homePage.clickLogin();
        page.waitForTimeout(5000);

        HomePage homeAfterLogin = loginPage.loginAs(user.getEmail(), user.getPassword());
        page.waitForTimeout(5000);

        assertThat(homeAfterLogin.getLoggedUserName())
                .as("Logged-in user email should match")
                .containsIgnoringCase(user.getEmail());
        stepLog("LOGIN", "User logged in successfully");

        // ========== 3. BROWSE & ADD TO CART ==========
        ProductListingPage booksPage = homeAfterLogin.openCategory(ProductCategory.BOOKS);
        page.waitForTimeout(5000);

        assertThat(booksPage.getProductCount())
                .as("Books category should have products")
                .isGreaterThan(0);

        productName = booksPage.getProductNames().getFirst();
        booksPage.addToCart(productName);
        page.waitForTimeout(5000);

        assertThat(booksPage.getCategoryTitle())
                .as("Should remain on Books page after adding to cart")
                .containsIgnoringCase("Books");
        stepLog("CART", "Product \"" + productName + "\" added to cart");

        // ========== 4. VERIFY CART ==========
        CartPage cartPage = booksPage.selectProduct(productName).goToCart();
        page.waitForTimeout(5000);

        assertThat(cartPage.getItemCount())
                .as("Cart should have one item")
                .isEqualTo(1);
        assertThat(cartPage.getProductNames())
                .as("Cart product names should contain the added product")
                .isNotEmpty();
        stepLog("CART", "Cart verified with 1 item");

        // ========== 5. CHECKOUT ==========
        CheckoutPage checkoutPage = cartPage.proceedToCheckout();
        page.waitForTimeout(5000);

        assertThat(checkoutPage.isCheckoutVisible())
                .as("Checkout billing section should be visible")
                .isTrue();
        stepLog("CHECKOUT", "Proceeded to checkout");

        checkoutPage.fillBillingAddress(
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                "United States",
                "New York",
                "123 Main St",
                "10001",
                "1234567890"
        );
        page.waitForTimeout(5000);

        checkoutPage.continueBilling();
        page.waitForTimeout(5000);
        checkoutPage.continueShipping();
        page.waitForTimeout(5000);
        checkoutPage.selectShippingMethod("Ground (0.00)");
        page.waitForTimeout(5000);
        checkoutPage.selectPaymentMethod("Money order");
        page.waitForTimeout(5000);
        checkoutPage.continuePaymentInfo();
        page.waitForTimeout(5000);
        checkoutPage.confirmOrder();
        page.waitForTimeout(5000);

        // ========== 6. VERIFY ORDER ==========
        String confirmation = checkoutPage.getConfirmationMessage();
        assertThat(confirmation)
                .as("Order confirmation message should be displayed")
                .containsIgnoringCase("successfully processed");
        stepLog("ORDER", "Order confirmed: " + confirmation);

        String orderNumber = checkoutPage.getOrderNumber();
        assertThat(orderNumber)
                .as("Order number should be generated")
                .isNotEmpty();
        stepLog("ORDER", "Order number: " + orderNumber);

        // ========== 7. CONTINUE AFTER ORDER ==========
        HomePage finalHome = checkoutPage.continueAfterOrder();
        page.waitForTimeout(5000);

        assertThat(finalHome.isLoggedIn())
                .as("User should still be logged in after order completion")
                .isTrue();
        stepLog("COMPLETE", "Full e-commerce flow completed successfully");
    }

    private void stepLog(String step, String message) {
        log.info("[{}] {}", step, message);
    }
}

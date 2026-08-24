package tests;

import PageObjects.CartPage;
import PageObjects.ProductsPage;
import TestComponents.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutFillDataTests extends BaseTest {

    String productName = "Sauce Labs Backpack";

    @Test
    public void fillDataCheckout () {
        ProductsPage productsPage = loginPage.loginApp("standard_user", "secret_sauce");
        productsPage.getProductByName(productName);
        productsPage.addProductByNameToCart(productName);
        CartPage cartPage = productsPage.goToCartPage();
        Boolean matchResult = cartPage.verifyProductInCartByName(productName);
        Assert.assertTrue(matchResult);

    }


}

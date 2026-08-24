package tests;

import PageObjects.CartPage;
import PageObjects.ProductsPage;
import TestComponents.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AddProductTests extends BaseTest {

    String productName = "Sauce Labs Backpack";

    @Test
    public void addProductByName () {
        ProductsPage productsPage = loginPage.loginApp("standard_user", "secret_sauce");
        productsPage.getProductByName(productName);
        productsPage.addProductByNameToCart(productName);
        CartPage cartPage = productsPage.goToCartPage();
        Boolean matchResult = cartPage.verifyProductInCartByName(productName);
        Assert.assertTrue(matchResult);
    }

    @Test
    public void addAllProductsToCart(){
        ProductsPage productsPage = loginPage.loginApp("standard_user", "secret_sauce");
        productsPage.addAllProducts();
        productsPage.scrollPageToPoint(0,0);
        CartPage cartPage = productsPage.goToCartPage();
        Boolean matchResult = cartPage.verifyProductInCartByName(productName);
        Assert.assertTrue(matchResult);
    }

}

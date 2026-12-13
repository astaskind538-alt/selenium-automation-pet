package Tests;

import BaseTest.BaseTest;
import model.ProductData;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

public class MainBusinessFlowTest extends BaseTest {
    @Test
    public void verifyOfSuccessfulPurchase() throws IOException{
        homePage.openCatalog();
        ProductData productData = catalogPage.getFirstProductData();
        catalogPage.addProductToCart();
        Assert.assertTrue(cartPage.firstProductNameMatches(productData), "Name mismatch");
        Assert.assertTrue(cartPage.firstProductPriceMatches(productData), "Price mismatch");
        System.out.println("Name and price of the Product is correct");
        cartPage.goToCheckout();
    }
}

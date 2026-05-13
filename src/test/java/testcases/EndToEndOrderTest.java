package testcases;


import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.CheckoutPage;
import pages.HomePage;
import pages.LoginPage;
import pages.ProductPage;
import utils.ExcelUtil;
import utils.XMLReader;

public class EndToEndOrderTest extends BaseTest {

    /**
     * DataProvider fetching data from Excel
     * Columns: Email | Password | Search
     */
    @DataProvider(name = "orderData", parallel = true)
    public Object[][] getOrderData() {
        return ExcelUtil.getTestData();
    }

    @Test(dataProvider = "orderData")
    public void placeOrder(String email,
                           String password,
                           String searchKeyword) throws Exception {

        test.info("Starting EndtoEnd Order Test");

        //  Login
        LoginPage login = new LoginPage(driver);
        login.login(email, password);
        test.info("Logged in using Excel data");

        //  Search product
        HomePage home = new HomePage(driver);
        home.search(searchKeyword);
        test.info("Searched product: " + searchKeyword);

        //  Add product to cart
        ProductPage product = new ProductPage(driver);
        product.addProduct();
        test.info("Product added to cart");

        //  Cart & checkout
        CartPage cart = new CartPage(driver);
        cart.checkout();
        test.info("Checkout initiated");

        //  Complete checkout using XML data
        CheckoutPage checkout = new CheckoutPage(driver);
        String confirmationMessage =
                checkout.completeCheckout(
                        XMLReader.get("billingAddress")
                );
       Thread.sleep(5000);
        //  Assertion (MANDATORY)
        Assert.assertTrue(
                confirmationMessage.contains("Your order has been successfully processed!"),
                "Order confirmation not displayed"
        );

        test.pass(" Order placed successfully");
    }
}

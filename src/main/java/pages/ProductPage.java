package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import utils.WaitUtil;

public class ProductPage {

    WebDriver driver;

    @FindBy(xpath = "(//h2[@class='product-title']/a)[1]")
    WebElement product;

    @FindBy(xpath = "//input[contains(@id,'add-to-cart')]")
    WebElement addToCart;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void addProduct() {
        WaitUtil.clickable(driver, product).click();
        WaitUtil.clickable(driver, addToCart).click();
    }
}
package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import utils.WaitUtil;

public class CartPage {

    WebDriver driver;

    @FindBy(id = "topcartlink")
    WebElement cart;

    @FindBy(name = "termsofservice")
    WebElement terms;

    @FindBy(name = "checkout")
    WebElement checkout;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void checkout() {
        WaitUtil.clickable(driver, cart).click();
        terms.click();
        checkout.click();
    }
}
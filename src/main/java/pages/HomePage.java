package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import utils.WaitUtil;

public class HomePage {

    WebDriver driver;

    @FindBy(name = "q")
    WebElement searchBox;

    @FindBy(xpath = "//input[@value='Search']")
    WebElement searchBtn;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void search(String item) {
        WaitUtil.visible(driver, searchBox).sendKeys(item);
        searchBtn.click();
    }
}

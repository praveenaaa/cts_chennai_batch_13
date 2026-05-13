package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import utils.WaitUtil;

public class LoginPage {

    WebDriver driver;

    @FindBy(className = "ico-login")
    WebElement loginLink;

    @FindBy(name = "Email")
    WebElement email;

    @FindBy(name = "Password")
    WebElement password;

    @FindBy(xpath = "//input[@value='Log in']")
    WebElement loginBtn;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void login(String user, String pass) {
        WaitUtil.clickable(driver, loginLink).click();
        WaitUtil.visible(driver, email).sendKeys(user);
        password.sendKeys(pass);
        loginBtn.click();
    }
}
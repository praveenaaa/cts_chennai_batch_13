package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.Select;
import utils.WaitUtil;

public class CheckoutPage {

	WebDriver driver;

	@FindBy(name = "billing_address_id")
	WebElement billingAddress;

	@FindBy(xpath = "//*[@id='billing-buttons-container']/input")
	WebElement billingContinue;

	@FindBy(name = "shipping_address_id")
	WebElement shippingAddress;

	@FindBy(xpath = "//*[@id='shipping-buttons-container']/input")
	WebElement shippingContinue;

	@FindBy(id = "shippingoption_1")
	WebElement shippingMethod;

	@FindBy(xpath = "//input[@class='button-1 shipping-method-next-step-button']")
	WebElement shippingMethodContinue;

	@FindBy(xpath = "//input[@value='Payments.CheckMoneyOrder']")
	WebElement paymentMethod;

	@FindBy(xpath = "//input[@class='button-1 payment-method-next-step-button']")
	WebElement paymentMethodContinue;

	@FindBy(xpath = "//input[@class='button-1 payment-info-next-step-button']")
	WebElement paymentInfoContinue;
	//*[@class='button-1 payment-info-next-step-button']
	@FindBy(xpath = "//*[@id='confirm-order-buttons-container']/input")
	WebElement confirmOrder;

	@FindBy(className = "title")
	WebElement successMessage;

	public CheckoutPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public String completeCheckout(String address) throws Exception {

		new Select(WaitUtil.visible(driver, billingAddress))
		.selectByVisibleText(address);
		billingContinue.click();

		new Select(WaitUtil.visible(driver, shippingAddress))
		.selectByVisibleText(address);
		shippingContinue.click();

		WaitUtil.clickable(driver, shippingMethod).click();
		shippingMethodContinue.click();
		System.out.println("I M ON LINE 62");
		WaitUtil.clickable(driver, paymentMethod).click();
		paymentMethodContinue.click();
		System.out.println("I M ON LINE 65");
		Thread.sleep(3000);
		paymentInfoContinue.click();
		System.out.println("I M ON LINE 67");
		Thread.sleep(3000);
		confirmOrder.click();
		Thread.sleep(3000);
		System.out.println("I M ON LINE 67");
		System.out.println(successMessage.getText());;
		return successMessage.getText();
	}
}
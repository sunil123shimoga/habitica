package com.HABIT.crm.objectrepositoryUtility;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com_HABIT_crm.basetest.Baseclass;

public class Loginpage extends Baseclass {
	WebDriver driver;

	public Loginpage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// object creation
	@FindBy(xpath = "//input[@id='usernameInput']")
	private WebElement usernameEdit;

	@FindBy(xpath = "//input[@id='passwordInput']")
	private WebElement passwordEdit;
	
	@FindBy(xpath = "//button[@class='btn btn-info w-100 mb-4']")
	private WebElement loginBtn;

	// object encapsulation. rule 4
	public WebElement getUsernameEdit() {
		return usernameEdit;
	}

	public WebElement getPasswordEdit() {
		return passwordEdit;
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}

	// provide action
	public void loginToapp(String username, String password) {
		
		driver.findElement(By.xpath("//button[@class='btn btn-secondary mb-2']")).click();
		usernameEdit.sendKeys(username);
		passwordEdit.sendKeys(password);
		loginBtn.submit();
		//wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(@class,'btn-info')]"))).submit();

	}
}

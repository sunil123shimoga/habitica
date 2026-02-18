package com.HABIT.crm.objectrepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Help_FAQ_Page {
	@FindBy(xpath="//div[@class='habitica-logo svg-icon']")
	private WebElement HomeButton;
	
	@FindBy(xpath="//div[@class='text']")
	private WebElement DonateToHabiticaButton;
	
	public WebElement getHomeButton() {
		return HomeButton;
	}
 WebDriver driver;
 public WebElement getDonateToHabiticaButton() {
	 return DonateToHabiticaButton; 
 }
 public Help_FAQ_Page(WebDriver driver) {
	 this.driver =driver;
	 PageFactory.initElements(driver, this);
 }
}

package com.HABIT.crm.objectrepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import com_HABIT_crm.basetest.Baseclass;

public class Signuppage extends Baseclass{
	

	WebDriver driver;
	@FindBy(xpath="@FindBy(xpath=\"//a[normalize-space()='Log In']\")\r\n"
			+ "")
	private WebElement loginButton;
	
	
	public WebElement getLoginButton() {
		return loginButton;
	}


	public Signuppage (WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	
	}

 




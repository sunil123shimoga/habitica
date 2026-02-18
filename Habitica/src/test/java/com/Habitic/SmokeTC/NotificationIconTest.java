package com.Habitic.SmokeTC;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.HABIT.crm.generic.webDriverutility.WebDriverUtility;
import com.HABIT.crm.objectrepositoryUtility.Welcomepage;

import com_HABIT_crm.basetest.Baseclass;

public class NotificationIconTest extends Baseclass {
	WebDriverUtility wlib = new WebDriverUtility();

	@Test
	public void HelpLinkTest() throws Throwable {
		Welcomepage wp = new Welcomepage(driver);
		WebDriverUtility Wlib = new WebDriverUtility();
		Wlib.waitForpagetoLoad(driver);
		WebElement NotificationIcon = wp.getNotification();
		wlib.mouseMoveToElement(driver, NotificationIcon);
		NotificationIcon.click();
		System.out.println("NotificationIcon Clicked");

	}

}

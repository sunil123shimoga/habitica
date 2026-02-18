package com.Habitic.SmokeTC;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.HABIT.crm.generic.webDriverutility.WebDriverUtility;
import com.HABIT.crm.objectrepositoryUtility.Help_FAQ_Page;
import com.HABIT.crm.objectrepositoryUtility.Welcomepage;

import com_HABIT_crm.basetest.Baseclass;

public class ChallengesLinkTest extends Baseclass {
	WebDriverUtility wlib= new  WebDriverUtility();
	@Test(groups = "smoke")
	public void ChallangelinkTest() {
		Welcomepage wp = new Welcomepage(driver);
		wp.getChallengesLink().click();
		System.out.println("Challange link Clicked");
	}

	@Test(groups = { "Somke" })
	public void HelpLinkTest() {
		Welcomepage wp = new Welcomepage(driver);
		wp.getHelpLink().click();

		Help_FAQ_Page hf = new Help_FAQ_Page(driver);
		hf.getDonateToHabiticaButton().click();
		System.out.println("Donate To Habitica Button link Clicked");

		hf.getHomeButton().click();
	}

	@Test(groups = { "Somke" })
	public void ShopsTabTest() {
		Welcomepage wp = new Welcomepage(driver);
		WebElement shopLink = wp.getShopsLink();
		wlib.mousemoveOnElement(driver, shopLink);
		shopLink.click();
		System.out.println("Shops Link Clicked");

	}

}

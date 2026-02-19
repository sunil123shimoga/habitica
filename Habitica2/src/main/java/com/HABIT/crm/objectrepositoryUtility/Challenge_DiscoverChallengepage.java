package com.HABIT.crm.objectrepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Challenge_DiscoverChallengepage {
	WebDriver driver;
	@FindBy(xpath = "//div[@class='row']/descendant::a[text()=' Discover Challenges ']")
	private WebElement DiscoverChallengepage;

	public WebElement getChallengeByKalista() {
		return ChallengeByKalista;
	}

	@FindBy(xpath = "//a[text()=' Kalista ']/ancestor::div[@class='challenge-header']/a")
	private WebElement ChallengeByKalista;

	

	public Challenge_DiscoverChallengepage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	public WebElement getDiscoverChallengePage() {
		// TODO Auto-generated method stub
		return DiscoverChallengepage;
	}

}

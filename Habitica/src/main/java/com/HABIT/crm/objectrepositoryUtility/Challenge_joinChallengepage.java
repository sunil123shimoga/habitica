package com.HABIT.crm.objectrepositoryUtility;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Challenge_joinChallengepage {
	WebDriver driver;

	public Challenge_joinChallengepage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "//div[@class='task-content no-right-border']/descendant::h3")
	private List<WebElement> JoinChallengeElements;

	public WebElement getJoinChallangeButton() {
		return JoinChallangeButton;
	}

	@FindBy(xpath = "//button[contains(text(),'Join')]")
	private WebElement JoinChallangeButton;

	public List<WebElement> getJoinChallengeElements() {
		// TODO Auto-generated method stub
		return JoinChallengeElements;
	}

}

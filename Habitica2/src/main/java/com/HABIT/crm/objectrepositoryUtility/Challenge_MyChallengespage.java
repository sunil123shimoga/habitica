package com.HABIT.crm.objectrepositoryUtility;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com_HABIT_crm.basetest.Baseclass;

public class Challenge_MyChallengespage extends Baseclass{
	
	@FindBy (xpath="//div[@class='row']/descendant::a[text()=' My Challenges ']")
	private  WebElement MyChallengesLink;
	
	@FindBy (xpath="//div[contains(@class,'challenge-header')]//h3")
	private List<WebElement> HeaderText;
	
	public List<WebElement> getHeaderText(){
	return HeaderText;
   }
	public WebElement getMyChallengesLink(){
		return MyChallengesLink;
	}
	WebDriver driver;
	public Challenge_MyChallengespage(WebDriver driver) {
		this.driver= driver;
		PageFactory.initElements(driver, this);
	}
  }
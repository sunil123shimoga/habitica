package com.Habitica.IntegrationTc;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.HABIT.crm.generic.webDriverutility.WebDriverUtility;
import com.HABIT.crm.objectrepositoryUtility.Challenge_DiscoverChallengepage;
import com.HABIT.crm.objectrepositoryUtility.Challenge_MyChallengespage;
import com.HABIT.crm.objectrepositoryUtility.Challenge_joinChallengepage;
import com.HABIT.crm.objectrepositoryUtility.CreateHabitPopUp;
import com.HABIT.crm.objectrepositoryUtility.Welcomepage;

import java.time.Duration;
import java.util.List;

import com_HABIT_crm.basetest.Baseclass;

public class ChallengeTest extends Baseclass {
	WebDriverUtility wlib = new WebDriverUtility();

	WebElement Habits;
	@Test(groups = { "Regression", "Integration" })
	public void AddTaskTest() throws Throwable {
		wlib.waitForpagetoLoad(driver);
		Welcomepage wp = new Welcomepage(driver);
		wp.getAddTaskButton().click();
		wp.getHabitOption().click();
		CreateHabitPopUp popup = new CreateHabitPopUp(driver);
		int rn = jlib.RandomNumber();
		String data = elib.getDataFromExcel("DataSheet", 0, 0) + rn;
		popup.getHabitTextField().sendKeys(data);
		popup.getCreateButton().click();
		String blockText = wp.getHabitBlock().getText();
		
		SoftAssert sa = new SoftAssert();

		sa.assertTrue(blockText.contains("Habits"), "Expected word '" + "Habits" + "' was NOT found in the string");
		
		wp.getSearchTextField().sendKeys(data, Keys.ENTER);

		WebElement element = driver.findElement(By.xpath("//h3[@class='task-title markdown']/p[contains(text(), '" + data + "')]"));
		wlib.waitForElementPresent(driver, element);
		String data1 = element.getText();
		System.out.println(data1);
		sa.assertEquals(data, data1);
		sa.assertAll();
	}
		
		    		


	@Test(groups = { "Regression", "Integration" })
	public void AddToDo() throws Throwable {
		
		Welcomepage wp = new Welcomepage(driver);

		String data = elib.getDataFromExcel("DataSheet", 0, 0);

		// Add ToDo
		wp.getAddToDoTextField().sendKeys(data, Keys.ENTER);

		// Click Active tab
		wp.getActiveLink().click();

		// Proper explicit wait
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		// Wait until task appears in DOM
		WebElement element = wait.until(
		    ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//p[contains(normalize-space(),'" + data.trim() + "')]")
		    )
		);

		String data1 = element.getText();

		System.out.println("Expected: " + data);
		System.out.println("Actual: " + data1);

		SoftAssert sa = new SoftAssert();
		sa.assertTrue(data1.trim().contains(data.trim()),
		        "Task text mismatch");
		sa.assertAll();


	}

	@Test(groups = { "Regression", "Integration" })
	public void AddaToDo() throws Throwable {
		wlib.waitForpagetoLoad(driver);
		Welcomepage wp = new Welcomepage(driver);
		int rn = jlib.RandomNumber();
		String data = elib.getDataFromExcel("DataSheet", 0, 0) + rn;
		wp.getAddToDoTextField().sendKeys(data, Keys.ENTER);
		wp.getActiveLink().click();
		wp.getSearchTextField().sendKeys(data, Keys.ENTER);
		Thread.sleep(3000);
		wp.getToDoSelectCheckBox().click();
		wp.getCompleteLink().click();
		WebElement element = driver
				.findElement(By.xpath("//h3[@class='task-title markdown']/p[contains(text(), '" + data + "')]"));
		wlib.waitForElementPresent(driver, element);
		String data1 = element.getText();
		SoftAssert sa = new SoftAssert();
		sa.assertEquals(data, data1);
		sa.assertAll();
	}

}

package com.Habitica.EndToEndTc;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import org.testng.Assert;
import com.HABIT.crm.generic.webDriverutility.UtilityClassObject;
import com.HABIT.crm.generic.webDriverutility.WebDriverUtility;
import com.HABIT.crm.objectrepositoryUtility.CreateHabitPopUp;
import com.HABIT.crm.objectrepositoryUtility.Welcomepage;
import com.aventstack.extentreports.Status;

import com_HABIT_crm.basetest.Baseclass;

public class DeleteHabitTest extends Baseclass {
	WebDriverUtility wlib = new WebDriverUtility();
	
	@Test(groups = { "System", "Integration", "Regression" })
	public void completeUserTaskFlowTest() throws Throwable {

	    wlib.waitForpagetoLoad(driver);
	    Welcomepage wp = new Welcomepage(driver);
	    SoftAssert sa = new SoftAssert();
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    int rn = jlib.RandomNumber();



	    String habitName = "Habit_" + rn;

	    wp.getAddTaskButton().click();
	    wp.getHabitOption().click();

	    CreateHabitPopUp popup = new CreateHabitPopUp(driver);
	    popup.getHabitTextField().sendKeys(habitName);
	    popup.getCreateButton().click();

	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//p[contains(text(),'" + habitName + "')]")));

	    System.out.println("Habit Created Successfully ");

	    // Clear search if anything present
	    wp.getSearchTextField().clear();

	    

	    String todoName = "ToDo_" + rn;

	    wp.getAddToDoTextField().sendKeys(todoName, Keys.ENTER);

	    // Go to Active tab
	    wp.getActiveLink().click();

	    WebElement createdToDo = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//p[normalize-space()='" + todoName + "']")));

	    sa.assertTrue(createdToDo.isDisplayed(),
	            "ToDo was NOT created");

	    System.out.println("ToDo Created Successfully ");

	    

	    // Click checkbox near ToDo
	    WebElement checkBox = driver.findElement(
	            By.xpath("//p[normalize-space()='" + todoName + "']/ancestor::div[contains(@class,'task')]//input[@type='checkbox']"));

	    checkBox.click();

	    // Go to Completed tab
	    wp.getCompleteLink().click();

	

	    WebElement completedTask = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//p[normalize-space()='" + todoName + "']")));

	    sa.assertEquals(completedTask.getText().trim(), todoName,
	            "ToDo was NOT completed properly");

	    System.out.println("ToDo Completed Successfully");
	    	    sa.assertAll();
	}

	
		
	
	
	
	
	@Test(groups = { "Regression", "Integration" })
	public void SetTaskOrder() throws Throwable {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		// Wait until Add Habit field is clickable
		WebElement addHabit = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//textarea[@placeholder='Add a Habit']")));

		// Generate random number
		int rn = jlib.RandomNumber();

		// First Habit
		String data = elib.getDataFromExcel("DataSheet", 0, 0) + rn;
		addHabit.sendKeys(data);
		addHabit.sendKeys(Keys.ENTER);

		// Wait again (VERY IMPORTANT)
		addHabit = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//textarea[@placeholder='Add a Habit']")));

		// Second Habit
		String data1 = elib.getDataFromExcel("DataSheet", 1, 0) + rn;
		addHabit.sendKeys(data1);
		addHabit.sendKeys(Keys.ENTER);

		// Wait again
		addHabit = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//textarea[@placeholder='Add a Habit']")));

		// Third Habit
		String data2 = elib.getDataFromExcel("DataSheet", 2, 0) + rn;
		addHabit.sendKeys(data2);
		addHabit.sendKeys(Keys.ENTER);
	}
}

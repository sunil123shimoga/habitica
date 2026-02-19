package com.HABIT.crm.popupHandlerUtility;

import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PopupHandlerUtility {
	WebDriver driver;

	// Constructor
	public PopupHandlerUtility(WebDriver driver) {
		this.driver = driver;
	}

	// ===========================
	// ALERT POPUPS
	// ===========================

	// Accept alert
	public void acceptAlert() {
		Alert alert = driver.switchTo().alert();
		alert.accept();
	}

	// Dismiss alert
	public void dismissAlert() {
		Alert alert = driver.switchTo().alert();
		alert.dismiss();
	}

	// Get alert text
	public String getAlertText() {
		Alert alert = driver.switchTo().alert();
		return alert.getText();
	}

	// Send text to prompt alert
	public void sendTextToAlert(String text) {
		Alert alert = driver.switchTo().alert();
		alert.sendKeys(text);
	}

	// ===========================
	// WINDOW POPUPS
	// ===========================

	// Switch to window by title
	public void switchToWindowByTitle(String partialTitle) {
		Set<String> allWindows = driver.getWindowHandles();

		for (String window : allWindows) {
			driver.switchTo().window(window);
			if (driver.getTitle().contains(partialTitle)) {
				break;
			}
		}
	}

	// Switch back to parent window
	public void switchToParentWindow(String parentWindowId) {
		driver.switchTo().window(parentWindowId);
	}

	// ===========================
	// HIDDEN DIV POPUPS
	// ===========================

	public void closeHiddenDivPopup(By closeButtonLocator) {
		WebElement closeBtn = driver.findElement(closeButtonLocator);
		closeBtn.click();
	}

	// ===========================
	// FILE UPLOAD POPUP
	// ===========================

	public void uploadFile(By fileInputLocator, String filePath) {
		driver.findElement(fileInputLocator).sendKeys(filePath);
	}

	// ===========================
	// NOTIFICATION POPUP
	// ===========================

	public void disableNotificationPopup() {
		// This is generally handled in browser options
		System.out.println("Handle notification via browser options.");
	}

}

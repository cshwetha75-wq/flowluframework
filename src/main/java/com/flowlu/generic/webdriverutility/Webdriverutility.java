package com.flowlu.generic.webdriverutility;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Webdriverutility {
	public void waitforPagetoload(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}

	public void wiatforElementpresent(WebDriver driver, WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(element));

	}

	public void switchviewBrowser(WebDriver driver, String partailurl) {
		Set<String> window = driver.getWindowHandles();
		Iterator<String> it = window.iterator();
		while (it.hasNext()) {
			String windowid = it.next();
			driver.switchTo().window(windowid);
			String acturl = driver.getCurrentUrl();
			// System.out.println(acturl);
			// System.out.println();
			if (acturl.contains(partailurl)) {
				break;
			}
		}
	}

	public void switchviewTitle(WebDriver driver, String partailurl) {
		Set<String> windows = driver.getWindowHandles();
		Iterator<String> it1 = windows.iterator();
		while (it1.hasNext()) {
			String windowid1 = it1.next();
			driver.switchTo().window(windowid1);
			String acturl1 = driver.getCurrentUrl();
			// System.out.println(acturl1);
			// System.out.println();
			if (acturl1.contains(partailurl)) {
				// System.out.println("hi");
				break;
			}
		}
	}

	public void SwitchtoFrame(WebDriver driver, String names) {
		driver.switchTo().frame(names);
	}

	public void SwitchtoFrame(WebDriver driver, int index) {
		driver.switchTo().frame(index);
	}

	public void SwitchtoFrame(WebDriver driver, WebElement element) {
		driver.switchTo().frame(element);
	}

	public void switchToalertaccept(WebDriver driver) {
		driver.switchTo().alert().accept();
	}

	public void switchToalertDismiss(WebDriver driver) {
		driver.switchTo().alert().dismiss();
	}

	public void switchToalertsendkeys(WebDriver driver) {
		driver.switchTo().alert().getText();
	}

// select class method for select
	public void selectvisbText(WebElement element, String text) {
		Select sel1 = new Select(element);
		sel1.selectByVisibleText(text);
	}

	public void selectByvalue(WebElement element, String value) {
		Select sel2 = new Select(element);
		sel2.selectByValue(value);
	}

	public void select(WebElement element, int index) {
		Select sel3 = new Select(element);
		sel3.selectByIndex(index);
	}

// deselect method of select class
	public void deselect(WebElement element, int index) {
		Select sel4 = new Select(element);
		sel4.deselectByIndex(index);
	}

	public void deselectbytext(WebElement element, String text) {
		Select sel5 = new Select(element);
		sel5.deSelectByContainsVisibleText(text);
	}

	public void deselectbyall(WebElement element) {
		Select sel6 = new Select(element);
		sel6.deselectAll();
	}

	public void ismultiple(WebElement element, String value, String values) {
		Select sel7 = new Select(element);

		if (sel7.isMultiple()) {
			System.out.println("multiple drop down");
		} else {
			System.out.println(" not multiple drop down");
		}
	}

	public void mousemovementelement(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.moveToElement(element).perform();
	}

	public void doubleclick(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.doubleClick(element).perform();
	}

	public void clickAndHold(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.clickAndHold(element).perform();
	}

	public void contextAndHold(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.contextClick(element).perform();
	}

	public void movetoLocation(WebDriver driver, int xaxis, int yaxis) {
		Actions act = new Actions(driver);
		act.moveToLocation(xaxis, yaxis).perform();
	}

	public void scrollByAmount(WebDriver driver, int elements, int element) {
		Actions act = new Actions(driver);
		act.scrollByAmount(elements, element).perform();
	}

	public void scrolltoElement(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.scrollToElement(element).perform();

	}

	public void scrollup(WebDriver driver, WebElement ff) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView()", ff);

	}
	public void clickonsavebtn(WebDriver driver, WebElement ff) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click", ff);

	}

// keyboard action

}

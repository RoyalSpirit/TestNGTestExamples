package io.github.royalspirit.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DataDrivenTestingClass {

    WebDriver driver;

    @Test(dataProviderClass = SignInDP.class, dataProvider = "signin-provider")
    public void signIn(String usename, String password, boolean success) throws Exception {
        System.setProperty("webdriver.chrome.driver", "src/test/resources/webdrivers/chromedriver_mac");
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1600, 1200));

        driver.get("https://automationexercise.com/");

        Assert.assertEquals(
                driver.findElement(By.xpath("//div[contains(@class,'logo')]/descendant::img")).getAttribute("alt"),
                "Website for automation practice",
                "Logo image is not displayed or alt text is incorrect");

        driver.findElement(By.xpath("//a[normalize-space(text())='Signup / Login']")).click();

        System.out.println("Sign In Credentials: " + "\n" +
                "  Username = " + usename + "\n" +
                "  Password = " + password + "\n" +
                "  Successful Sign In = " + success + "\n");

        WebElement emailField = driver.findElement(By.xpath("//input[@data-qa='login-email']"));
        emailField.sendKeys(usename);
        WebElement passwordField = driver.findElement(By.xpath("//input[@data-qa='login-password']"));
        passwordField.sendKeys(password);
        WebElement loginButton = driver.findElement(By.xpath("//button[@data-qa='login-button']"));
        loginButton.click();

        WebElement loggedUser = driver.findElement(By.xpath("//i[contains(@class,'user')]/following-sibling::b"));

        Assert.assertFalse(loggedUser.getText().equals("root"), "The Logout link is not displayed");

        driver.quit();

    }

}

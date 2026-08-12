package io.github.royalspirit.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class DependencyTestingClass
{
    SoftAssert softAssert = new SoftAssert();
    WebDriver driver = new ChromeDriver();
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    @Test (groups = "initialize")
    public void test1_setUpChrome () throws Exception
    {
        System.setProperty("webdriver.chrome.driver", "src/test/resources/webdrivers/chromedriver_mac");
        driver.manage().window().maximize();

        driver.get("https://automationexercise.com/");
    }

    @Test (dependsOnMethods = "test1_setUpChrome", groups = "smoke")
    public void test2_signIn () {
        Assert.assertEquals(
                driver.findElement(By.xpath("//div[contains(@class,'logo')]/descendant::img")).getAttribute("alt"),
                "Website for automation practice",
                "Logo image is not displayed or alt text is incorrect");

        // Consent form if appears
//        String consentButtonXpath = "//button[contains(@class,'consent')]";
//
//        wait.until(
//                ExpectedConditions.visibilityOfElementLocated(By.xpath(consentButtonXpath)));
//        WebElement element = driver.findElement(By.xpath(consentButtonXpath));
//        element.click();

        driver.findElement(By.xpath("//a[normalize-space(text())='Signup / Login']")).click();

        WebElement emailAddress = driver.findElement(By.xpath("//input[@data-qa='login-email']"));
        emailAddress.sendKeys("TestNGTestUser@example.com");

        WebElement password = driver.findElement(By.xpath("//input[@data-qa='login-password']"));
        password.sendKeys("Qq1234567");

        WebElement loginButton = driver.findElement(By.xpath("//button[@data-qa='login-button']"));
        loginButton.click();

        System.out.println("1. Sign In");
    }

    @Test (dependsOnMethods = "test2_signIn", groups = "common")
    public void test3_testHomePageVerification() {
        WebElement loggedUser = driver.findElement(By.xpath("//i[contains(@class,'user')]/following-sibling::b"));

        softAssert.assertEquals(loggedUser.getText(),"TestNGTestUser", "The Success logged in user text is incorrect");
        System.out.println("2. Verify if the user is logged in");

        softAssert.assertFalse(loggedUser.getText().equals("root"), "The Logout link is not displayed");
        System.out.println("3. Verify if the Logout link is displayed");

        softAssert.assertTrue(driver.findElement(By.xpath("//i[contains(@class,'lock')]/..")).getText().contains("Logout"),
                "The Delete Account link is not displayed");
        System.out.println("4. Verify if the Delete Account link is displayed");

        softAssert.assertAll();
    }

    @Test (dependsOnMethods = {"test2_signIn"}, groups = {"smoke"})
    public void test4_searchJeans() throws InterruptedException {
        WebElement productsMenu = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[normalize-space(text())='Products']")));
        productsMenu.click();

        WebElement searchBox = driver.findElement(By.id("search_product"));
        searchBox.sendKeys("Soft Stretch Jeans");

        WebElement buttonSearch = driver.findElement(By.xpath("//button[@id='submit_search']"));
        buttonSearch.click();

        System.out.println("5. Search For Jeans");
    }

    @Test (dependsOnMethods = {"test2_signIn"}, groups = {"smoke"})
    public void test5_searchFancyGreenTop() throws InterruptedException {
        WebElement searchBox = driver.findElement(By.id("search_product"));
        searchBox.clear();
        searchBox.sendKeys("Fancy Green Top");

        WebElement buttonSearch = driver.findElement(By.xpath("//button[@id='submit_search']"));
        buttonSearch.click();

        System.out.println("6. Search For Fancy Green Top");
    }

    @Test (dependsOnMethods = {"test4_searchJeans", "test5_searchFancyGreenTop"})
    public void test6_signOut ()
    {
        WebElement linkSignOut = driver.findElement(By.xpath("//a[normalize-space(text())='Logout']"));
        linkSignOut.click();

        System.out.println("7. Sign Out");
    }

    @AfterClass
    public void test7_tearDown () throws Exception
    {
        System.out.println("8. Close Chrome");
        driver.quit();
    }
}

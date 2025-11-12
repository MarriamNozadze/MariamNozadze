import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import java.time.Duration;

public class FormTests {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void fillFormAndCheckPopup() {

        driver.get("https://demoqa.com/automation-practice-form");

        driver.findElement(By.id("firstName")).sendKeys("Mariam");
        driver.findElement(By.id("lastName")).sendKeys("Nozadze");
        driver.findElement(By.id("userEmail")).sendKeys("23202274@ibsu.edu.ge");
        driver.findElement(By.cssSelector("label[for='gender-radio-2']")).click();
        driver.findElement(By.id("userNumber")).sendKeys("5990030500");

        WebElement dob = driver.findElement(By.id("dateOfBirthInput"));
        dob.sendKeys(Keys.CONTROL + "a");
        dob.sendKeys("18 Jan 2005");
        dob.sendKeys(Keys.ENTER);

        WebElement subjectInput = driver.findElement(By.id("subjectsInput"));
        subjectInput.sendKeys("Computer Science");
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".subjects-auto-complete__menu-list .subjects-auto-complete__option")));
        subjectInput.sendKeys(Keys.ENTER);

        driver.findElement(By.cssSelector("label[for='hobbies-checkbox-1']")).click();
        driver.findElement(By.cssSelector("label[for='hobbies-checkbox-2']")).click();

        driver.findElement(By.id("currentAddress")).sendKeys("Khataeti St. 49, Tbilisi, Georgia");

        WebElement state = driver.findElement(By.id("react-select-3-input"));
        state.sendKeys("Uttar Pradesh");
        state.sendKeys(Keys.ENTER);

        WebElement city = driver.findElement(By.id("react-select-4-input"));

        city.sendKeys("Merrut");
        city.sendKeys(Keys.ENTER);


        WebElement submit = driver.findElement(By.id("submit"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submit);


        WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("example-modal-sizes-title-lg")));
        Assert.assertTrue(modal.isDisplayed(), "Popup not displayed!");

        Assert.assertEquals(driver.findElement(By.xpath("//td[text()='Student Name']/following-sibling::td")).getText(),
                "Mariam Nozadze");
        Assert.assertEquals(driver.findElement(By.xpath("//td[text()='Student Email']/following-sibling::td")).getText(),
                "23202274@ibsu.edu.ge");
        Assert.assertEquals(driver.findElement(By.xpath("//td[text()='Gender']/following-sibling::td")).getText(),
                "Female");
        Assert.assertEquals(driver.findElement(By.xpath("//td[text()='Mobile']/following-sibling::td")).getText(),
                "5990030500");
        Assert.assertEquals(driver.findElement(By.xpath("//td[text()='Date of Birth']/following-sibling::td")).getText(),
                "18 January,2005");
        Assert.assertEquals(driver.findElement(By.xpath("//td[text()='Subjects']/following-sibling::td")).getText(),
                "Computer Science");
        Assert.assertEquals(driver.findElement(By.xpath("//td[text()='Hobbies']/following-sibling::td")).getText(),
                "Sports, Reading");
        Assert.assertEquals(driver.findElement(By.xpath("//td[text()='Address']/following-sibling::td")).getText(),
                "Khataeti St. 49, Tbilisi, Georgia");
        Assert.assertEquals(driver.findElement(By.xpath("//td[text()='State and City']/following-sibling::td")).getText(),
                "Uttar Pradesh Merrut");
    }

    @AfterClass
    public void teardown() {
        driver.quit();
    }
}

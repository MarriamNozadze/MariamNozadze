package tests;

import io.qameta.allure.*;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FormPage;
import utils.DriverFactory;

@Epic("Homework 3")
@Feature("Practice Form")
public class FormTests extends BaseTest {

    @Test
    @Story("Submit form and verify data")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Fill the automation practice form and check that all entered data appears correctly in the modal popup")
    public void fillFormAndCheckPopup() {

        FormPage form = new FormPage(DriverFactory.getDriver());

        form.open();
        form.enterFirstName("Mariam");
        form.enterLastName("Nozadze");
        form.enterEmail("23202274@ibsu.edu.ge");
        form.selectFemaleGender();
        form.enterPhone("5990030500");
        form.setDateOfBirth("18 Jan 2005");
        form.setSubject("Computer Science");
        form.selectHobbies();
        form.enterAddress("Khataeti Street 49, Tbilisi, Georgia");
        form.selectState("NCR");
        form.selectCity("Delhi");
        form.submitForm();

        Assert.assertTrue(form.isModalDisplayed(), "Popup not displayed!");

        Assert.assertEquals(form.getTableValue("Student Name"), "Mariam Nozadze");
        Assert.assertEquals(form.getTableValue("Student Email"), "23202274@ibsu.edu.ge");
        Assert.assertEquals(form.getTableValue("Gender"), "Female");
        Assert.assertEquals(form.getTableValue("Mobile"), "5990030500");
        Assert.assertEquals(form.getTableValue("Date of Birth"), "18 January,2005");
        Assert.assertEquals(form.getTableValue("Subjects"), "Computer Science");
        Assert.assertEquals(form.getTableValue("Hobbies"), "Reading, Music");
        Assert.assertEquals(form.getTableValue("Address"), "Khataeti Street 49, Tbilisi, Georgia");
        Assert.assertEquals(form.getTableValue("State and City"), "NCR Delhi");
    }
}
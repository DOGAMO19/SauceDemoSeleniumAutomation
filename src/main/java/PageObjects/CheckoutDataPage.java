package PageObjects;

import AbstractComponents.AbstractComponent;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CheckoutDataPage extends AbstractComponent {

    WebDriver driver;

    public CheckoutDataPage(WebDriver driver){
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }


    @FindBy(css = "[data-test='firstName']")
    WebElement firstNameClient;

    @FindBy(css = "[data-test='lastName']")
    WebElement lastNameClient;

    @FindBy(css = "[data-test='postalCode']")
    WebElement postalCodeClient;

    @FindBy(css = "[data-test='continue']")
    WebElement continueButton;


    public void fillSuccessDataClientCheckout(String firstName, String lastName, String postCode){
        firstNameClient.sendKeys(firstName);
        lastNameClient.sendKeys(lastName);
        postalCodeClient.sendKeys(postCode);
    }

    public void fillDataWithOutSomeData(String firstName, String lastName, String postCode){
        firstNameClient.sendKeys(firstName);
        lastNameClient.sendKeys(lastName);
        postalCodeClient.sendKeys(postCode);
    }


}

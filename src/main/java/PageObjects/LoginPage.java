package PageObjects;

import AbstractComponents.AbstractComponent;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends AbstractComponent {

    WebDriver driver;

    public LoginPage(WebDriver driver){
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    //Find username field
    @FindBy( css = "[data-test='username']")
    WebElement userUsername;

    //Find password field
    @FindBy(css = "[data-test='password']")
    WebElement userPassword;

    //Find login Button
    @FindBy(css = "[data-test='login-button']")
    WebElement loginButton;

    //Find error login message
    @FindBy(css = "[data-test='error']")
    WebElement errorLoginMessage;

    public ProductsPage loginApp(String username, String password){
        userUsername.sendKeys(username);
        userPassword.sendKeys(password);
        loginButton.click();
        ProductsPage productsPage = new ProductsPage(driver);
        return productsPage;
    }

    public String getLoginErrorMessage(){
        waitToWebElementAppear(errorLoginMessage);
        return errorLoginMessage.getText();
    }

    public void goTo(){
        driver.get("https://www.saucedemo.com/");
    }


}

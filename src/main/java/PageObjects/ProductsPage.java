package PageObjects;

import AbstractComponents.AbstractComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.sql.SQLOutput;
import java.util.List;

public class ProductsPage extends AbstractComponent {

    WebDriver driver;

    public ProductsPage(WebDriver driver){
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }


    @FindBy(css = "[data-test='inventory-item']")
    List<WebElement> products;

    @FindBy(css = ".btn_primary")
    List<WebElement> buttonsAdd;

    By productsBy = By.cssSelector("[data-test='inventory-item']");
    By buttonAddToCart = By.cssSelector(".btn_primary");

    public List<WebElement> getProductList(){
        waitToElementAppear(productsBy);
        return products;
    }

    public WebElement getProductByName(String productName){
        WebElement product = getProductList().stream().filter(prod -> prod.findElement(
                By.cssSelector("[data-test='item-4-title-link']")).getText().equals(productName)).findFirst().orElse(null);
        return product;
    }

    public void addProductByNameToCart(String productName){
        WebElement product = getProductByName(productName);
        product.findElement(buttonAddToCart).click();
    }

    public void addAllProducts() {
        for (WebElement button : buttonsAdd) {
            try {
                if (button.isDisplayed() && button.isEnabled()) {
                    button.click();
                    waitToElementAppear(buttonAddToCart);
                }
            } catch (Exception e) {
                System.out.println("Error to try it click on the button" + e.getMessage());
            }
        }
    }
}

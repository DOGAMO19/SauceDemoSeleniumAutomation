package TestComponents;

import PageObjects.LoginPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class BaseTest {

    public WebDriver driver;
    public LoginPage loginPage;

    public WebDriver initializeDriver () throws IOException {
        Properties propertie = new Properties();
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"//src//main//java//Resources//GlobalData.properties");
        propertie.load(fis);
        String browserName = propertie.getProperty("browser");

        if(browserName.equalsIgnoreCase("chrome")){
            WebDriverManager.chromedriver().setup();
            //Configuración para quitar alertas de passwords
            ChromeOptions options = new ChromeOptions();
            Map<String,Object> prefs = new HashMap<>();
            prefs.put("profile.password_manager_leak_detection",false);
            prefs.put("credentials_enable_service", false);
            prefs.put("profile.password_manager_enabled",false);
            options.setExperimentalOption("prefs", prefs);
            driver = new ChromeDriver(options);
        }else if(browserName.equalsIgnoreCase("firefox")){
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        }else if(browserName.equalsIgnoreCase("edge")){
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        return driver;

    }

    @BeforeMethod(alwaysRun = true)
    public LoginPage launchApp() throws IOException {
        driver = initializeDriver();
        loginPage = new LoginPage(driver);
        loginPage.goTo();
        return loginPage;
    }


    /*@AfterMethod(alwaysRun = true)
    public void endTaskDriver(){
        driver.quit();
    }
*/
}

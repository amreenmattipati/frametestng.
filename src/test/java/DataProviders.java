import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviders {
    @Test(dataProvider = "logintestcases",dataProviderClass = DataProvidersExcel.class)
    public void testlogin(String username, String password) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();


        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.xpath("//input[@type='submit']")).click();
        Assert.assertTrue(driver.findElement(By.className("app_logo")).isDisplayed());
    }

   // @DataProvider(name = "logintestcases")
    //public Object[][] loginData() {
        //Object[][] data = new Object[2][2];
       // data[0][0] = "standard_user";
        //data[0][1] = "secret_sauce";
       // data[1][0] = "Admin";
        //data[1][1] = "admin123";
        //return data;
    }






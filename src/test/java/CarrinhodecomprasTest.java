import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CarrinhodecomprasTest {

    private WebDriver driver;


    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void carrinhodecompras() {
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().setSize(new Dimension(945, 1012));
        driver.findElement(By.cssSelector("*[data-test=\"login-credentials\"]")).click();
        driver.findElement(By.cssSelector("*[data-test=\"username\"]")).sendKeys("standard_user");
        driver.findElement(By.cssSelector("*[data-test=\"password\"]")).sendKeys("secret_sauce");
        driver.findElement(By.cssSelector("*[data-test=\"login-button\"]")).click();
        driver.findElement(By.cssSelector("*[class=\"btn btn_primary btn_small btn_inventory \"]")).click();
        driver.findElement(By.cssSelector("*[class=\"shopping_cart_link\"]")).click();
        driver.findElement(By.cssSelector(".cart_item_label")).click();
        assertEquals(driver.findElement(By.cssSelector("*[data-test=\"inventory-item-name\"]")).getText(), "Sauce Labs Backpack");
        driver.findElement(By.cssSelector(".cart_item_label")).click();
        assertEquals(driver.findElement(By.cssSelector("*[data-test=\"inventory-item-price\"]")).getText(), "$29.99");
        driver.findElement(By.cssSelector("*[data-test=\"item-quantity\"]")).click();
        assertEquals(driver.findElement(By.cssSelector("*[data-test=\"item-quantity\"]")).getText(), "1");
    }
}


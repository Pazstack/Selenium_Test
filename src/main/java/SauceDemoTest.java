import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.time.Duration;

public class SauceDemoTest {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        try {
            // Paso 1: Abrir SauceDemo
            driver.get("https://www.saucedemo.com/");
            Thread.sleep(1500);

            // Paso 2: Login
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            Thread.sleep(1000);
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            Thread.sleep(1000);
            driver.findElement(By.id("login-button")).click();
            Thread.sleep(2000);

            // Paso 3: Agregar producto al carrito
            driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
            Thread.sleep(1500);

            // Paso 4: Ir al carrito
            driver.findElement(By.className("shopping_cart_link")).click();
            Thread.sleep(2000);

            // Paso 5: Verificar producto con selector corregido
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement item = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".cart_item .inventory_item_name")));
            if (item.getText().equals("Sauce Labs Backpack")) {
                System.out.println("✅ Producto agregado correctamente.");
            } else {
                System.out.println("❌ Producto no encontrado en el carrito.");
            }
            Thread.sleep(1500);

            // Paso 6: Iniciar checkout
            driver.findElement(By.cssSelector("[data-test='checkout']")).click();
            Thread.sleep(1500);

            // Paso 7: Completar formulario
            driver.findElement(By.id("first-name")).sendKeys("Paz");
            Thread.sleep(1000);
            driver.findElement(By.id("last-name")).sendKeys("Tester");
            Thread.sleep(1000);
            driver.findElement(By.id("postal-code")).sendKeys("12345");
            Thread.sleep(1000);

            // Paso 8: Continuar y finalizar compra
            driver.findElement(By.id("continue")).click();
            Thread.sleep(1500);
            driver.findElement(By.id("finish")).click();
            Thread.sleep(2000);

            // Paso 9: Validar mensaje final
            WebElement confirmation = driver.findElement(By.className("complete-header"));
            if (confirmation.getText().equals("Thank you for your order!")) {
                System.out.println("🎉 Compra finalizada correctamente.");
            } else {
                System.out.println("⚠️ La compra no se completó como se esperaba.");
            }

            // Paso 10: Captura de pantalla automática
            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(screenshot, new File("captura_final.png"));
            System.out.println("📸 Captura guardada como captura_final.png");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
package Steps;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class BugFormSteps {

    WebDriver driver;

    // Acceso a la Web
    public void openPage() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://qa-practice.netlify.app/bugs-form");

        System.out.println("✔ Página abierta");
    }

    // Diligenciamiento del form
    public void fillForm() {

        driver.findElement(By.id("firstName")).sendKeys("JUan");
        driver.findElement(By.id("lastName")).sendKeys("Valero");
        driver.findElement(By.id("phone")).sendKeys("3204561230");

        WebElement country = driver.findElement(By.id("countries_dropdown_menu"));
        country.click();
        country.sendKeys("Colombia");
        country.sendKeys(Keys.ENTER);

        driver.findElement(By.id("emailAddress")).sendKeys("juan.test@gmail.com");
        driver.findElement(By.id("password")).sendKeys("Test_password$");
        System.out.println("✔ Formulario diligenciado");
    }

    // Enviar el formulario
    public void submitForm() {

        WebElement btn = driver.findElement(By.id("registerBtn"));
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", btn);

        System.out.println("✔ Click en Register");
    }

    // Validación
    public boolean validate() {

        try {

            WebElement msg = driver.findElement(By.id("message"));

            boolean ok = msg.getText()
                    .contains("Successfully registered");

            if (ok) {
                System.out.println("✔ VALIDACIÓN EXITOSA");
            } else {
                System.out.println("✘ VALIDACIÓN FALLIDA");
            }

            return ok;

        } catch (Exception e) {

            System.out.println("✘ ERROR en validación: " + e.getMessage());
            return false;
        }
    }

    // Cerrar el navegador
    public void close() {

        driver.quit();
        System.out.println("✔ Navegador cerrado");
    }
}
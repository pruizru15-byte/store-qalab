package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Random;

public class StorePage {

    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//*[@id=\"_desktop_user_info\"]/div/a/span")
    private WebElement btnIniciarSesion;

    // This is the link we click after being inside "Iniciar Sesión"
    @FindBy(xpath = "//*[@id=\"content\"]/div/a")
    private WebElement lnkCrearCuentaAqui;

    @FindBy(xpath = "//*[@id=\"field-id_gender-1\"]")
    private WebElement radioTratamientoSr;

    @FindBy(xpath = "//*[@id=\"field-firstname\"]")
    private WebElement txtNombre;

    @FindBy(xpath = "//*[@id=\"field-lastname\"]")
    private WebElement txtApellido;

    @FindBy(xpath = "//*[@id=\"field-email\"]")
    private WebElement txtCorreo;

    @FindBy(xpath = "//*[@id=\"field-password\"]")
    private WebElement txtContrasena;

    @FindBy(xpath = "//*[@id=\"field-birthday\"]")
    private WebElement txtCumpleanos;

    @FindBy(xpath = "//*[@id=\"customer-form\"]/div/div[8]/div[1]/span/label/input")
    private WebElement chkOfertas;

    @FindBy(xpath = "//*[@id=\"customer-form\"]/div/div[10]/div[1]/span/label/input")
    private WebElement chkPrivacidad;

    @FindBy(xpath = "//*[@id=\"customer-form\"]/footer/button")
    private WebElement btnGuardar;

    @FindBy(xpath = "//*[@id=\"_desktop_user_info\"]/div/a[2]/span")
    private WebElement lblNombreLogueado;

    public StorePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    public void clickIniciarSesion() {
        wait.until(ExpectedConditions.elementToBeClickable(btnIniciarSesion)).click();
    }

    public void clickCrearCuentaAqui() {
        wait.until(ExpectedConditions.elementToBeClickable(lnkCrearCuentaAqui)).click();
    }

    public void fillRegistrationForm() {
        // Wait for form to be present
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("customer-form")));

        // Use Javascript Executor for the radio button to bypass "element not
        // interactable" if it's visually hidden
        WebElement radio = wait
                .until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"field-id_gender-1\"]")));
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", radio);

        wait.until(ExpectedConditions.visibilityOf(txtNombre)).sendKeys("PIERO");
        txtApellido.sendKeys("CASTILLO");

        int randomNum = new Random().nextInt(1000000);
        String dynamicEmail = "ruizruizpiero2+" + randomNum + "@gmail.com";
        txtCorreo.sendKeys(dynamicEmail);

        txtContrasena.sendKeys("Piero2004@");
        txtCumpleanos.sendKeys("15/08/2004");

        // Use JavascriptExecutor for checkboxes
        WebElement cb1 = wait.until(ExpectedConditions
                .presenceOfElementLocated(By.xpath("//*[@id=\"customer-form\"]/div/div[8]/div[1]/span/label/input")));
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", cb1);

        WebElement cb2 = wait.until(ExpectedConditions
                .presenceOfElementLocated(By.xpath("//*[@id=\"customer-form\"]/div/div[10]/div[1]/span/label/input")));
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", cb2);
    }

    public void clickGuardar() {
        wait.until(ExpectedConditions.elementToBeClickable(btnGuardar)).click();
    }

    public String getNombreLogueado() {
        return wait.until(ExpectedConditions.visibilityOf(lblNombreLogueado)).getText();
    }
}

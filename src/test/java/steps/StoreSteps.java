package steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.StorePage;

import java.time.Duration;

public class StoreSteps {

    private WebDriver driver;
    private StorePage storePage;

    @Before
    public void setup() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        // To prevent Chrome from failing on some CI environments
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--no-sandbox");
        
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        storePage = new StorePage(driver);
    }

    @After
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Given("estoy en la página de la tienda")
    public void estoy_en_la_pagina_de_la_tienda() {
        driver.get("https://qalab.bensg.com/store");
    }

    @When("doy click en la opción iniciar sesión")
    public void doy_click_en_la_opcion_iniciar_sesion() {
        storePage.clickIniciarSesion();
    }

    @When("doy click en el link text cree una cuenta aquí")
    public void doy_click_en_el_link_text_cree_una_cuenta_aqui() {
        storePage.clickCrearCuentaAqui();
    }

    @When("lleno los campos del formulario para el registro")
    public void lleno_los_campos_del_formulario_para_el_registro() {
        storePage.fillRegistrationForm();
    }

    @When("doy click en el botón guardar")
    public void doy_click_en_el_boton_guardar() {
        storePage.clickGuardar();
    }

    @Then("debería visualizar mi usuario logeado en la pantalla")
    public void deberia_visualizar_mi_usuario_logeado_en_la_pantalla() {
        String nombreActual = storePage.getNombreLogueado();
        Assert.assertEquals("El nombre logueado no coincide", "PIERO CASTILLO", nombreActual);
    }
}

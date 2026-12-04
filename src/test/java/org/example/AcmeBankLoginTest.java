package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.nio.file.Paths;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.AfterEach;


class AcmeBankLoginTest {

    private WebDriver driver;

    @BeforeEach
    void configurarWebDriver() {
        // Configurar e inicializar WebDriver para Chrome
        driver = new ChromeDriver();

        // Maximizar ventana
        driver.manage().window().maximize();

        // Eliminar cookies
        driver.manage().deleteAllCookies();

        // Definir Implicit Wait de 10 segundos
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Navegar a la página local login_acmebank.html
        String rutaArchivo = Paths.get("src/test/resources/login_acmebank.html")
                .toAbsolutePath()
                .toUri()
                .toString();
        driver.get(rutaArchivo);
    }

    @Test
    void testConfiguracionYCargaDePagina() {
        boolean botonVisible = driver.findElement(By.id("loginBtn")).isDisplayed();
        assertTrue(botonVisible, "La página de login de ACME Bank debe cargar correctamente");
    }

    @Test
    void escenario1_loginExitoso() {
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("12345");
        driver.findElement(By.id("loginBtn")).click();

        String mensaje = driver.findElement(By.id("mensaje")).getText();
        assertEquals("Bienvenido, admin", mensaje);
    }

    @Test
    void escenario2_credencialesInvalidas() {
        driver.findElement(By.id("username")).sendKeys("usuarioIncorrecto");
        driver.findElement(By.id("password")).sendKeys("claveIncorrecta");
        driver.findElement(By.id("loginBtn")).click();

        String mensaje = driver.findElement(By.id("mensaje")).getText();
        assertEquals("Credenciales inválidas", mensaje);
    }

    @Test
    void escenario3_camposVacios() {
        driver.findElement(By.id("loginBtn")).click();

        String mensaje = driver.findElement(By.id("mensaje")).getText();
        assertEquals("Todos los campos son obligatorios", mensaje);
    }
    @AfterEach
    void cerrarSesion() {
        if (driver != null) {
            driver.quit();
        }
    }
}
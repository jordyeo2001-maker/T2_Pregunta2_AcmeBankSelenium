package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.nio.file.Paths;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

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
}
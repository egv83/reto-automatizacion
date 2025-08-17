package tests.utils;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Objects;

public class Iniciar {

    public static WebDriver driver;
    public static Actor actor;

    @BeforeAll
    public static void setUp() {
        driver = new ChromeDriver();
        actor = Actor.named("Esteban");
        actor.can(BrowseTheWeb.with(driver));

        //Abrir la pagina
        driver.get("https://practice.automationtesting.in/shop/");
    }

    @AfterAll
    public static void cerrarPagina() throws InterruptedException {
        Thread.sleep(20000); //Espera 60 segundos para cerrar
        if (Objects.nonNull(driver)) {
            driver.quit();
        }
    }

}

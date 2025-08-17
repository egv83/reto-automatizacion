package tests.steps;

import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import tests.utils.Iniciar;
import tests.utils.Pausa;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static tests.utils.Card.*;

class AgregarCursosTest extends Iniciar {

    @Test
    public void agregarCurso() {

        String total;
        actor.attemptsTo(
                WaitUntil.the(ListaCards, isVisible()).forNoMoreThan(10).seconds(),

                //Agrego los cursos por la posicion del item
                WaitUntil.the(AddCar.of("4"), isVisible()).forNoMoreThan(5).seconds(),
                Scroll.to(AddCar.of("4")),
                Click.on(AddCar.of("4")),
                Pausa.pausarSegundos(3),

                WaitUntil.the(AddCar.of("6"), isVisible()).forNoMoreThan(10).seconds(),
                Scroll.to(AddCar.of("6")),
                Click.on(AddCar.of("6")),

                Pausa.pausarSegundos(3),
//                WaitUntil.the(ShoppinCar,isVisible()).forNoMoreThan(10).seconds(),
//                WaitUntil.the(ShoppinCar,isClickable()).forNoMoreThan(2).seconds(),
//                Scroll.to(ShoppinCar),

                //Doy click al boton del carrito
                Click.on(ShoppinCar),
//                JavaScriptClick.on(ShoppinCar),
                Pausa.pausarSegundos(3),

                //una vez en el carrito, doy click al item a eliminar pasando la posicion
                Click.on(RevomeCourse(1)),
                Pausa.pausarSegundos(3),

                WaitUntil.the(FindTotal, isVisible()).forNoMoreThan(5).seconds(),
                Scroll.to(FindTotal)

        );

        total = BrowseTheWeb.as(actor).evaluateJavascript(
                "return document.querySelector('td[data-title=\"Total\"] span.amount').innerText.trim()"
        ).toString();
        total = total.replaceAll("[^\\d.]", "");

        Assertions.assertNotEquals(total, "400.00");

    }

}

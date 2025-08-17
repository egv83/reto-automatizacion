package tests.utils;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Performable;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class Pausa implements Interaction {

    private final long millisegundos;

    public Pausa(long millisegundos) {
        this.millisegundos = millisegundos;
    }

    public static Performable pausarSegundos(long segundos){
        return instrumented(Pausa.class,(segundos*1000));
    }

    @Override
    public <T extends Actor> void performAs(T t) {
        try{
            Thread.sleep(millisegundos);
        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }


}

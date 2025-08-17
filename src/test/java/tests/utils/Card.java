package tests.utils;

import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;


import java.util.List;

public class Card {

    static String xpath = "//ul[contains(@class,'products masonry-done')]//li[contains(@class,'product')]";
    static String selectCurso = "(//*[@id='content']/ul/li//a[contains(text(), 'Add to basket')])[{0}]";
    static String car = "//header[@id='header']//div[@id='mobile-menu']//nav[@id='main-nav-wrap']//ul[@id='main-nav']//li[@id='wpmenucartli']/a[@class='wpmenucart-contents']";
    /*@title= 'View your shopping cart'*/
    static String tabla = "(//table[contains(@class,'shop_table')]//tbody//a[contains(@class,'remove')])[{0}]";
//    static String tablaTotal = "//div[contains(@class,'cart_totals')]//table[contains(@class,'shop_table')]//tbody//tr[contains(@class,'order-total')]" +
//            "//td//strong//span[contains(class,'woocommerce-Price-amount amount')]//";

    static String tablaTotal = "//table//tbody//tr//td//strong//span[contains(class,'woocommerce-Price-amount amount')]";

    public static final Target ListaCards = Target.the("Card lista")
            .locatedBy(xpath);

    public static final Target AddCar = Target.the("Agregar carrito")
            .locatedBy(selectCurso);

    public static final Target ShoppinCar = Target.the("Carrito")
            .locatedBy(car);

    public static Target RevomeCourse(int index) {
        return Target.the("Eliminar curso")
                .locatedBy(tabla)
                .of(String.valueOf(index));
    }

    public static final Target FindTotal = Target.the("BuscarTotal")
            .locatedBy(tablaTotal);

}

package com.demoblaze.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/**
 * UserInterface: Página del Carrito de Compras de DemoBlaze.
 * Centraliza locators del carrito usando Target con prefijos GNP.
 */
public class CarritoPage {

    public static final Target TBL_CARRITO =
            Target.the("Tabla del carrito de compras").located(By.id("tbodyid"));

    public static final Target LST_FILAS_PRODUCTOS =
            Target.the("Filas de productos en el carrito").located(By.xpath("//tbody[@id='tbodyid']/tr"));

    public static final Target TXT_NOMBRE_PRODUCTO =
            Target.the("Nombre del producto en carrito").located(By.xpath("//td[2]"));

    public static final Target TXT_PRECIO_PRODUCTO =
            Target.the("Precio del producto en carrito").located(By.xpath("//td[3]"));

    public static final Target BTN_ELIMINAR =
            Target.the("Botón eliminar producto").located(By.xpath("//a[@class='btn btn-danger']"));

    public static final Target TXT_PRECIO_TOTAL =
            Target.the("Precio total del carrito").located(By.id("totalp"));

    public static final Target BTN_REALIZAR_PEDIDO =
            Target.the("Botón realizar pedido").located(By.xpath("//button[contains(text(), 'Place Order')]"));
}

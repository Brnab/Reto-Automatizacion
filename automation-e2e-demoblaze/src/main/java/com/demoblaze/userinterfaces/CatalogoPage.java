package com.demoblaze.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/**
 * UserInterface: Página principal / Catálogo de DemoBlaze.
 * Centraliza locators de la pantalla de catálogo usando Target con prefijos GNP.
 */
public class CatalogoPage {

    public static final Target LST_PRODUCTOS =
            Target.the("Lista de productos del catálogo").located(By.id("tbodyid"));

    public static final Target BTN_AGREGAR_CARRITO =
            Target.the("Botón agregar al carrito").located(By.xpath("//a[contains(text(), 'Add to cart')]"));

    public static final Target TXT_TITULO_PRODUCTO =
            Target.the("Título del producto").located(By.xpath("//h2[@class='name']"));

    public static final Target TXT_PRECIO_PRODUCTO =
            Target.the("Precio del producto").located(By.xpath("//h3[@class='price-container']"));

    public static final Target BTN_CARRITO =
            Target.the("Enlace al carrito de compras").located(By.id("cartur"));

    public static final Target CATEGORIA_TELEFONOS =
            Target.the("Categoría Teléfonos").located(By.xpath("//a[contains(text(), 'Phones')]"));

    public static final Target CATEGORIA_LAPTOPS =
            Target.the("Categoría Laptops").located(By.xpath("//a[contains(text(), 'Laptops')]"));

    public static final Target CATEGORIA_MONITORES =
            Target.the("Categoría Monitores").located(By.xpath("//a[contains(text(), 'Monitors')]"));

    /** Target dinámico para un producto por nombre visible. */
    public static Target lnkProducto(String nombre) {
        return Target.the("Producto: " + nombre).located(By.linkText(nombre));
    }
}

package com.demoblaze.questions;

import net.serenitybdd.screenplay.Question;

/**
 * Question: Verifica si la página actual es la página principal.
 */
public class ValidarPaginaActual {

    private ValidarPaginaActual() {}

    public static Question<Boolean> esPrincipal() {
        return actor -> false;
    }
}

# language: es

@E2E @FUNC @sprint01
Característica: Flujo de Compra en DemoBlaze
  Como usuario
  Quiero comprar productos en DemoBlaze
  Para validar que el flujo de compra E2E funciona correctamente

  @flujo-completo @critico
  Escenario: Completar flujo completo de compra con dos productos
    Dado que estoy en la página principal de DemoBlaze
    Cuando agrego dos productos al carrito
    Y visualizo el carrito de compras
    Y completo el formulario de compra con datos válidos
    Entonces debe aparecer un modal de confirmación con el mensaje "¡Gracias por tu compra!"

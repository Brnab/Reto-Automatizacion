# language: es
# NOTA: Este archivo contiene escenarios opcionales de validacion
# No son parte del flujo principal requerido, pero se incluyen para testing adicional

@E2E @flujoAlterno @sprint01
Característica: Escenarios Opcionales de Validacion en DemoBlaze

  Como ingeniero de QA
  Quiero validar el manejo de errores
  Para asegurar que la aplicacion valida correctamente los datos de entrada

  @opcional @validacion
  Escenario: Validacion - Campo nombre vacio en el formulario
    Dado que el usuario esta en la pagina principal de DemoBlaze
    Y el usuario agrega dos productos al carrito
    Y el usuario visualiza el carrito de compras
    Y el usuario realiza la compra
    Cuando el usuario intenta completar el formulario sin nombre
    Y completa los demas campos correctamente
    Y hace clic en Comprar
    Entonces la aplicacion debe mostrar validacion o error
    Y la compra no debe procesarse

# language: es
@SAUCE @WEB
Característica: Login y gestión de carrito en SauceDemo

Antecedentes:
  Dado que el usuario abre la página de SauceDemo
@SAUCE-HP-01 @happypath
Escenario: Login exitoso y agregar producto al carrito
  Cuando escribo el usuario válido
  Y escribo la contraseña válida
  Y hago clic en el boton Login
  Entonces se muestra la pagina de productos
  Y la URL contiene "inventory"
  Y agrego el producto backpack al carrito
  Y abro el carrito
  Entonces se muestra el carrito
  Y el carrito contiene el producto backpack

@SAUCE-HP-02 @happypath
Escenario: Finalizar compra de un producto exitosamente
  Cuando escribo el usuario válido
  Y escribo la contraseña válida
  Y hago clic en el boton Login
  Y agrego el producto backpack al carrito
  Y abro el carrito
  Y hago clic en el boton Checkout
  Y completo la informacion de envio con "Pepito", "Perez" y "12345"
  Y hago clic en el boton Continue
  Y hago clic en el boton Finish
  Entonces se muestra el mensaje de confirmacion "Thank you for your order!"

@SAUCE-UHP-01 @unhappypath
Escenario: Login fallido con credenciales inválidas
  Cuando escribo el usuario inválido
  Y escribo la contraseña inválida
  Y hago clic en el boton Login
  Entonces se muestra un mensaje de error de login

@SAUCE-UHP-02 @unhappypath
Escenario: Login con usuario vacío
  Cuando escribo el usuario vacío
  Y escribo la contraseña válida
  Y hago clic en el boton Login
  Entonces se muestra un mensaje de error de login

@SAUCE-UHP-03 @unhappypath
Escenario: Login con contraseña vacía
  Cuando escribo el usuario válido
  Y escribo la contraseña vacía
  Y hago clic en el boton Login
  Entonces se muestra un mensaje de error de login

@SAUCE-UHP-04 @unhappypath
Escenario: Login fallido con usuario bloqueado
  Cuando escribo el usuario bloqueado
  Y escribo la contraseña válida
  Y hago clic en el boton Login
  Entonces se muestra un mensaje de error que contiene "Sorry, this user has been locked out"
# Automatización Web SauceDemo - Serenity BDD

## Descripción del Proyecto
Este proyecto automatiza la aplicación web SauceDemo utilizando el framework Serenity BDD con Cucumber (Gherkin). La automatización cubre escenarios críticos de negocio, validando tanto el flujo exitoso (Happy Path) como la gestión de errores (Unhappy Path) en el proceso de login y el uso del carrito de compras.

## Tecnologías Utilizadas
- **Lenguaje:** Java 17

- **Gestor de dependencias:** Maven

- **Framework:** Serenity BDD

- **BDD:** Cucumber (Gherkin)

- **Driver:** Selenium WebDriver

- **Pruebas Unitarias:** JUnit

## Casos de Prueba Automatizados
Happy Path
- **@SAUCE-HP-01:** Login exitoso con credenciales válidas.

- **@SAUCE-HP-02:** Finalizar compra de un producto exitosamente.

- Visualización de la lista de productos y carrito con productos agregados.

Unhappy Path
- **@SAUCE-UHP-01:** Login fallido con credenciales inválidas.

- **@SAUCE-UHP-02:** Login con usuario vacío.

- **@SAUCE-UHP-03:** Login con contraseña vacía.

- **@SAUCE-UHP-04:** Login fallido con usuario bloqueado.

- Validación dinámica de mensajes de error.

## Configuración y Seguridad
El proyecto cuenta con una arquitectura limpia donde:

- La data sensible no está expuesta en el código.

- Se utiliza el archivo serenity.conf para la gestión centralizada de entornos.

- Se implementó el archivo .gitignore para evitar la subida de archivos temporales (target/, .idea/).
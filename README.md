# Demo Web Shop Automation Framework

![Java](https://img.shields.io/badge/Java-21-%23ED8B00?logo=openjdk)
![Playwright](https://img.shields.io/badge/Playwright-1.49-%2345ba4b?logo=playwright)
![JUnit](https://img.shields.io/badge/JUnit-5.11-%2325A162?logo=junit5)
![Allure](https://img.shields.io/badge/Allure-2.29-%23EE4C2C?logo=allure)
![Maven](https://img.shields.io/badge/Maven-3.9-%23C71A36?logo=apache-maven)

Framework de automatización de pruebas end-to-end para [Demo Web Shop](https://demowebshop.tricentis.com) (Tricentis). Construido con Playwright + Java, JUnit 5, Maven y Allure Reports.

---

## Arquitectura

```
src/
├── main/java/com/demoshop/
│   ├── config/          # Configuración tipada con Owner (browser, URLs, timeouts)
│   ├── core/            # Abstracciones del navegador (BrowserManager, PageActions, WaitHelper)
│   ├── domain/          # Modelos de dominio (User, Product, enums)
│   │   └── enums/       # Enumeraciones (BrowserType, ProductCategory)
│   ├── factories/       # Fábricas de page objects
│   ├── pages/           # Page Object Model (POM)
│   └── utils/           # Utilidades (DataGenerator, AllureUtils)
├── test/java/com/demoshop/tests/
│   ├── base/            # BaseTest (setup/teardown con ciclo de vida JUnit 5)
│   ├── registration/    # Pruebas de registro de usuario
│   ├── login/           # Pruebas de inicio de sesión
│   ├── cart/            # Pruebas del carrito de compras
│   └── checkout/        # Pruebas del proceso de checkout
├── main/resources/      # config.properties
└── test/resources/      # allure.properties
```
---

## Tecnologías y dependencias

| Dependencia | Propósito |
|-------------|-----------|
| **Playwright 1.49** | Automatización cross-browser (Chromium, Firefox, WebKit). |
| **JUnit 5 (Jupiter)** | Framework de testing con soporte de parámetros, ordenamiento y anidación. |
| **Allure 2.29** | Reportes HTML con steps, screenshots, timeline y categorización. |
| **Owner 1.0.12** | Configuración tipada vía interfaces + archivos `.properties`. |
| **AssertJ 3.27** | Aserciones fluidas con mensajes descriptivos. |
| **Lombok 1.18.36** | Reducción de boilerplate (getters, constructores, builders). |
| **Java Faker 1.0.2** | Generación de datos de prueba realistas. |
| **SLF4J + Logback** | Logging estructurado con configuración externa. |

---

## Requisitos

- **Java 21** (JDK 21+)
- **Maven 3.9+**
- **Playwright browsers** (instalar después de clonar)

```bash
# Instalar navegadores de Playwright
mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="install chromium"
```

O alternativamente:

```bash
# Usar el CLI de Playwright directamente
pwsh -Command "& { npx playwright install chromium }"
```

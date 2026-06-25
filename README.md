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

### Capas

| Capa | Responsabilidad |
|------|----------------|
| **Config** | Lectura tipada de propiedades usando Owner. Configuración de browser, URLs, timeouts, viewport. |
| **Core** | Gestión del ciclo de vida del navegador (ThreadLocal para paralelización). Acciones atómicas sobre la página con logging y steps de Allure. Helpers de espera condicional. |
| **Domain** | Modelos de datos (User, Product) y enumeraciones. Sin dependencias de infraestructura. |
| **Pages** | Page Object Model. Cada página expone métodos de negocio (`registerUser()`, `loginAs()`, `proceedToCheckout()`). Encapsulan selectores y acciones. |
| **Factories** | Fábrica de page objects para inyección limpia de dependencias. |
| **Tests** | Casos de prueba organizados por feature. Heredan de BaseTest que maneja setup/teardown. |
| **Utils** | Generación de datos de prueba con Java Faker. Captura de screenshots/attachments para Allure. |

### Flujo de ejecución

```
BaseTest.setUp()  →  BrowserManager.createPage()  →  PageFactory  →  Test method  →  BaseTest.tearDown()
     (config)           (Playwright launch)          (page objects)   (business logic)   (screenshot + close)
```

---

## Patrones de diseño

| Patrón | Aplicación |
|--------|-----------|
| **Page Object Model (POM)** | Cada página web tiene su clase correspondiente en `pages/` que encapsula selectores y acciones. |
| **Factory Pattern** | `PageFactory` centraliza la creación de page objects. |
| **Fluent Interface** | Los métodos de page objects retornan `this` o la página siguiente, permitiendo encadenamiento (`registerPage.enterName().enterEmail().clickRegister()`). |
| **ThreadLocal + Singleton** | `BrowserManager` usa `ThreadLocal` para aislamiento en ejecución paralela. |
| **Value Object** | `User`, `Product`, `BrowserConfig` son inmutables con Lombok `@Builder`. |
| **Strategy Pattern** | `BrowserManager` selecciona el motor del navegador según configuración (Chromium/Firefox/WebKit). |
| **Config Facade** | `Configuration` (Owner) abstrae la lectura de propiedades con defaults. |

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

---

## Ejecución

### Todas las pruebas

```bash
mvn clean test
```

### Por tag

```bash
mvn test -D groups="smoke"
mvn test -D groups="registration"
mvn test -D groups="login,cart"
```

### Por clase

```bash
mvn test -D test=RegistrationTest
mvn test -D test=LoginTest,CartTest
```

### Con browser específico

```bash
mvn test -D browser=firefox
mvn test -D browser=webkit
```

### Headless mode

```bash
mvn test -D headless=true
```

### Configuración completa CLI

```bash
mvn clean test \
  -D browser=chromium \
  -D headless=true \
  -D timeout.seconds=60 \
  -D groups=smoke
```

---

## Reportes Allure

### Generar y visualizar

```bash
# Generar el reporte desde resultados
mvn allure:report

# Abrir el reporte en navegador
mvn allure:serve
```

El reporte incluye:

- **Overview** — Resumen de ejecución, duración, tasa de éxito.
- **Categories** — Tests agrupados por tipo (flaky, broken, passed).
- **Suites** — Tests organizados por clase de prueba.
- **Graphs** — Gráficos de duración, tendencias, severidad.
- **Timeline** — Línea de tiempo de ejecución.
- **Behaviors** — Tests agrupados por epic/feature/story (Allure annotations).
- **Packages** — Tests agrupados por paquete Java.

Los resultados se almacenan en `target/allure-results/` y el reporte HTML en `target/site/allure-maven-plugin/`.

### Estructura del reporte

Cada test captura:
1. **Steps** — Cada `@Step` anotado se muestra como paso expandible.
2. **Screenshots** — Captura automática en caso de fallo.
3. **Parameters** — Datos de prueba usados.
4. **Tags** — Smoke, regression, feature tags.
5. **Severity** — Blocker, Critical, Normal, Minor, Trivial.

---

## Estructura de tests

| Test Class | Features | Tags |
|------------|----------|------|
| `RegistrationTest` | Registro exitoso, validación de campos vacíos, email duplicado | `registration`, `smoke` |
| `LoginTest` | Login exitoso, login inválido, email inexistente, navegación | `login`, `smoke` |
| `CartTest` | Agregar producto, actualizar cantidad, remover producto, checkout navigation | `cart`, `smoke` |
| `CheckoutTest` | Checkout completo con confirmación, flujo de pasos | `checkout`, `smoke` |

---

## Suposiciones

1. **Entorno estable**: La URL base `https://demowebshop.tricentis.com` es accesible y no requiere autenticación previa.
2. **Sin CAPTCHA**: El sitio de demostración no implementa CAPTCHA ni verificación humana.
3. **Datos aislados**: Cada test genera datos únicos (email aleatorio) para evitar colisiones en ejecución paralela.
4. **Estado limpio**: Cada test asume que puede limpiar su estado (carrito, sesión) al iniciar/finalizar.
5. **Monousuario por test**: No se comparten sesiones entre tests; cada test opera con un browser/contexto nuevo.
6. **Red local**: Las pruebas se ejecutan contra el sitio público de Tricentis, asumiendo conectividad a Internet.
7. **Sin UI state persistente**: El sitio no conserva estado entre sesiones que afecte pruebas futuras.

---

## Decisiones técnicas

| Decisión | Motivo | Alternativa considerada |
|----------|--------|------------------------|
| **Owner para config** | Configuración tipada sin boilerplate. Casteo automático de tipos. Fácil override vía CLI o variables de entorno. | Properties manual con `System.getProperty()`, YAML (más complejo). |
| **ThreadLocal en BrowserManager** | Permite ejecución paralela out-of-the-box sin compartir estado entre hilos. Cada hilo tiene su Page/BrowserContext. | Browser pool (más complejo, sobredimensionado para este alcance). |
| **Fluent API en pages** | Tests más legibles. Reducción de variables intermedias. Encadenamiento natural. | Métodos que retornan `void` (menos expresivo, más líneas de test). |
| **Java Faker** | Datos realistas y variados. Soporte de locales. API simple y mantenible. | Datos hardcodeados (frágil, no escalable), DataFaker (similar). |
| **Allure + AspectJ** | Steps automáticos sin repetir código. Screenshots en fallo con una sola línea. | Solo logging (pierde trazabilidad visual). |
| **AssertJ sobre JUnit assertions** | Mensajes de error descriptivos. Aserciones encadenables. `as()` para descripción contextual. | Hamcrest (menos fluido), AssertJ (más moderno). |
| **POM sin PageFactory de Playwright** | `BrowserManager` administra el ciclo de vida. Cada page recibe `Page` por constructor. Control total sobre inicialización. | `PageFactory` con anotaciones `@FindBy` (acopla inicialización, menos flexible). |
| **BaseTest con @BeforeEach/@AfterEach** | Ciclo de vida JUnit 5 estándar. Compatible con tags, paralelización, reporting. | @BeforeAll + singleton browser (comparte estado, no paralelizable). |

---

## Posibles mejoras futuras

### 1. Ejecución paralela avanzada
```xml
<!-- pom.xml ya incluye paralelización por clases -->
<parallel>classes</parallel>
<threadCount>4</threadCount>
```
**Mejora**: Usar `@Execution(CONCURRENT)` a nivel de método con `per-spec` parallel. Implementar `ParallelExecutionTestEngine` personalizado para balancear carga según duración histórica.

### 2. Integración CI/CD (GitHub Actions)
```yaml
- name: Run tests
  run: mvn clean test -D headless=true
- name: Generate Allure Report
  run: mvn allure:report
- name: Deploy report to Pages
  uses: peaceiris/actions-gh-pages@v3
  with:
    publish_dir: ./target/site/allure-maven-plugin
```
**Mejora**: Añadir matrix de browsers (`chromium`, `firefox`, `webkit`), caching de dependencias, reporte histórico de Allure, notificaciones Slack/Teams en fallo.

### 3. Soporte multiambiente
Implementar configuración por entorno:
```properties
# config-dev.properties
base.url=https://dev.demowebshop.tricentis.com
# config-staging.properties
base.url=https://staging.demowebshop.tricentis.com
```
Usar `@Sources({"classpath:config-${env}.properties", "classpath:config.properties"})` en Owner para resolver según variable `${env}`.

### 4. Manejo avanzado de datos de prueba

| Enfoque | Descripción |
|---------|-------------|
| **Fixture JSON/YAML** | Data-driven testing con archivos externos (ej: `test-data/registration/valid-users.json`). |
| **Base de datos embebida** | H2 o SQLite para fixtures con joins y relaciones. |
| **API seeding** | Crear datos vía API antes de la prueba E2E para reducir dependencias de UI. |
| **TestContainers** | Contenedores Docker con datos precargados para entornos efímeros. |

### 5. Contenerización con Docker
```dockerfile
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml . && mvn dependency:go-offline
COPY src/ src/ && mvn package -DskipTests

FROM eclipse-temurin:21-jre AS test
RUN apt-get update && apt-get install -y libnss3 libatk-bridge2.0-0 libdrm2 libxkbcommon0 libgbm1
COPY --from=build /app/target/*.jar /app/
CMD ["mvn", "test", "-D headless=true"]
```
**Mejora**: Docker Compose con servicios auxiliares (mock server, Allure server). Playwright browsers instalados en la imagen.

### 6. Estrategias de reporting y observabilidad

- **Allure TestOps** — Integración con gestión de pruebas y analytics.
- **Grafana + Loki** — Agregación de logs de ejecución.
- **Elastic APM** — Trazabilidad distribuida si hay microservicios involucrados.
- **Video recording** — Playwright puede grabar video de cada test para debug visual.
- **Histórico Allure** — Mantener reportes históricos (últimos 30 builds) con `allure-history`.

### 7. Integración con herramientas de gestión de pruebas

| Herramienta | Integración |
|-------------|-------------|
| **Jira / Xray** | Subir resultados via JUnit XML + Xray API. Vincular tests a issues. |
| **TestRail** | Reportar resultados via TestRail API desde `AfterEach`. |
| **Zephyr Scale** | Publicar resultados desde pipeline con token de API. |
| **Allure TestOps** | Dashboard, analytics y defect tracking nativo. |

### 8. Mejoras en el framework

- **RetryAnalyzer personalizado** — Reintentar tests flaky con lógica configurable (máximo N intentos, sólo ciertos errores).
- **Dynamic wait strategy** — Tiempos de espera adaptativos basados en rendimiento observado.
- **Visual regression testing** — Comparación de screenshots con Applitools o Percy.
- **API layer** — Separar tests de API y UI en módulos diferenciados (multi-module Maven).
- **Dependency injection** — Integrar Guice o Spring para inyección de dependencias en page objects.
- **Cucumber/SpecFlow** — BDD con Gherkin si el equipo requiere lenguaje natural en los escenarios.
- **WireMock / MockServer** — Simular servicios externos para pruebas de checkout con diferentes medios de pago.
- **Performance baseline** — Medir tiempos de carga y comparar contra baseline en cada build.

---

## Licencia

Proyecto educativo para demostración de automatización de pruebas. Sin licencia específica.

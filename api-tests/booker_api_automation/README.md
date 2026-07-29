# AUTOMATIZACIÓN DE PRUEBAS A SERVICIOS WEB RESTFUL - BOOKER API Testing Suite

Framework de automatización para testing de APIs REST usando Java y Maven.

## Requisitos Previos

* Java 17+
* Maven 3.6+

### Tecnologías Utilizadas

* **Java 17** - Lenguaje de programación
* **Maven 3.5.0** - Gestor de dependencias y build
* **TestNG 7.7.1** - Framework de testing
* **REST Assured 5.3.2** - Testing de APIs REST
* **Allure 2.28.1** - Generador de reportes
* **Logback 1.4.14** - Logging

## Ejecutar Pruebas

### ⭐ Recomendado: Ejecutar con resumen claro
```bash
./test-report.sh
```
Muestra el resumen de tests de forma clara: ✅ Pasados, ❌ Fallos, etc.

### Ejecutar todos los tests
```bash
mvn test
```

### Ejecutar tests por grupo
```bash
# Solo tests de Booking
mvn test -DsuiteXmlFile=src/test/resources/suites/SingleTest_Booking.xml

# Solo tests de Auth
mvn test -DsuiteXmlFile=src/test/resources/suites/SingleTest_Auth.xml

# Solo tests de Ping
mvn test -DsuiteXmlFile=src/test/resources/suites/SingleTest_Ping.xml
```

### Generar reporte Allure
```bash
mvn io.qameta.allure:allure-maven:serve
```
Abre el navegador con el reporte interactivo de las pruebas.

## Estructura del Proyecto

```
├── src/test/
│   ├── java/
│   │   └── com/booker/testing/
│   │       ├── tests/          # Tests (Auth, Booking, Ping)
│   │       ├── base/           # Configuración base
│   │       ├── model/          # Modelos de datos
│   │       └── utilities/      # Utilidades
│   └── resources/
│       ├── suites/             # Suites de TestNG
│       └── schemas/            # Esquemas JSON para validación
├── postman/                    # Colección Postman (referencia)
└── pom.xml                     # Dependencias Maven

```

## Estado de los Tests

✅ **13/13 tests pasando**
- Booking: 11 tests
- Auth: 1 test
- Ping: 1 test

## API Testeada

Base URL: `https://restful-booker.herokuapp.com`

Endpoints cubiertos:
- `GET /booking` - Lista de reservas
- `POST /booking` - Crear reserva
- `GET /booking/{id}` - Obtener reserva
- `PUT /booking/{id}` - Actualizar reserva
- `DELETE /booking/{id}` - Eliminar reserva
- `POST /auth` - Autenticación

## Notas

- Los tests están organizados por suite para ejecución independiente
- Todos los tests con dependencias se ejecutan en orden
- Los reportes de ejecución se generan en `./target/surefire-reports/`

### ℹ️ Sobre la advertencia de SLF4J

Es normal ver esta advertencia al ejecutar los tests:
```
SLF4J: Failed to load class "org.slf4j.impl.StaticLoggerBinder".
SLF4J: Defaulting to no-operation (NOP) logger implementation
```

**Esto NO es un error.** Es una característica de SLF4J 2.0+ y no afecta la ejecución de los tests.
El logging funciona correctamente con Logback 1.5.6.

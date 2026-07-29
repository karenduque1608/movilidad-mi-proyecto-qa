# Estándares de Documentación del Proyecto

Documento que establece los estándares y convenciones para toda la documentación del proyecto Movilidad v2026.

**Versión:** 1.0  
**Fecha:** Julio 2026  
**Propósito:** Mantener consistencia, claridad y calidad en toda la documentación

---

## 📋 Tabla de Contenidos

- [Archivos de Documentación](#archivos-de-documentación)
- [Convenciones de Escritura](#convenciones-de-escritura)
- [Convenciones de Código](#convenciones-de-código)
- [Estructura de Ejemplos](#estructura-de-ejemplos)
- [Control de Calidad](#control-de-calidad)

---

## 📄 Archivos de Documentación

### 1. README.md (Principal)
**Ubicación:** Raíz del proyecto  
**Audiencia:** Desarrolladores nuevos, DevOps  
**Actualización:** Cuando hay cambios en setup o ejecución

**Secciones Obligatorias:**
```
1. Título y descripción breve
2. Tabla de contenidos
3. Requisitos previos (software + variables de entorno)
4. Instalación paso a paso
5. Configuración del proyecto
6. Estructura del proyecto
7. Ejecución de pruebas
8. Generación de reportes
9. Herramientas utilizadas
10. Consideraciones especiales
```

**Estilo:**
- Lenguaje: Español o Inglés (consistente)
- Emojis: Sí, para secciones (📋, 🛠️, 🧪, etc.)
- Código: Bloques de código con lenguaje especificado
- Enlaces: Internos (#secciones) y externos (URLs)

---

### 2. AI_USAGE.md (Transparencia de IA)
**Ubicación:** Raíz del proyecto  
**Audiencia:** Desarrolladores, auditoría  
**Actualización:** Después de usar nuevas herramientas o prompts

**Secciones Obligatorias:**
```
1. Herramientas utilizadas (con rol y frecuencia)
2. Casos de uso específicos (mín. 5-8)
3. Ejemplos de prompts clave (mín. 2-3)
4. Reflexión técnica (impacto en velocidad y calidad)
5. Errores y alucinaciones comunes
6. Correcciones realizadas
7. Aprendizajes principales
8. Recomendaciones futuras
```

**Inclusiones Requeridas por Sección:**

**Herramientas:**
- Nombre de la herramienta
- Rol principal (qué se usa para)
- Frecuencia de uso
- Funcionalidades clave
- Limitaciones encontradas

**Casos de Uso:**
- Descripción de la tarea
- Asistente utilizado
- Complejidad (Baja/Media/Alta)
- Resultado obtenido
- Impacto cuantificable

**Prompts Clave:**
- Prompt completo
- Contexto y por qué fue necesario
- Valor aportado
- Comparación antes/después

**Reflexión Técnica:**
- Métricas de velocidad (%)
- Métricas de calidad (consistencia, bugs, etc.)
- Factores clave de éxito
- Riesgos identificados

---

### 3. PROJECT_STRUCTURE.md (Arquitectura)
**Ubicación:** Raíz del proyecto  
**Audiencia:** Arquitectos, lead developers  
**Actualización:** Cuando hay cambios estructurales

**Secciones Obligatorias:**
```
1. Objetivo del proyecto
2. Estado actual
3. Arquitectura (diagrama de módulos)
4. Tecnologías utilizadas
5. Archivos de configuración clave
6. Flujo de ejecución
7. Próximos pasos
```

---

### 4. APPIUM_SETUP.md (Setup Detallado)
**Ubicación:** Raíz del proyecto  
**Audiencia:** QA Engineers, DevOps  
**Actualización:** Cuando hay cambios en Appium o configuración

**Contenido Requerido:**
- Instalación de Appium
- Configuración de drivers (UiAutomator2, XCUITest)
- Validación con appium-doctor
- Troubleshooting común

---

### 5. SETUP_ANDROID_TESTING.md (Específico Android)
**Ubicación:** Raíz del proyecto  
**Audiencia:** QA Engineers Android  
**Actualización:** Cuando hay cambios Android-específicos

**Contenido Requerido:**
- Android SDK setup
- Emulador vs dispositivo real
- ADB configuración
- Troubleshooting Android

---

## ✏️ Convenciones de Escritura

### Títulos
```markdown
# H1 - Solo uno por documento (título principal)
## H2 - Secciones principales
### H3 - Subsecciones
#### H4 - Detalles
```

### Énfasis
```markdown
**Bold** - Términos importantes, herramientas, tecnologías
*Italic* - Énfasis ocasional, variables
`Código inline` - Nombres de archivos, comandos cortos, variables
```

### Listas
```markdown
# Ordenada (para pasos):
1. Primer paso
2. Segundo paso
3. Tercer paso

# No ordenada (para elementos):
- Elemento 1
- Elemento 2
- Elemento 3

# Con detalles:
- **Item:** Descripción del item
```

### Notas y Advertencias
```markdown
> **Nota:** Información adicional importante

⚠️ **Advertencia:** Cuidado con esto

✅ **Éxito:** Esto está bien

❌ **Error:** Esto está mal

> Note: Información secundaria
```

### Tablas
```markdown
| Columna 1 | Columna 2 | Columna 3 |
|-----------|-----------|-----------|
| Dato 1    | Dato 2    | Dato 3    |
| Dato 4    | Dato 5    | Dato 6    |
```

### Bloques de Código

**Con lenguaje:**
````markdown
```bash
mvn clean install
```

```java
public void loginUser(String email, String password) {
    // código
}
```

```json
{
  "key": "value"
}
```
````

**Sin lenguaje (para output):**
````markdown
```
Output del comando
Línea 2
Línea 3
```
````

---

## 🔤 Convenciones de Código

### Nombres de Clases

**Page Object Classes:**
```java
public class LoginPage extends BasePage { }
public class HomePage extends BasePage { }
public class SettingsPage extends BasePage { }
```

**Step Definition Classes:**
```java
public class ClickSteps { }
public class ValidationSteps { }
public class NavigationSteps { }
```

**Hook Classes:**
```java
public class AndroidHooks { }
public class IOSHooks { }
```

---

### Nombres de Métodos

**Page Objects (interacciones):**
```java
public void clickLoginButton() { }
public void fillEmailField(String email) { }
public void selectOption(String option) { }
```

**Step Definitions:**
```java
@When("User clicks login button")
public void userClicksLoginButton() { }

@Then("User should see home screen")
public void userShouldSeeHomeScreen() { }
```

---

### Selectores/Locators

**Convención de nombres:**
```java
// Patrón: componentTypeLocatorType
private By emailInputField = By.id("com.app:id/email_input");
private By loginButton = By.xpath("//*[@content-desc='Login']");
private By errorMessage = By.id("com.app:id/error_message");
```

**Orden de preferencia:**
1. `resource-id` (Android) o `name` (iOS) - Más confiable
2. `content-desc` (Android) o `label` (iOS) - Descriptivo
3. `XPath` con predicados - Menos frágil
4. `XPath` por índice - Último recurso

---

### Archivos Feature (Gherkin)

**Estructura:**
```gherkin
Feature: Descripción clara de la funcionalidad
  Contexto de por qué esta funcionalidad es importante
  
  Background:
    Given Precondición compartida por todos los escenarios
  
  @Tag1 @Tag2
  Scenario: Descripción clara del caso de uso
    Given Contexto inicial
    When Acción del usuario
    Then Resultado esperado
```

**Naming:**
- Feature files: `feature_name.feature` (snake_case)
- Scenario names: Descriptivos, sin "Test", sin números
- Tags: `@SmokeTest`, `@LoginFlow`, `@NegativeTest`, `@Regression`

---

## 📐 Estructura de Ejemplos

### Ejemplo de Comando Ejecutable

```bash
# Descripción corta de qué hace el comando
mvn clean -pl android -am test -Dconfig=localMac -Dserver=0

# O con comentarios explicativos:
# -pl android       = Ejecutar solo módulo android
# -am               = Agregar módulos dependientes (commons)
# -Dconfig=localMac = Usar configuración 'localMac' del appium.json
# -Dserver=0        = Usar servidor en índice 0
```

### Ejemplo de Configuración JSON

```json
{
  "section": {
    "key1": "value1",
    "key2": "value2"
  }
}
```

Con explicación:
```
"section" - Descripción de qué es esta sección
  "key1" - Qué representa esta clave
  "key2" - Qué representa esta clave
```

### Ejemplo de Árbol de Directorios

```
directorio/
├── archivo1.txt           # Propósito de archivo1
├── subdirectorio/
│   ├── archivo2.txt       # Propósito de archivo2
│   └── archivo3.txt       # Propósito de archivo3
└── archivo4.txt           # Propósito de archivo4
```

---

## ✅ Control de Calidad

### Checklist Pre-Publicación

**Contenido:**
- [ ] Información es precisa y actual
- [ ] Ejemplos son ejecutables
- [ ] Comandos están correctos
- [ ] Paths existen y son correctos
- [ ] Versiones mencionadas son actuales
- [ ] Links funcionan (internos y externos)

**Formato:**
- [ ] Markdown está bien formado
- [ ] Títulos tienen jerarquía correcta
- [ ] Código tiene lenguaje especificado
- [ ] Tablas están alineadas
- [ ] No hay typos

**Completitud:**
- [ ] Todas las secciones esperadas están presentes
- [ ] Ejemplos son suficientes y claros
- [ ] Instrucciones paso a paso son completas
- [ ] Troubleshooting cubre casos comunes

**Consistencia:**
- [ ] Lenguaje (español/inglés) es consistente
- [ ] Términos técnicos se usan igual
- [ ] Convenciones de nombre se siguen
- [ ] Tono es profesional

---

## 📅 Mantenimiento

### Revisión Regular

- **Trimestral:** Revisar que información sigue siendo válida
- **Después de cambios:** Actualizar docs afectadas
- **Anualmente:** Auditoría completa de documentación

### Proceso de Actualización

1. Editar el archivo correspondiente
2. Validar cambios (checklist arriba)
3. Actualizar fecha de "Última actualización"
4. Revisar links relacionados
5. Confirmar cambios en control de versiones

---

## 📚 Archivos de Referencia

En el proyecto encontrarás:
- `/README.md` - Setup e instrucciones
- `/AI_USAGE.md` - Transparencia de IA
- `/PROJECT_STRUCTURE.md` - Arquitectura
- `/APPIUM_SETUP.md` - Setup Appium
- `/SETUP_ANDROID_TESTING.md` - Android específico
- `/DOCUMENTATION_STANDARDS.md` - Este archivo

---

**Última actualización:** Julio 29, 2026  
**Autor:** Karen Duque  
**Versión:** 1.0

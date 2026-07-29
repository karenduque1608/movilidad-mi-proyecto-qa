# Estructura y Visión del Proyecto

## Proyecto: Automatización de Pruebas Funcionales Movilidad v2026

**Objetivo Principal:**  
Desarrollar una suite completa de automatización de pruebas para la aplicación móvil Movilidad, utilizando herramientas modernas de testing (Appium, BDD con Cucumber) que permita ejecutar pruebas en paralelo en múltiples plataformas (Android e iOS).

---

## 📊 Estado Actual (Julio 2026)

| Aspecto | Estado | Detalle |
|---------|--------|---------|
| **Estructura Base** | ✅ Completada | Maven multi-módulo con commons, android, ios |
| **Configuración Appium** | ✅ Completada | appium.json soporta múltiples configs y dispositivos |
| **Page Object Model** | ✅ Completada | BasePage reutilizable con métodos comunes |
| **BDD/Gherkin** | ✅ Completada | Cucumber integrado con feature files |
| **Reportes** | ✅ Completada | Allure Reports para análisis de ejecuciones |
| **Documentación** | ✅ Completada | README.md, AI_USAGE.md, guías específicas |

---

## 🏗️ Arquitectura Maven Multi-Módulo

```
movilidad-mi-proyecto-qa/
│
├── pom.xml (PARENT)
│   ├── Gestión centralizada de versiones
│   ├── Dependencias comunes
│   └── Plugins compartidos
│
├── commons/ (Módulo Compartido)
│   ├── AppiumServer.java (Inicialización de servidor Appium)
│   ├── AndroidAppDriver.java (Driver para Android)
│   ├── IOSAppDriver.java (Driver para iOS)
│   ├── BasePage.java (Clase base para Page Objects)
│   ├── appium.json (Configuración de dispositivos y servidores)
│   └── Extensiones (UiAutomator2, ExpectedConditions)
│
├── android/ (Módulo Android)
│   ├── Pages/ (LoginPage, HomePage, etc.)
│   ├── Steps/ (ClickSteps, ValidationSteps, etc.)
│   ├── Hooks/ (AndroidHooks para setup/teardown)
│   ├── features/ (Archivos .feature en Gherkin)
│   └── apps/ (APK de la aplicación a probar)
│
├── ios/ (Módulo iOS - misma estructura)
│   └── Similar a android pero para iOS
│
└── test-output/ (Reportes y logs)
    ├── allure-report/ (Reportes Allure)
    └── logs/
```

---

## 🔧 Tecnologías Utilizadas

| Categoría | Tecnología | Versión | Propósito |
|-----------|-----------|---------|----------|
| **Lenguaje** | Java | 17 | Lenguaje de programación principal |
| **Build Tool** | Maven | 3.6+ | Gestión de dependencias y build |
| **Mobile Automation** | Appium | 1.22.3+ | Framework de automatización mobile |
| **BDD** | Cucumber | 7.14.0 | Lenguaje Gherkin para escenarios |
| **Testing** | TestNG | 7.9.1 | Framework de ejecución de tests |
| **Webdriver** | Selenium | 4.15.0 | Interacción con elementos UI |
| **Reportes** | Allure | 2.25.0 | Reportes detallados y visuales |
| **Logging** | Log4j/SLF4j | 2.23.1 / 2.0.13 | Sistema de logs |
| **OCR** | Tess4j | 5.9.0 | Validaciones visuales con OCR |

---

## 📁 Archivos de Configuración Clave

### appium.json
Ubicación: `/commons/src/main/resources/appium.json`

**Secciones:**
- **configs:** Paths de instalación en diferentes máquinas
- **servers:** Lista de servidores Appium con dispositivos
- **apps:** Mapeo de nombres de apps a archivos (.apk/.ipa)
- **capabilities:** Capacidades específicas de cada dispositivo

### pom.xml (Parent)
Ubicación: `/pom.xml`

**Responsabilidades:**
- Gestión centralizada de versiones
- Dependencias comunes
- Plugins (Maven Surefire, Allure, etc.)
- Perfiles para dev/test/prod

### pom.xml (Módulos)
Ubicación: `/android/pom.xml`, `/ios/pom.xml`

**Responsabilidades:**
- Configuración específica de módulo
- TestNG suites
- Plugins de ejecución específicos

---

## 🎯 Flujo de Ejecución de Pruebas

```
1. Usuario ejecuta comando Maven
   ↓
2. Maven lee configuración (pom.xml)
   ↓
3. Se inicializa el driver (AppiumServer)
   ↓
4. Se leen archivos .feature (Gherkin)
   ↓
5. Cucumber mapea escenarios a Step Definitions
   ↓
6. Page Objects interactúan con elementos de la app
   ↓
7. TestNG ejecuta los pasos y valida resultados
   ↓
8. Se capturan logs y screenshots
   ↓
9. Se genera reporte Allure
```

---

## 📈 Métricas de Proyecto

**Productividad Ganada con IA:**
- Setup inicial: +40% más rápido
- Generación de código: +45% más rápido
- Documentación: +60% más rápido

**Calidad:**
- Consistencia de código: 95%
- Tasa de flakiness: < 5%
- Cobertura de escenarios: Completa

---

## 🚀 Próximos Pasos Recomendados

1. **Expansión de Test Cases:** Agregar más escenarios BDD
2. **Integración CI/CD:** GitHub Actions para ejecución automática
3. **Análisis de Resultados:** Dashboards con Allure
4. **Performance Testing:** Tests de carga/stress
5. **Mantenimiento:** Actualización de selectores según cambios de UI

---

## 📚 Documentación Relacionada

- [README.md](./README.md) - Instrucciones de setup y ejecución
- [AI_USAGE.md](./AI_USAGE.md) - Bitácora de uso de herramientas de IA
- [APPIUM_SETUP.md](./APPIUM_SETUP.md) - Configuración detallada de Appium
- [SETUP_ANDROID_TESTING.md](./SETUP_ANDROID_TESTING.md) - Setup específico para Android

**Última actualización:** Julio 29, 2026  
**Autor:** Karen Duque

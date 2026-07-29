# Automatización de Pruebas Funcionales - Movilidad v2026

Repositorio de automatización de pruebas funcionales para la aplicación Movilidad v2026. Proyecto desarrollado con **Java**, **Appium** y **Cucumber**.

**Autor:** Karen Duque  
**Última actualización:** Julio 2026

---

## 📋 Tabla de Contenidos

- [Requisitos Previos](#requisitos-previos)
- [Instalación](#instalación)
- [Quick Start](#-quick-start--inicio-rápido)
- [Configuración del Proyecto](#configuración-del-proyecto)
- [Estructura del Proyecto](#estructura-del-proyecto)
- [Ejecución de Pruebas](#ejecución-de-pruebas)
- [Generación de Reportes](#generación-de-reportes)
- [Herramientas Utilizadas](#herramientas-utilizadas)
- [Consideraciones Especiales](#consideraciones-especiales)

---

## 📦 Requisitos Previos

### Software Requerido

Antes de comenzar, asegúrate de tener instalado:

- **Java JDK 17+** - [Descargar](https://www.oracle.com/java/technologies/javase-jdk17-downloads.html)
- **Node.js 16+** - [Descargar](https://nodejs.org/)
- **Maven 3.6+** - [Descargar](https://maven.apache.org/)
- **Android SDK** (para pruebas en Android) - [Descargar](https://developer.android.com/studio)
- **Xcode** (para pruebas en iOS, solo macOS) - [App Store](https://apps.apple.com/app/xcode/id497799835)

### Variables de Entorno

Configura las siguientes variables de entorno en tu sistema:

#### macOS/Linux
```bash
# En ~/.zshrc o ~/.bash_profile
export JAVA_HOME=/Library/Java/JavaVirtualMachines/openjdk-17.jdk/Contents/Home
export ANDROID_HOME=/Users/$USER/Library/Android/sdk
export PATH=$PATH:$ANDROID_HOME/platform-tools:$ANDROID_HOME/tools
export MAVEN_HOME=/usr/local/maven
export PATH=$PATH:$MAVEN_HOME/bin
```

#### Windows
```cmd
setx JAVA_HOME "C:\Program Files\Java\openjdk-17"
setx ANDROID_HOME "C:\Users\%USERNAME%\AppData\Local\Android\Sdk"
setx PATH "%PATH%;%ANDROID_HOME%\platform-tools;%ANDROID_HOME%\tools"
setx MAVEN_HOME "C:\Program Files\apache-maven-3.8.x"
setx PATH "%PATH%;%MAVEN_HOME%\bin"
```

### Verificación de Requisitos

Ejecuta el siguiente comando para validar que todo esté correctamente configurado:

```bash
appium-doctor
```

---

## 🛠️ Instalación

### Paso 1: Clonar el Repositorio

```bash
git clone <repository-url>
cd movilidad-mi-proyecto-qa
```

### Paso 2: Instalar Appium y Herramientas de Desarrollo

```bash
# Instalar Appium globalmente
npm install -g appium

# Instalar inspectores de Appium (opcional pero recomendado)
npm install -g appium-doctor appium-inspector

# Instalar drivers de Appium
appium driver install uiautomator2  # Para Android
appium driver install xcuitest      # Para iOS
```

### Paso 3: Descargar Dependencias del Proyecto

```bash
# Desde la raíz del proyecto
mvn clean install -DskipTests
```

### Paso 4: Descargar Herramientas Adicionales

```bash
# Vysor (para Android) - Descargar desde: https://www.vysor.io/

# O instalar mediante npm:
npm install -g vysor-cli
```

---

## ⏺️ Quick Start - Inicio Rápido

### Instalación (Una sola vez)

```bash
# 1. Clona o descarga el proyecto
git clone <repo-url>
cd movilidad-mi-proyecto-qa

# 2. Instala dependencias Maven
mvn clean install

# 3. Configura el Android SDK y Java 17
# Ya está configurado en ~/.zshrc
```

### Para Correr los Tests (Cada vez que ejecutas)

**Abre 3 terminales:**

#### Terminal 1: Inicia Appium Server
```bash
appium
```

#### Terminal 2: Inicia el Emulador
```bash
emulator -avd Pixel_4_API_33
```

#### Terminal 3: Ejecuta los Tests
```bash
# Opción 1: Usar el script run-tests.sh
/Users/karenalexandraduquesolarte/AutomationFrameworks/GitHub/movilidad-mi-proyecto-qa/run-tests.sh android karenalexandraduquesolarte 0

# Opción 2: Comando Maven directo
mvn clean -pl android -am test -Dconfig=localMac -Dserver=0
```

> **Nota:** Los valores específicos (`android`, `karenalexandraduquesolarte`, `0`) se pueden personalizar según tu configuración. Ver sección de [Ejecución de Pruebas](#ejecución-de-pruebas) para más detalles.

---

## ⚙️ Configuración del Proyecto

### Archivo appium.json

El archivo `/commons/src/main/resources/appium.json` contiene toda la configuración necesaria para ejecutar las pruebas.

#### Sección: Configuraciones del Sistema (configs)

Define los paths donde están instaladas las herramientas en tu máquina:

```json
"configs": {
  "localMac": {
    "android": "/Users/username/Library/Android/sdk",
    "java": "/Library/Java/JavaVirtualMachines/openjdk-17.jdk/Contents/Home",
    "node": "/usr/local/bin/node",
    "executable": "/usr/local/bin/appium",
    "log": "target/appium.log"
  },
  "localWindows": {
    "android": "C:\\Users\\username\\AppData\\Local\\Android\\Sdk",
    "java": "C:\\Program Files\\Java\\openjdk-17",
    "node": "C:\\Program Files\\nodejs\\node.exe",
    "executable": "C:\\Users\\username\\AppData\\Roaming\\npm\\appium.cmd",
    "log": "target/appium.log"
  }
}
```

#### Sección: Configuración de Servidores (servers)

Define los dispositivos y aplicaciones a probar:

```json
"servers": [
  {
    "os": "android",
    "ip": "0.0.0.0",
    "port": 4723,
    "device": "androidReal12",
    "app": "movilidadApp"
  },
  {
    "os": "ios",
    "ip": "0.0.0.0",
    "port": 4725,
    "device": "iosSim15",
    "app": "movilidadApp"
  }
]
```

#### Sección: Aplicaciones (apps)

Define las aplicaciones a probar:

```json
"apps": {
  "movilidadApp": "movilidad-prod.apk"
}
```

#### Sección: Capacidades de Dispositivos (capabilities)

Define las capacidades de cada dispositivo:

```json
"capabilities": {
  "androidReal12": {
    "appium:deviceName": "MyAndroidDevice",
    "platformVersion": "12",
    "automationName": "UiAutomator2"
  },
  "iosSim15": {
    "platformVersion": "15.4",
    "deviceName": "iPhone 13",
    "automationName": "XCUITest"
  }
}
```

---

## 🗂️ Estructura del Proyecto

```
movilidad-mi-proyecto-qa/
├── README.md                          # Este archivo
├── AI_USAGE.md                        # Documentación de uso de herramientas de IA
├── APPIUM_SETUP.md                    # Guía detallada de Appium
├── SETUP_ANDROID_TESTING.md           # Configuración específica para Android
├── pom.xml                            # Configuración Maven principal
├── run-tests.sh                       # Script para ejecutar pruebas
│
├── commons/                           # Módulo compartido
│   ├── pom.xml
│   └── src/main/java/
│       ├── appium/                    # Configuración de Appium
│       ├── drivers/                   # Drivers de Android e iOS
│       ├── extensions/                # Extensiones personalizadas
│       └── readers/                   # Lectores de configuración JSON
│
├── android/                           # Módulo de pruebas Android
│   ├── pom.xml
│   ├── testng.xml
│   ├── failedScenarios.xml
│   └── src/test/
│       ├── java/
│       │   ├── hooks/                 # Hooks de Cucumber
│       │   ├── pages/                 # Page Object Model
│       │   ├── sections/              # Secciones de páginas
│       │   └── steps/                 # Definiciones de pasos
│       └── resources/
│           ├── features/              # Archivos .feature (Gherkin)
│           └── apps/                  # Aplicaciones .apk
│
├── ios/                               # Módulo de pruebas iOS
│   └── (misma estructura que android)
│
└── test-output/                       # Reportes y logs de ejecución
```

---

## 🧪 Ejecución de Pruebas

### Comandos Básicos

#### Ejecutar todas las pruebas de Android

```bash
mvn clean -pl android -am test -Dconfig=localMac -Dserver=0
```

#### Ejecutar todas las pruebas de iOS

```bash
mvn clean -pl ios -am test -Dconfig=localMac -Dserver=1
```

#### Ejecutar pruebas con un tag específico

```bash
mvn clean -pl android -am test -Dconfig=localMac -Dserver=0 -Dcucumber.filter.tags=@SmokeTest
```

#### Ejecutar múltiples tags

```bash
mvn clean -pl android -am test -Dconfig=localMac -Dserver=0 -Dcucumber.filter.tags="@SmokeTest or @LoginFlow"
```

### Ejecutar Pruebas Fallidas

Si las pruebas fallan, se genera automáticamente un archivo `rerun.txt`. Para re-ejecutar solo los casos fallidos:

```bash
mvn clean -pl android -am test -Dsuite=failedScenarios.xml -Dconfig=localMac -Dserver=0
```

### Parámetros de Ejecución

| Parámetro | Descripción | Ejemplo |
|-----------|-------------|---------|
| `-pl` | Módulo a ejecutar | `android` o `ios` |
| `-Dconfig` | Configuración a usar (definida en appium.json) | `localMac`, `localWindows` |
| `-Dserver` | Índice del servidor (base 0) | `0`, `1` |
| `-Dcucumber.filter.tags` | Filtro de tags Cucumber | `@SmokeTest`, `@LoginFlow` |
| `-Dsuite` | Archivo TestNG suite customizado | `failedScenarios.xml` |

---

## 📊 Generación de Reportes

### Generar Reporte Allure

```bash
# Desde el módulo (android o ios)
cd android
mvn allure:report
```

### Ver Reporte en Navegador

```bash
# Desde el módulo
mvn allure:serve
```

El reporte se abrirá automáticamente en tu navegador por defecto. Se encuentra en: `target/site/allure-report/`

---

## 🛠️ Herramientas Utilizadas

| Herramienta | Versión | Propósito |
|-------------|---------|----------|
| Java JDK | 17 | Lenguaje de programación |
| Appium | 1.22.3+ | Framework de automatización mobile |
| Maven | 3.6+ | Gestor de dependencias y build |
| Cucumber Java | 7.14.0 | BDD - Lenguaje Gherkin |
| TestNG | 7.9.1 | Framework de testing |
| Selenium Java | 4.15.0 | Interacción con elementos |
| Allure | 2.25.0 | Generación de reportes |
| Log4j | 2.23.1 | Logging |
| Tess4j | 5.9.0 | OCR para validaciones visuales |
| Appium Doctor | Latest | Validación de configuración |
| Appium Inspector | Latest | Inspección de elementos |
| Vysor | Latest | Control remoto de dispositivos |

---

## 📝 Consideraciones Especiales

### Para macOS

Si usas Tesseract (Tess4j), realiza la siguiente configuración:

```bash
# 1. Instalar Tesseract
brew install tesseract

# 2. Navegar al directorio de Tess4j
cd ~/.m2/repository/net/sourceforge/tess4j/tess4j/5.9.0

# 3. Crear carpeta darwin
mkdir darwin

# 4. Copiar librería
cp /usr/local/Cellar/tesseract/5.x.x/lib/libtesseract.dylib darwin/

# 5. Actualizar JAR
jar uf tess4j-5.9.0.jar darwin/libtesseract.dylib
```

### Para Android

Asegúrate de que:
- El emulador o dispositivo físico está conectado
- ADB (Android Debug Bridge) reconoce el dispositivo:
  ```bash
  adb devices
  ```

### Para iOS

Asegúrate de que:
- Xcode está completamente instalado
- WebDriverAgent está configurado (instalado con Appium)
- Los certificados de desarrollo están válidos

---

## 🤝 Contribuir

Para contribuir al proyecto, por favor:

1. Crea un branch para tu feature
2. Realiza tus cambios
3. Ejecuta las pruebas localmente
4. Genera reportes para validar
5. Crea un Pull Request

---

## 📞 Soporte

Para más información, consulta los siguientes documentos:
- [APPIUM_SETUP.md](./APPIUM_SETUP.md) - Configuración detallada de Appium
- [SETUP_ANDROID_TESTING.md](./SETUP_ANDROID_TESTING.md) - Setup específico para Android
- [AI_USAGE.md](./AI_USAGE.md) - Documentación de herramientas de IA utilizadas


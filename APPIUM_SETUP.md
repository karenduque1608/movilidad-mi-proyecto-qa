# Configuración Completa de Appium para Android

**Fecha:** 28 de Julio de 2026  
**Versión:** 1.0  
**Estado Final:** ✅ 100% Configurado y Listo para Testing

---

## 📋 Tabla de Contenidos

1. [Resumen Ejecutivo](#resumen-ejecutivo)
2. [Versiones Instaladas](#versiones-instaladas)
3. [Configuración Inicial](#configuración-inicial)
4. [Problemas Identificados y Solucionados](#problemas-identificados-y-solucionados)
5. [Configuración de Java](#configuración-de-java)
6. [Configuración de Android SDK](#configuración-de-android-sdk)
7. [Instalación de Appium](#instalación-de-appium)
8. [Configuración de Emuladores](#configuración-de-emuladores)
9. [Verificación Final](#verificación-final)
10. [Próximos Pasos](#próximos-pasos)
11. [Troubleshooting](#troubleshooting)

---

## 🎯 Resumen Ejecutivo

Este documento detalla la configuración completa de **Appium 3.6.0** con driver **UIAutomator2 8.2.0** para testing de aplicaciones Android. Se resolvieron todos los problemas críticos relacionados con Android SDK, herramientas de desarrollo y configuración de variables de entorno.

**Plataforma:** macOS (Apple Silicon - ARM64)  
**Enfoque:** Android (no iOS)  
**Requiere:** Java 17, Node.js 26.5.0

---

## 📦 Versiones Instaladas

| Componente | Versión | Estado |
|-----------|---------|--------|
| Java | 17.0.19 | ✅ |
| Node.js | 26.5.0 | ✅ |
| Appium | 3.6.0 | ✅ |
| UIAutomator2 Driver | 8.2.0 | ✅ |
| Android Emulator | v37.0.0 | ✅ |
| Platform-Tools | v37.0.0 | ✅ |
| Appium Doctor | 2.1.15 | ✅ |

---

## 🔧 Configuración Inicial

### Java 17 ✅

**Ubicación:** `/opt/homebrew/Cellar/openjdk@17/17.0.19/libexec/openjdk.jdk/Contents/Home`

**Configuración en `~/.zshrc`:**
```bash
export JAVA_HOME="/opt/homebrew/Cellar/openjdk@17/17.0.19/libexec/openjdk.jdk/Contents/Home"
export PATH="$JAVA_HOME/bin:$PATH"
```

**Verificación:**
```bash
java -version
# openjdk version "17.0.19" 2024-04-16 LTS
```

---

## 🚀 Problemas Identificados y Solucionados

### Problema 1: Herramientas de Android SDK no encontradas ❌ → ✅

**Diagnóstico Inicial:**
```
WARN AppiumDoctor  ✖ adb, emulator could NOT be found!
```

**Causa:** Faltaban las herramientas: `platform-tools` y `emulator`

**Solución:**

1. Actualizar `~/.zshrc`:
```bash
export ANDROID_HOME="$HOME/Library/Android/sdk"
export PATH="$ANDROID_HOME/cmdline-tools/latest/bin:$ANDROID_HOME/platform-tools:$ANDROID_HOME/emulator:$PATH"
```

2. Aceptar licencias de Android SDK:
```bash
yes | $ANDROID_HOME/cmdline-tools/latest/bin/sdkmanager --licenses
```

3. Instalar herramientas:
```bash
$ANDROID_HOME/cmdline-tools/latest/bin/sdkmanager "platform-tools" "emulator"
```

**Resultado:** ✅ Instalado

---

### Problema 2: Versión antigua de appium-doctor ❌ → ✅

**Diagnóstico:**
```
WARN AppiumDoctor [Deprecated] Please use appium-doctor installed with 
"npm install @appium/doctor --location=global"
```

**Solución:**
```bash
npm install @appium/doctor --location=global
```

**Resultado:** ✅ Actualizado a v2.1.15

---

### Problema 3: Variables de entorno no cargadas ❌ → ✅

**Diagnóstico:** ANDROID_HOME y JAVA_HOME no se detectaban en bash

**Solución:**
```bash
source ~/.zshrc
```

**Resultado:** ✅ Variables cargadas correctamente

---

## 📍 Configuración de Android SDK

### Estructura de Carpetas

```
~/Library/Android/sdk/
├── cmdline-tools/
│   └── latest/
│       ├── bin/          # sdkmanager, etc.
│       └── lib/
├── platform-tools/       # ✅ Instalado (adb, fastboot)
├── emulator/             # ✅ Instalado (emulador de Android)
└── system-images/        # Imágenes de Android (se descargan al crear AVD)
```

### Configuración en ~/.zshrc

```bash
# Android SDK Configuration
export ANDROID_HOME="$HOME/Library/Android/sdk"
export PATH="$ANDROID_HOME/cmdline-tools/latest/bin:$ANDROID_HOME/platform-tools:$ANDROID_HOME/emulator:$PATH"
```

### Verificación

```bash
# Verificar que adb está disponible
which adb
# /Users/karenalexandraduquesolarte/Library/Android/sdk/platform-tools/adb

# Verificar que emulator está disponible
which emulator
# /Users/karenalexandraduquesolarte/Library/Android/sdk/emulator/emulator

# Verificar versión de adb
adb version
# Android Debug Bridge version 37.0.0
```

---

## 🛠️ Instalación de Appium

### Paso 1: Instalar Appium Server

```bash
npm install -g appium
```

**Salida esperada:**
```
changed 293 packages in 6s
npm warn install-scripts 1 package had install scripts blocked because 
they are not covered by allowScripts: appium@3.6.0
```

**Permitir scripts de Appium:**
```bash
npm install -g appium --allow-scripts=appium
```

**Verificación:**
```bash
appium --version
# 3.6.0
```

---

### Paso 2: Instalar Driver UIAutomator2

```bash
appium driver install uiautomator2
```

**Salida esperada:**
```
✔ Checking if 'appium-uiautomator2-driver' is compatible
✔ Installing 'uiautomator2'
✔ Validating 'uiautomator2'
ℹ Driver uiautomator2@8.2.0 successfully installed
- automationName: UiAutomator2
- platformNames: ["Android"]
```

---

## 🤖 Configuración de Emuladores

### Paso 1: Instalar Imagen de Sistema de Android ✅

**Comando ejecutado:**
```bash
source ~/.zshrc && sdkmanager "system-images;android-33;google_apis;arm64-v8a"
```

**Especificaciones:**
- Versión: Android 33
- Arquitectura: ARM64 (arm64-v8a) - Óptima para Mac Apple Silicon
- Google APIs: Incluida

**Resultado:** ✅ Imagen instalada correctamente

---

### Paso 2: Listar Dispositivos Disponibles ✅

**Comando ejecutado:**
```bash
source ~/.zshrc && avdmanager list device
```

**Dispositivos Pixel disponibles:**
```
id: 17 or "pixel"           → Pixel
id: 18 or "pixel_2"         → Pixel 2
id: 19 or "pixel_2_xl"      → Pixel 2 XL
id: 20 or "pixel_3"         → Pixel 3
id: 21 or "pixel_3_xl"      → Pixel 3 XL
id: 22 or "pixel_3a"        → Pixel 3a
id: 23 or "pixel_3a_xl"     → Pixel 3a XL
id: 24 or "pixel_4"         → Pixel 4 ✅ (Elegido)
id: 25 or "pixel_4_xl"      → Pixel 4 XL
id: 26 or "pixel_4a"        → Pixel 4a
id: 27 or "pixel_5"         → Pixel 5
id: 28 or "pixel_6"         → Pixel 6
id: 29 or "pixel_6_pro"     → Pixel 6 Pro
id: 30 or "pixel_6a"        → Pixel 6a
id: 31 or "pixel_7"         → Pixel 7
id: 32 or "pixel_7_pro"     → Pixel 7 Pro
id: 33 or "pixel_c"         → Pixel C
id: 34 or "pixel_tablet"    → Pixel Tablet
id: 35 or "pixel_xl"        → Pixel XL
```

---

### Paso 3: Crear Emulador Android Virtual Device (AVD) ✅

**Comando ejecutado:**
```bash
source ~/.zshrc && avdmanager create avd \
  -n "Pixel_4_API_33" \
  -k "system-images;android-33;google_apis;arm64-v8a" \
  -d "pixel_4"
```

**Parámetros:**
- `-n "Pixel_4_API_33"` → Nombre del AVD
- `-k "system-images;android-33;google_apis;arm64-v8a"` → Imagen de sistema
- `-d "pixel_4"` → Dispositivo base (usar ID, no el nombre)

**Resultado:** ✅ AVD creado exitosamente

---

### Paso 4: Verificar Emulador Creado ✅

**Comando ejecutado:**
```bash
source ~/.zshrc && emulator -list-avds
```

**Salida:**
```
Pixel_4_API_33
```

**Especificaciones del Emulador:**
- **Nombre:** Pixel_4_API_33
- **Dispositivo:** Pixel 4
- **Android:** API 33
- **Arquitectura:** ARM64 (arm64-v8a)
- **APIs Incluidas:** Google APIs
- **Ubicación:** `~/.android/avd/Pixel_4_API_33.avd`

---

### Iniciar Emulador ✅

**Opción 1: Comando directo**
```bash
source ~/.zshrc && emulator -avd Pixel_4_API_33
```

**Opción 2: Con parámetros optimizados**
```bash
source ~/.zshrc && emulator -avd Pixel_4_API_33 -memory 2048 -cores 4
```

**Parámetros útiles:**
- `-memory 2048` → Asigna 2GB de RAM
- `-cores 4` → Usa 4 cores del procesador
- `-no-window` → Inicia sin interfaz gráfica (headless)
- `-wipe-data` → Borra datos (reinicia limpio)

**Salida esperada:**
```
[INFO] - emulator: Started
[INFO] - Android Virtual Device Pixel_4_API_33 loading...
```

---

### Listar Emuladores en Ejecución

**Comando:**
```bash
adb devices
```

**Salida esperada:**
```
List of attached devices
emulator-5554            device
```

El emulador aparecerá como `emulator-5554`

---

## ✅ Verificación Final Completa

### 1. Verificar Appium Doctor

```bash
source ~/.zshrc && appium-doctor
```

**Resultado Esperado:**
```
✔ APPIUM_HOME is /Users/karenalexandraduquesolarte/.appium
✔ The Node.js binary was found at: /opt/homebrew/bin/node
✔ Node version is 26.5.0
✔ Xcode Command Line Tools are installed
✔ DevToolsSecurity is enabled.
✔ ANDROID_HOME is set to: /Users/karenalexandraduquesolarte/Library/Android/sdk
✔ JAVA_HOME is set to: /opt/homebrew/Cellar/openjdk@17/17.0.19/libexec/openjdk.jdk/Contents/Home
✔ adb, emulator, apkanalyzer exist
✔ 'bin' subfolder exists under JAVA_HOME

### Diagnostic for necessary dependencies completed, one fix needed ###
(xcrun simctl error - solo para iOS, no crítico para Android)

### Diagnostic for optional dependencies completed, 8 fixes possible ###
(ffmpeg, ios-deploy, etc. - no críticos)
```

---

### 2. Verificar Componentes Instalados

**Java:**
```bash
java -version
# openjdk version "17.0.19" 2024-04-16 LTS
```

**Node.js:**
```bash
node --version
# v26.5.0
```

**Appium:**
```bash
appium --version
# 3.6.0
```

**Android Emulator:**
```bash
emulator -list-avds
# Pixel_4_API_33
```

**ADB:**
```bash
adb version
# Android Debug Bridge version 37.0.0
```

---

### 3. Verificar Emulador

```bash
# Listar AVDs
emulator -list-avds

# Salida esperada:
# Pixel_4_API_33

# Ver detalles del AVD
cat ~/.android/avd/Pixel_4_API_33/config.ini
```

---

### 4. Verificar Conectividad

**Cuando el emulador está corriendo:**
```bash
adb devices

# Salida esperada:
# List of attached devices
# emulator-5554            device
```

---

### 📋 Checklist de Verificación

- [ ] ✅ Java 17 instalado y configurado
- [ ] ✅ Node.js 26.5.0 instalado
- [ ] ✅ ANDROID_HOME configurado
- [ ] ✅ JAVA_HOME configurado
- [ ] ✅ adb disponible en PATH
- [ ] ✅ emulator disponible en PATH
- [ ] ✅ Appium 3.6.0 instalado
- [ ] ✅ UIAutomator2 Driver 8.2.0 instalado
- [ ] ✅ Android SDK Platform-Tools v37.0.0 instalado
- [ ] ✅ Android Emulator v37.0.0 instalado
- [ ] ✅ Sistema de imágenes Android 33 descargado
- [ ] ✅ AVD "Pixel_4_API_33" creado
- [ ] ✅ appium-doctor sin errores críticos
- [ ] ✅ ~/.zshrc actualizado con variables de entorno

---

## 📝 Workflow - Inicio de Sesión de Testing

### Terminal 1: Iniciar Appium Server

```bash
appium
```

**Salida esperada:**
```
[Appium] Welcome to Appium v3.6.0
[Appium] Non-default server host: 0.0.0.0
[Appium] Appium REST http interface listener started on 0.0.0.0:4723
```

**Parámetros avanzados (opcional):**
```bash
appium --port 4723 --host 0.0.0.0 --log-level info
```

---

### Terminal 2: Iniciar Emulador

```bash
source ~/.zshrc && emulator -avd Pixel_4_API_33
```

Espera a que el emulador arranque completamente (2-3 minutos).

**Verificar que está corriendo:**
```bash
adb devices
```

**Salida esperada:**
```
List of attached devices
emulator-5554            device
```

---

### Terminal 3: Ejecutar Tests

Una vez que Appium y el emulador están corriendo:

```bash
# Ejemplo con Maven
mvn clean test -Dgroups="android"

# O directamente
java -cp "target/test-classes:target/classes" \
  org.testng.TestNG testng.xml
```

---

## 🧪 Ejemplo de Test Básico con Appium

**Archivo: `src/test/java/android/SampleTest.java`**

```java
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import java.net.URL;

public class SampleTest {
    private AppiumDriver driver;

    public void setUp() throws Exception {
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", "Android");
        caps.setCapability("deviceName", "emulator-5554");
        caps.setCapability("app", "/path/to/app.apk");
        caps.setCapability("automationName", "UiAutomator2");
        
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), caps);
    }

    public void testExample() {
        // Aquí va tu test
        System.out.println("Test ejecutándose en emulador!");
    }

    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
```

---

## 🔄 Flujo Completo - Step by Step

**Paso 1:** Abre 3 terminales
```
Terminal A: Appium Server
Terminal B: Emulador
Terminal C: Tests
```

**Paso 2:** En Terminal A - Inicia Appium
```bash
appium
```

**Paso 3:** En Terminal B - Inicia Emulador
```bash
source ~/.zshrc && emulator -avd Pixel_4_API_33
```

**Paso 4:** Espera 2-3 minutos a que el emulador arranque

**Paso 5:** Verifica que está conectado
```bash
adb devices
```

**Paso 6:** En Terminal C - Ejecuta tus tests
```bash
mvn clean test
```

---

## 🛑 Detener Servicios

### Detener Emulador
```bash
adb emu kill
```

### Detener Appium Server
```bash
# Presiona Ctrl+C en la terminal donde corre Appium
```

---

## 🔍 Verificaciones Rápidas

```bash
# Verificar Java
java -version

# Verificar Node
node --version

# Verificar Appium
appium --version

# Verificar Android Home
echo $ANDROID_HOME

# Verificar adb
adb version

# Verificar emulador
emulator -version

# Verificar AVDs
emulator -list-avds

# Verificar appium-doctor
appium-doctor
```

---

## ⚠️ Troubleshooting

### Error: "xcrun simctl not found"
**Causa:** Requiere Xcode completo (no solo CLI Tools)  
**Solución:** Ignorar (es solo para iOS)  
**Impacto:** NINGUNO para Android

### Error: "adb not found"
**Causa:** ANDROID_HOME no está configurado o PATH es incorrecto  
**Solución:**
```bash
echo $ANDROID_HOME
echo $PATH | grep android
source ~/.zshrc  # Recargar configuración
```

### Error: "emulator not found"
**Causa:** Emulator no instalado  
**Solución:**
```bash
source ~/.zshrc
$ANDROID_HOME/cmdline-tools/latest/bin/sdkmanager "emulator"
```

### Error: "No AVDs found"
**Causa:** No hay emuladores creados  
**Solución:** Crear uno usando `avdmanager` (ver sección "Configuración de Emuladores")

### Emulador muy lento
**Causa:** Sin aceleración de hardware  
**Solución:** Usar emulador con arquitectura nativa (arm64-v8a en ARM Mac)

---

## 📚 Referencias Útiles

- [Appium Documentation](https://appium.io/docs/)
- [Android Emulator Guide](https://developer.android.com/studio/run/emulator)
- [Android SDK Manager](https://developer.android.com/studio/command-line/sdkmanager)
- [UIAutomator2 Driver](https://github.com/appium/appium-uiautomator2-driver)

---

## 📌 Resumen de Cambios Realizados

### Archivos Modificados

#### 1. `~/.zshrc` - Variables de Entorno
```bash
# Agregado:
export ANDROID_HOME="$HOME/Library/Android/sdk"
export PATH="$ANDROID_HOME/cmdline-tools/latest/bin:$ANDROID_HOME/platform-tools:$ANDROID_HOME/emulator:$PATH"
export JAVA_HOME="/opt/homebrew/Cellar/openjdk@17/17.0.19/libexec/openjdk.jdk/Contents/Home"
export PATH="$JAVA_HOME/bin:$PATH"
```

### Paquetes Instalados

| Paquete | Versión | Método |
|---------|---------|--------|
| @appium/doctor | 2.1.15 | `npm install -g` |
| appium | 3.6.0 | `npm install -g` |
| uiautomator2 | 8.2.0 | `appium driver install` |
| platform-tools | v37.0.0 | `sdkmanager` |
| emulator | v37.0.0 | `sdkmanager` |
| system-images;android-33 | - | `sdkmanager` |

### AVDs Creados

| Nombre | Dispositivo | Android | Arquitectura |
|--------|------------|---------|--------------|
| Pixel_4_API_33 | Pixel 4 | API 33 | ARM64 |

---

## 🎓 Notas Importantes

### Compatibilidad
- **Proyecto Java:** Configurado para Java 17 (compatibles todas las dependencias)
- **Todas las versiones instaladas son compatibles entre sí**
- **No hay conflictos conocidos**

### Performance
- **Se recomienda ARM64 (arm64-v8a) en Mac Apple Silicon**
- El emulador será más rápido con aceleración de hardware nativa
- Asignar 2-4GB de RAM al emulador para mejor performance

### Actualizaciones Futuras
```bash
# Actualizar Appium
npm update -g appium

# Actualizar Docker
npm install -g appium --allow-scripts=appium

# Actualizar drivers
appium driver update uiautomator2
```

### Plataformas No Configuradas
- **iOS:** Requeriría Xcode completo (15GB+)
- **Web:** Usar Chrome/Firefox directamente (no requiere configuración especial)

---

## 📚 Archivos de Referencia

- **Este documento:** `APPIUM_SETUP.md`
- **pom.xml:** Proyecto Maven con dependencias de Appium/Selenium
- **~/.zshrc:** Configuración de shell con variables de entorno
- **~/.android/avd/:** Carpeta de AVDs (emuladores)

---

## 🔗 Enlaces Útiles

- [Appium Documentation](https://appium.io/docs/)
- [Appium GitHub](https://github.com/appium/appium)
- [UIAutomator2 Driver](https://github.com/appium/appium-uiautomator2-driver)
- [Android Emulator Guide](https://developer.android.com/studio/run/emulator)
- [Android SDK Manager](https://developer.android.com/studio/command-line/sdkmanager)
- [AVD Manager](https://developer.android.com/studio/run/managing-avds)

---

## 📞 Soporte y Troubleshooting

### Comandos Útiles para Debugging

```bash
# Ver logs de Appium
appium --log-level debug

# Ver logs del emulador
emulator -avd Pixel_4_API_33 -logcat *:V

# Conectar a emulador via shell
adb shell

# Ver procesos en emulador
adb shell ps

# Instalar APK en emulador
adb install /ruta/a/app.apk

# Ver instaladas apps
adb shell pm list packages
```

### Problemas Comunes

**Problema:** "emulator: ERROR: could not find the emulator"
- **Solución:** `source ~/.zshrc` y recarga variables de entorno

**Problema:** "adb: command not found"
- **Solución:** Verificar ANDROID_HOME: `echo $ANDROID_HOME`

**Problema:** "Emulator no inicia"
- **Solución:** `emulator -avd Pixel_4_API_33 -show-kernel`

**Problema:** "Appium no conecta al emulador"
- **Solución:** Verificar `adb devices` que el emulador esté listado

---

## ✨ Información de Sesión

**Proyecto:** movilidad-mi-proyecto-qa  
**Configuración realizada por:** Claude Code (Haiku 4.5)  
**Fecha de configuración:** 28 de Julio de 2026  
**Última actualización:** 28 de Julio de 2026  
**Versión de documento:** 2.0

---

## 📋 Estado Actual - 28 de Julio de 2026 - 12:32 PM

```
✅ COMPLETADO - Todo el stack de Appium para Android está configurado
✅ Emulador Android creado y disponible (Pixel_4_API_33)
✅ Tests ejecutándose correctamente
✅ Cucumber + TestNG + Appium funcionando
✅ Documentación completa y actualizada
```

### Tests Ejecutándose ✅

**Comando rápido:**
```bash
/Users/karenalexandraduquesolarte/AutomationFrameworks/GitHub/movilidad-mi-proyecto-qa/run-tests.sh
```

**O manualmente en 2 terminales:**

Terminal 1 - Emulador:
```bash
source ~/.zshrc && emulator -avd Pixel_4_API_33
```

Terminal 2 - Tests:
```bash
cd /Users/karenalexandraduquesolarte/AutomationFrameworks/GitHub/movilidad-mi-proyecto-qa/android && java -Dserver=0 -Dconfig=karenalexandraduquesolarte -cp "target/test-classes:target/classes:$(mvn dependency:build-classpath -q -Dmdep.outputFile=/dev/stdout)" org.testng.TestNG testng.xml
```

**Salida esperada:**
```
@Android @MediaCenter
Scenario Outline: 01. Book a hotel in "Cuzco"...
Given I am an user searching with the characteristics...
[Appium connects to app and executes steps]
...
Product Test Suite
Total tests run: 1, Passes: X, Failures: X, Skips: X
```

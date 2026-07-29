# Setup Android Testing with Appium

## Resumen
Este documento describe los pasos realizados para configurar el entorno de pruebas de UI en APK usando Appium en macOS.

---

## 1. Verificación de Instalaciones

### Node.js y npm
Se verificó que estén instalados:
```bash
node --version  # v26.5.0 ✓
npm --version   # 12.0.1 ✓
```

### Appium Server
Se instaló globalmente:
```bash
npm install -g appium
```

**Resultado:** Appium 3.6.0 instalado correctamente

---

## 2. Diagnóstico con Appium Doctor

Se ejecutó `appium-doctor` para verificar dependencias:

```bash
appium-doctor
```

### Estado Inicial
- ✅ Node.js binary: `/opt/homebrew/bin/node` (v26.5.0)
- ✅ Xcode Command Line Tools instaladas
- ✅ DevToolsSecurity habilitado
- ❌ ANDROID_HOME no configurado
- ❌ JAVA_HOME no configurado
- ❌ adb, android, emulator no disponibles

---

## 3. Instalación de Dependencias

### 3.1 Java
Java 17 ya estaba instalado:
```
/opt/homebrew/Cellar/openjdk@17/17.0.19/libexec/openjdk.jdk/Contents/Home
```

### 3.2 Android SDK
Se descargaron e instalaron los Android SDK Command-line Tools:

```bash
# Crear directorio para Android SDK
mkdir -p ~/Library/Android/sdk

# Descargar e instalar herramientas de línea de comandos
cd ~/Library/Android/sdk
curl -o cmdline-tools.zip "https://dl.google.com/android/repository/commandlinetools-mac-11076708_latest.zip"
unzip -q cmdline-tools.zip
```

**Ubicación:** `~/Library/Android/sdk`

---

## 4. Configuración de Variables de Entorno

Se agregaron las siguientes variables de entorno al archivo `~/.zshrc`:

```bash
# Android SDK Configuration
export ANDROID_HOME="$HOME/Library/Android/sdk"
export PATH="$ANDROID_HOME/cmdline-tools/latest/bin:$ANDROID_HOME/platform-tools:$PATH"

# Java Configuration
export JAVA_HOME="/opt/homebrew/Cellar/openjdk@17/17.0.19/libexec/openjdk.jdk/Contents/Home"
export PATH="$JAVA_HOME/bin:$PATH"
```

### Aplicar Cambios
```bash
source ~/.zshrc
```

### Verificar Configuración
```bash
echo $ANDROID_HOME
echo $JAVA_HOME
appium-doctor  # Debe mostrar menos warnings
```

---

## 5. Próximos Pasos

### 5.1 Descargar Componentes Android
Una vez que las variables de entorno estén configuradas, descarga los componentes necesarios:

```bash
# Ejemplo: API Level 35
sdkmanager "platforms;android-35"
sdkmanager "build-tools;35.0.0"
```

### 5.2 Emulador o Dispositivo Físico
Tienes dos opciones:

**Opción A: Emulador Android**
- Descarga e instala Android Studio desde https://developer.android.com/studio
- O usa línea de comandos:
  ```bash
  sdkmanager "system-images;android-35;google_apis;arm64-v8a"
  avdmanager create avd -n Pixel_6_API_35 -k "system-images;android-35;google_apis;arm64-v8a" -d pixel_6
  emulator -avd Pixel_6_API_35
  ```

**Opción B: Dispositivo Físico**
- Conecta el dispositivo por USB
- Habilita "Depuración USB" en Configuración > Opciones de Desarrollador
- Verifica con: `adb devices`

### 5.3 Preparar Pruebas UI
Una vez tengas emulador/dispositivo corriendo:

```bash
# Verificar dispositivo/emulador conectado
adb devices

# Instalar APK
adb install /ruta/a/tu/app.apk

# Iniciar Appium Server
appium
```

---

## 6. Información del Sistema

| Componente | Versión | Ubicación |
|-----------|---------|-----------|
| Node.js | 26.5.0 | `/opt/homebrew/bin/node` |
| npm | 12.0.1 | - |
| Appium | 3.6.0 | Global |
| Java | 17.0.19 | `/opt/homebrew/Cellar/openjdk@17/17.0.19/...` |
| Android SDK | Instalado | `~/Library/Android/sdk` |
| macOS | Apple Silicon | - |
| Shell | zsh | `/bin/zsh` |

---

## 7. Troubleshooting

### Variables de entorno no funcionan
- Abre una **nueva terminal** después de editar `.zshrc`
- Verifica con: `echo $ANDROID_HOME`

### adb comando no encontrado
- Asegúrate que `$ANDROID_HOME/platform-tools` está en `$PATH`
- Ejecuta: `export PATH="$ANDROID_HOME/platform-tools:$PATH"`

### Emulador no inicia
- Verifica requisitos de hardware: virtualization habilitado
- En Apple Silicon: asegúrate de usar imágenes `arm64-v8a`

### Appium no detecta dispositivo
- Ejecuta: `adb devices`
- Si no aparece, reinicia adb: `adb kill-server && adb start-server`

---

## 8. Referencias

- [Appium Documentation](https://appium.io/)
- [Android Developer Tools](https://developer.android.com/studio)
- [Appium Doctor GitHub](https://github.com/appium/appium)
- [ADB - Android Debug Bridge](https://developer.android.com/studio/command-line/adb)

---

**Última actualización:** 28 de julio, 2026

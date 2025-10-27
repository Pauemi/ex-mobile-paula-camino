
# 🧪 Appium + Serenity BDD + Cucumber — SwagLabs Android Demo

Proyecto de automatización móvil utilizando Serenity BDD con el patrón Screenplay, ejecutado con Cucumber y Appium sobre Android.

## 1. Prerrequisitos

Sistema y Herramientas

Sistema operativo: macOS Sequoia 

IDE recomendado: IntelliJ IDEA Community 

JDK: OpenJDK versión 17 

Maven: versión 3.9.1

Node.js: versión 22

Appium Server: versión 3

Driver Android: uiautomator2

Android SDK: versión 33+

Emulador o dispositivo físico con Android 16 

Configuración de entorno

export JAVA_HOME=$(/usr/libexec/java_home -v17)
export ANDROID_HOME=$HOME/Library/Android/sdk
export ANDROID_SDK_ROOT=$ANDROID_HOME
export PATH=$PATH:$ANDROID_HOME/platform-tools:$ANDROID_HOME/emulator:$ANDROID_HOME/tools:

## 2. Comandos de instalación

Instalación de dependencias del proyecto (Java):

mvn install -DskipTests

Instalación de dependencias del entorno Appium:

npm install -g appium@2
npm install -g appium-doctor
appium driver install uiautomator2
appium-doctor --android

Descarga del APK:

SwagLabs Android Demo 2.7.1
   
## 3. Instrucciones para ejecutar los tests

Levantar Appium Server:

appium --allow-insecure uiautomator2:chromedriver_autodownload   

Verificar dispositivo conectado:

adb devices

Ejecutar las pruebas automatizadas:

 mvn clean verify -DskipTests=false

Generar y abrir reporte Serenity:

open target/site/serenity/index.html

Visualizar resultados de ejecución:

Éxito: Se valida que el título Products esté visible.

Conteo: Se verifica que exista al menos un Item dentro del catálogo.

## 📊 Reporte de ejecución

El framework genera reportes automáticos en:

target/site/serenity/index.html


Incluye capturas de pantalla, logs paso a paso y métricas de ejecución.


# AppClientes Mobile Automation

## Arquitectura base (inspirada en tu referencia, adaptada a AppClientes)

```text
ngtest/
|-- build.gradle.kts
|-- gradle.properties
|-- settings.gradle.kts
|-- Jenkinsfile
|-- apps/
|   `-- appclientes-mobile.apk
|-- src/test/resources/
|   |-- config/environment.config
|   |-- data/
|   |   |-- cuentas/consulta_saldo.json
|   |   |-- transferencias/transferencia_terceros.json
|   |   |-- pagos/pago_servicio.json
|   |   `-- perfil/actualizacion_perfil.json
|   `-- features/
|       |-- login/inicio_login_appclientes.feature
|       |-- cuentas/consulta_saldo.feature
|       |-- transferencias/transferencia_terceros.feature
|       |-- pagos/pago_servicio.feature
|       `-- perfil/actualizacion_perfil.feature
`-- src/test/java/com/ngtest/
    |-- core/
    |   |-- config/{AppiumConfig,EnvironmentConfig,DriverManager}.java
    |   |-- constants/{Timeout,RolUsuario,RutaMenu}.java
    |   |-- hooks/{CucumberHooks,ScenarioContext}.java
    |   |-- utils/{WaitUtil,SwipeUtil,AlertUtil,FormatUtil,DbUtil}.java
    |   |-- base/BaseScreen.java
    |   `-- screens/
    |       |-- login/{LoginScreen,LoginActions,LoginSteps}.java
    |       |-- home/{HomeScreen,HomeActions,HomeSteps}.java
    |       |-- navegacion/{NavegacionScreen,NavegacionActions,NavegacionSteps}.java
    |       `-- alertas/
    |           |-- alertaBiometrica/{AlertaBiometricaScreen,AlertaBiometricaActions,AlertaBiometricaSteps}.java
    |           `-- alertaConfirmacion/{AlertaConfirmacionScreen,AlertaConfirmacionActions,AlertaConfirmacionSteps}.java
    |-- modules/
    |   |-- cuentas/...
    |   |-- transferencias/...
    |   |-- pagos/...
    |   `-- perfil/...
    `-- runner/TestRunner.java
```

## Flujo entre capas

```text
.feature (Gherkin)
   |
   v
*Steps.java
   |
   v
*Actions.java
   |
   v
*Screen.java
   |
   v
BaseScreen + Utils
   |
   v
DriverManager (AndroidDriver -> UiAutomator2 -> dispositivo/emulador)
```

## Dependencias objetivo

- `io.appium:java-client:9.x`
- `io.cucumber:cucumber-java:7.x`
- `io.cucumber:cucumber-junit-platform-engine:7.x`
- `io.cucumber:cucumber-picocontainer:7.x`
- `io.qameta.allure:allure-cucumber7-jvm:2.x`
- `com.microsoft.sqlserver:mssql-jdbc:12.x`
- `org.assertj:assertj-core:3.x`
- `org.slf4j:slf4j-simple:2.x`

## Como ejecutar las pruebas

### Prerrequisitos

- Appium levantado en `http://127.0.0.1:4723`
- Dispositivo conectado (`adb devices` debe listar al menos uno)
- Configuracion valida en `src/test/resources/config/environment.config`

### Con Gradle Wrapper (Windows)

Compilar sin ejecutar:

```powershell
.\gradlew.bat testClasses
```

Ejecutar toda la suite:

```powershell
.\gradlew.bat clean test
```

Ejecutar solo login:

```powershell
.\gradlew.bat clean test '-Dcucumber.filter.tags=@login and not @ignore'
```

### Con Gradle global (opcional)

```powershell
gradle clean test
```

Solo login:

```powershell
gradle clean test -Dcucumber.filter.tags="@login and not @ignore"
```

### Reportes

- `build/test-results/test/`
- `build/reports/tests/test/index.html`
- `target/cucumber-reports/cucumber.html`
# Aut_AppClientes

# StudentConnect Hub

Proyecto JavaFX con Arquitectura Limpia (Domain / Usecase / Infrastructure) listo para ejecutar.

## Requisitos

- **JDK 17** o superior instalado (`java -version` para verificar).
- **Maven** instalado (`mvn -version` para verificar). Si no lo tienes: https://maven.apache.org/download.cgi
- Conexión a internet la primera vez (Maven descargará JavaFX 21 automáticamente, no necesitas instalar el SDK de JavaFX aparte).

## Estructura

```
StudentConnectHub/
├── pom.xml
└── src/main/
    ├── java/com/universidad/studentconnect/
    │   ├── domain/Student.java
    │   ├── usecase/ManageStudentsUseCase.java
    │   └── infrastructure/
    │       ├── App.java
    │       └── controllers/StudentController.java
    └── resources/com/universidad/studentconnect/
        └── student_view.fxml
```

## Cómo ejecutarlo

### Opción 1: Terminal (recomendado, más simple)

Desde la carpeta raíz del proyecto (donde está `pom.xml`):

```bash
mvn clean javafx:run
```

Maven descargará las dependencias de JavaFX la primera vez y luego abrirá la ventana de la aplicación.

### Opción 2: Visual Studio Code

1. Abre la carpeta `StudentConnectHub` en VS Code.
2. Instala el **Extension Pack for Java** (Microsoft) si no lo tienes.
3. VS Code detectará el `pom.xml` y configurará el proyecto Maven automáticamente.
4. Abre una terminal integrada (`` Ctrl+` ``) y ejecuta `mvn clean javafx:run`.

> No necesitas ejecutar `App.java` directamente con el botón "Run" de VS Code, porque JavaFX requiere módulos especiales que el plugin de Maven ya configura por ti. Usa siempre `mvn javafx:run`.

## Qué hace la aplicación

- Formulario a la izquierda para capturar Nombre, Dirección, Teléfono y Correo.
- Botón **Registrar Estudiante** que valida que ningún campo esté vacío.
- Panel derecho con un `TextArea` de solo lectura que muestra la lista acumulada de estudiantes registrados en memoria (no persiste en base de datos, es una simulación de la fase inicial de un CRUD).

## Si quieres editar la interfaz visualmente

Puedes abrir `src/main/resources/com/universidad/studentconnect/student_view.fxml` con **Scene Builder** para modificar el diseño arrastrando y soltando componentes.

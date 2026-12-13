# BiblioAula2

App Android para gestionar la biblioteca del instituto.

Proyecto de la asignatura **Programación Multimedia y Dispositivos Móviles** (2º DAM).
Es el proyecto que iremos haciendo durante todo el curso. En cada entrega se añaden pantallas nuevas.

## La propuesta

BiblioAula2 es una app para la **biblioteca de un instituto**. La idea es que todo el mundo pueda consultar los libros desde el móvil:

- Los **alumnos** buscan libros, ven si están disponibles, los reservan y miran cuándo tienen que devolverlos.
- Los **profesores** hacen lo mismo que los alumnos y además pueden recomendar libros para sus asignaturas.
- El **bibliotecario** da de alta los libros, registra los préstamos y las devoluciones y gestiona los usuarios.

## Tipos de usuario

| Rol | Qué puede hacer |
|---|---|
| **Alumno** | Ver el catálogo, reservar libros y ver sus préstamos y fechas de devolución. |
| **Profesor** | Lo mismo que el alumno y recomendar libros para su asignatura. |
| **Bibliotecario** | Añadir, editar y borrar libros, registrar préstamos y devoluciones y gestionar usuarios. |

## Pantallas

| Pantalla | Qué hace | Quién la ve | Estado |
|---|---|---|---|
| Login | Entrar con correo y contraseña | Todos | ✅ Hecha |
| Registro | Crear una cuenta eligiendo el tipo de usuario | Todos | ✅ Hecha |
| Inicio | Novedades y libros recomendados | Todos | ⏳ Pendiente |
| Catálogo | Lista de libros con portada, autor y disponibilidad | Todos | ⏳ Pendiente |
| Detalle del libro | Sinopsis, ejemplares libres y botón de reservar | Todos | ⏳ Pendiente |
| Mis préstamos | Libros prestados y fecha de devolución | Alumno y profesor | ⏳ Pendiente |
| Gestión de libros | Añadir, editar y borrar libros | Bibliotecario | ⏳ Pendiente |
| Préstamos | Registrar préstamos y devoluciones | Bibliotecario | ⏳ Pendiente |
| Gestión de usuarios | Cambiar el rol o dar de baja usuarios | Bibliotecario | ⏳ Pendiente |
| Perfil | Ver mis datos y cerrar sesión | Todos | ⏳ Pendiente |

## Datos que maneja la app

- **Usuario:** nombre, correo, contraseña, tipo de usuario
- **Libro:** id, título, autor, categoría, ISBN, ejemplares, portada
- **Préstamo:** id, usuario, libro, fecha de préstamo, fecha de devolución, estado

## Lo que hay en esta entrega

- **Logo:** un libro abierto con un marcapáginas naranja sobre fondo verde. Sale en las pantallas y es el icono de la app.
- **Login** (`Login.kt`): correo y contraseña, un `Checkbox` para ver la contraseña y mensajes si falta algo o los datos no son correctos. Es la pantalla que se abre al empezar.
- **Registro** (`Register.kt`): nombre, correo, contraseña y repetir contraseña, y el tipo de usuario con `RadioButton`. Comprueba que:
  - no haya campos vacíos
  - el correo tenga `@`
  - la contraseña tenga al menos 6 caracteres
  - las dos contraseñas sean iguales
- Cada pantalla es una **Activity** distinta.

> De momento los usuarios no se guardan: el registro solo comprueba los datos y enseña un mensaje.

### Usuario de prueba

| Correo | Contraseña | Rol |
|---|---|---|
| `admin@biblioaula2.com` | `admin123` | Bibliotecario |

## Tecnologías

- **Kotlin**
- **Jetpack Compose** con Material 3
- Android Studio y Gradle (Kotlin DSL)

## Estructura

```
app/src/main/
├── java/org/ies/biblioaula/
│   ├── Login.kt          → pantalla de login
│   ├── Register.kt       → pantalla de registro
│   ├── MainActivity.kt
│   └── ui/theme/         → colores, tema y letra
├── res/drawable/
│   └── logo_biblioaula.xml → el logo
└── AndroidManifest.xml   → las Activities (Login es la que se abre al empezar)
```

## Cómo ejecutarla

1. Clonar el repositorio:
   ```bash
   git clone https://github.com/Izaskun06/BiblioAula2.git
   ```
2. Abrir la carpeta con **Android Studio**.
3. Esperar a que termine el *Gradle Sync*.
4. Darle a **Run ▶️** con un emulador o un móvil conectado.

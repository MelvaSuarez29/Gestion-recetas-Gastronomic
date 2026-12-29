<div align="center">
  <h1 style="border-bottom: none; margin-bottom: 0;">Escuela Politécnica Nacional - EPN</h1>
  <h2 style="border-bottom: none; margin-top: 0; margin-bottom: 0;">Escuela de Formación de Tecnólogos - ESFOT</h2>
  <h3 style="margin-top: 10px;">Recetario de cocina — Práctica Tipo B</h3>
  <h3 style="margin-top: 10px;">Aplicación JavaFX + MySQL con login y CRUD</h3>
</div>

> **Estudiante:** Melva Patricia Suarez C.  
> **Asignatura:** Programación Orientada a Objetos  
> **Lenguaje:** Java (JDK 21 · probado en JDK 21)  
> **Tecnologías:** Java · JavaFX 21.0.6 · JDBC · MySQL 8.0.16+ · Maven · IntelliJ IDEA

> La aplicación es de escritorio con interfaz gráfica **JavaFX** (FXML + controladores).   
> El acceso a datos se realiza por **JDBC** con `PreparedStatement` sobre MySQL.

---

## Tabla de contenido

1. [Descripción](#descripción)
2. [Objetivos de la práctica](#objetivos-de-la-práctica)
3. [Tecnologías y versiones](#tecnologías-y-versiones)
4. [Requisitos previos](#requisitos-previos)
5. [Estructura del proyecto](#estructura-del-proyecto)
6. [Base de datos](#base-de-datos)
7. [Configuración y ejecución](#configuración-y-ejecución)
8. [Funcionalidades implementadas](#funcionalidades-implementadas)
9. [Flujo de uso](#flujo-de-uso)
10. [Reglas de validación](#reglas-de-validación)
11. [Manejo de excepciones](#manejo-de-excepciones)
12. [Pruebas sugeridas](#pruebas-sugeridas)
14. [Notas de seguridad](#notas-de-seguridad)


## Descripción

Sistema de escritorio para gestionar las recetas de un club gastronómico. El
usuario inicia sesión con credenciales almacenadas en la tabla `usuarios`
(contraseña cifrada con `SHA2(?, 256)` desde MySQL) y, una vez autenticado,
accede a la pantalla principal donde puede:

- Listar todas las recetas en un `TableView`.
- Seleccionar una fila y cargar sus datos al formulario.
- Insertar nuevas recetas con validación de reglas de negocio.
- Actualizar el registro seleccionado.
- Eliminar un registro con confirmación previa.
- Recargar la tabla desde la base de datos.
- Cerrar sesión y volver al login.

El proyecto es de carácter **didáctico** (práctica guiada individual de 90
minutos). La autenticación con SHA2 sin sal y la conexión directa JDBC son
simplificaciones de laboratorio y **no son aptas para producción**.


## Objetivos de la práctica

- Aplicar **POO** en Java: modelo, DAO, controladores y excepciones personalizadas.
- Consumir MySQL desde Java con **JDBC** y `PreparedStatement`.
- Construir una interfaz **JavaFX** cargada desde **FXML**.
- Validar datos con **excepciones checked** (`PorcionesInvalidasException`) y
  **unchecked** (`IllegalArgumentException`).
- Manejar errores de conexión y de SQL sin cerrar la aplicación.

## Tecnologías y versiones

| Componente | Versión |
|---|---|
| JDK | 21 |
| JavaFX | 21.0.6 (`javafx-controls`, `javafx-fxml`) |
| MySQL Connector/J | 26.10.0 |
| MySQL Server | 8.0.16 o superior |
| Maven | 3.9+ |
| IDE | IntelliJ IDEA (recomendado) |

El `pom.xml` ya incluye las dependencias. **No agregues otro JAR JDBC.**

---

## Requisitos previos

- JDK 21 instalado y configurado en IntelliJ IDEA.
- MySQL 8.0.16+ en ejecución local (o remoto accesible).
- Maven disponible (IntelliJ lo gestiona; opcionalmente por terminal).
- Haber ejecutado el script `Tipo_B_Recetas.sql` **una sola vez** en un
  esquema donde aún no existan las tablas `usuarios` y `recetas`.

---

## Estructura del proyecto
- Visualizar la estructura del proyecto cmd
```bash
npx tree-node-cli -I "node_modules|.git|.idea"
```

```text
recetas
├── README.md
├── pom.xml
├── sql
│   └── Tipo_B_Recetas.sql
└── src
    └── main
        ├── java
        │   ├── ec
        │   │   └── edu
        │   │       └── epn
        │   │           └── recetas
        │   │               ├── HelloApplication.java
        │   │               ├── Launcher.java
        │   │               ├── conexiones
        │   │               │   └── Conexion.java
        │   │               ├── controladores
        │   │               │   ├── LoginController.java
        │   │               │   └── RecetasController.java
        │   │               ├── dao
        │   │               │   ├── RecetaDAO.java
        │   │               │   └── UsuarioDAO.java
        │   │               ├── excepciones
        │   │               │   └── PorcionesInvalidasException.java
        │   │               └── modelos
        │   │                   └── Receta.java
        │   └── module-info.java
        └── resources
            └── ec
                └── edu
                    └── epn
                        └── recetas
                            ├── login-view.fxml
                            └── recetas-view.fxml
```

### Responsabilidad de cada capa

| Capa | Clase(s) | Responsabilidad |
|---|---|---|
| Modelo | `Receta` | Representar una fila de la tabla `recetas`. |
| DAO | `UsuarioDAO`, `RecetaDAO` | Ejecutar SQL con `PreparedStatement`. |
| Conexión | `Conexion` | Abrir `Connection` usando variables de entorno. |
| Controlador | `LoginController`, `RecetasController` | Conectar la vista FXML con los DAO. |
| Excepción | `PorcionesInvalidasException` | Señalar porciones fuera del rango 1–20. |
| Aplicación | `HelloApplication`, `Launcher` | Cargar FXML y cambiar de escena. |

---

## Base de datos

### Script

Ejecuta `Tipo_B_Recetas.sql` una sola vez. Crea:

- Base `repaso_recetas` (UTF-8 `utf8mb4`).
- Tabla `usuarios (id, usuario, password)`.
- Tabla `recetas (id, nombre, ingrediente, porciones, dificultad)`.
- Restricciones `CHECK`:
    - `porciones BETWEEN 1 AND 20`
    - `dificultad IN ('Básica', 'Media', 'Avanzada')`
- Dos usuarios de demostración y cinco recetas iniciales.

### Verificación

```sql
USE repaso_recetas;
SELECT id, usuario FROM usuarios;        -- 2 filas
SELECT * FROM recetas ORDER BY id;       -- 5 filas
```

### Credenciales de demostración

| Usuario | Contraseña |
|---|---|
| `cocina` | `cocina123` |
| `recetas` | `recetas123` |

> Las contraseñas se guardan como `SHA2(clave, 256)`. Son cuentas ficticias
> para práctica local.

---

## Configuración y ejecución

### 1. Abrir el proyecto

- Descomprime o clona el repositorio.
- En IntelliJ IDEA: **File → Open** y selecciona la carpeta que contiene `pom.xml`.
- **File → Project Structure → Project SDK:** JDK 21.
- **Maven → Reload All Maven Projects**.

### 2. Variables de entorno

En **Run → Edit Configurations → Launcher → Environment variables**:

| Variable | Valor | Obligatoria |
|---|---|---|
| `MYSQL_USER` | Usuario de MySQL (por ejemplo `root`) | Sí |
| `MYSQL_PASSWORD` | Contraseña de MySQL (vacío si no tiene) | Sí |
| `MYSQL_URL` | `jdbc:mysql://localhost:3306/repaso_recetas` | Opcional |

`Conexion.java` usa `MYSQL_URL` si existe; si no, toma el valor por defecto
`jdbc:mysql://localhost:3306/repaso_recetas`. Si `MYSQL_USER` no está definido
se lanza `SQLException` con el mensaje “Configure MYSQL_USER en el entorno.”.

### 3. Ejecutar

- **Opción A (IntelliJ):** clic derecho en `Launcher.java` → **Run 'Launcher.main()'**.
- **Opción B (terminal, con variables ya exportadas):**

```bash
mvn clean javafx:run
```

> No ejecutes `HelloApplication.main` directamente: en JavaFX con módulos
> puede fallar con “JavaFX runtime components are missing”. Usa siempre
> `Launcher`.

### 4. Configuración de `module-info.java`

```java
module ec.edu.esfot.recetas {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    exports ec.edu.esfot.recetas;
    opens ec.edu.esfot.recetas.controladores to javafx.fxml;
    opens ec.edu.esfot.recetas.modelos to javafx.base;
}
```

---

## Funcionalidades implementadas

### Login

- Validación de campos vacíos en `LoginController.ingresar`.
- Autenticación en `UsuarioDAO.autenticar` con:

```sql
SELECT id FROM usuarios WHERE usuario = ? AND password = SHA2(?, 256)
```

- Navegación a la pantalla principal si la autenticación es correcta.
- Mensaje “Credenciales incorrectas.” si falla.
- Limpieza del campo contraseña en el bloque `finally`.
- Manejo de `SQLException` e `IOException` sin cerrar la aplicación.

### Gestión de recetas

- `RecetaDAO.listar` — consulta todas las recetas ordenadas por `id`.
- `RecetaDAO.insertar` — inserta una nueva receta y devuelve filas afectadas.
- `RecetaDAO.actualizar` — actualiza el registro por `id`.
- `RecetaDAO.eliminar` — elimina por `id`.
- `RecetasController.initialize` — configura columnas con `PropertyValueFactory`,
  carga el `ComboBox` de dificultad, registra el listener de selección y
  recarga la tabla.
- `RecetasController.refrescar` — vuelve a leer del DAO, limpia el formulario y
  muestra el conteo de registros.
- Confirmación con `Alert` antes de eliminar.
- Mensajes de error específicos para `NumberFormatException`,
  `PorcionesInvalidasException`, `IllegalArgumentException` y `SQLException`.

---

## Flujo de uso

1. Se abre la ventana **“Recetario - Acceso”**.
2. Ingresar `cocina / cocina123`.
3. Se muestra la ventana **“Recetario de cocina”** con las 5 recetas iniciales.
4. Seleccionar una fila → los campos se copian al formulario.
5. Editar y pulsar **Modificar** para actualizar.
6. Llenar el formulario y pulsar **Agregar** para insertar.
7. Seleccionar una fila y pulsar **Eliminar** → confirmar.
8. **Limpiar** vacía el formulario; **Recargar** relee la base.
9. **Cerrar sesión** vuelve al login.

---

## Reglas de validación

| Regla | Excepción | Origen |
|---|---|---|
| Porciones entre 1 y 20 | `PorcionesInvalidasException` | `RecetaDAO.validar` |
| Nombre e ingrediente no vacíos | `IllegalArgumentException` | `RecetaDAO.validar` |
| Nombre ≤ 80 caracteres | `IllegalArgumentException` | `RecetaDAO.validar` |
| Ingrediente ≤ 100 caracteres | `IllegalArgumentException` | `RecetaDAO.validar` |
| Dificultad ∈ {Básica, Media, Avanzada} | `IllegalArgumentException` | `RecetaDAO.validar` |
| Porciones numéricas | `NumberFormatException` | `Integer.parseInt` en `leerFormulario` |

`PorcionesInvalidasException` es **checked** (`extends Exception`): el método
`validar` la declara con `throws` y el controlador la captura.

---

## Manejo de excepciones

| Situación | Excepción | Dónde se captura | Mensaje mostrado |
|---|---|---|---|
| Credenciales incorrectas | — | `LoginController.ingresar` | “Credenciales incorrectas.” |
| Campos vacíos en login | — | `LoginController.ingresar` | “Ingrese usuario y contraseña.” |
| Error de conexión / SQL en login | `SQLException` | `LoginController.ingresar` | “Error de conexión o consulta.” |
| No se puede abrir FXML | `IOException` | `LoginController.ingresar` | “No se pudo abrir la pantalla.” |
| Porciones no numéricas | `NumberFormatException` | `RecetasController.insertar/actualizar` | “Porciones debe ser un entero.” |
| Porciones fuera de 1–20 | `PorcionesInvalidasException` | `RecetasController.insertar/actualizar` | Mensaje de rango |
| Textos inválidos | `IllegalArgumentException` | `RecetasController.insertar/actualizar` | Mensaje de textos |
| Error SQL en CRUD | `SQLException` | `RecetasController.*` | “No se pudo insertar/actualizar/eliminar.” |
| Modificar/eliminar sin selección | — | `RecetasController.*` | “Seleccione un registro…” |

Los errores se muestran en `lblMensaje` y el `stackTrace` se imprime en consola
para depuración.

---

## Pruebas sugeridas

| # | Prueba | Resultado esperado |
|---|---|---|
| 1 | Login con `cocina / cocina123` | Abre pantalla principal con 5 filas |
| 2 | Login con clave errónea | Permanece en login, mensaje “Credenciales incorrectas.” |
| 3 | Login con campos vacíos | Mensaje “Ingrese usuario y contraseña.” |
| 4 | Porciones = `abc` | “Porciones debe ser un entero.” |
| 5 | Porciones = `0` o `21` | Mensaje de rango (1–20) |
| 6 | Nombre vacío | Mensaje de textos |
| 7 | Dificultad no seleccionada | Mensaje “Seleccione una opción válida.” |
| 8 | Modificar sin selección | “Seleccione un registro para modificar.” |
| 9 | Eliminar sin selección | “Seleccione un registro para eliminar.” |
| 10 | Cancelar confirmación de eliminar | No elimina, conteo no cambia |
| 11 | Confirmar eliminar | Elimina, conteo baja en 1 |
| 12 | Recargar tras insertar | El nuevo registro persiste |
| 13 | Cerrar sesión y volver a entrar | Los cambios siguen ahí |
| 14 | `MYSQL_PASSWORD` incorrecta | “Error de conexión o consulta.” / “No se pudo…” |

## Notas de seguridad

- **SHA2 sin sal** es una simplificación didáctica. En producción usa un
  algoritmo con sal y costo (BCrypt, Argon2 o PBKDF2) y nunca SHA2 directo.
- **No publiques credenciales reales** en el repositorio. Las variables de
  entorno (`MYSQL_USER`, `MYSQL_PASSWORD`) se configuran localmente.
- La conexión es directa a MySQL con `DriverManager`. En producción se
  recomienda un pool (`HikariCP`) y un usuario con privilegios mínimos.
- Los datos de demostración (`cocina/cocina123`, `recetas/recetas123`) son
  públicos y solo para práctica local.
- El script `Tipo_B_Recetas.sql` no elimina bases ni tablas existentes; si lo
  ejecutas dos veces, los `INSERT` fallarán por claves duplicadas.
---
> ***Autor:*** *Melva P Suarez C.*  
> El siguiente repositorio se lo realizó con fines académicos.
> Repositorio: [Recetario Cocina](https://github.com/MelvaSuarez29/Gestion-recetas-Gastronomic.git)

<div align="center">
  <sub>Práctica guiada individual · Tipo B · Recetario de cocina · JavaFX 21 + MySQL 8</sub>
</div>
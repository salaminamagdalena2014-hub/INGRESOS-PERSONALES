# EoApp - Aplicación de Gastos Personales
**Evidencia GA7-220501096-AA2-EV01 | Codificación de módulos del software**

---

## Descripción
EoApp es una aplicación de consola desarrollada en Java que permite gestionar
gastos personales. Se conecta a una base de datos MySQL mediante JDBC e
implementa operaciones completas de inserción, consulta, actualización y eliminación.

---

## Estructura del Proyecto

```
EoApp/
├── sql/
│   └── eoapp_database.sql          ← Script de creación de BD y datos de prueba
├── lib/
│   └── mysql-connector-j-8.x.x.jar ← Driver JDBC de MySQL (descargar aparte)
└── src/
    └── com/
        └── eoapp/
            ├── Main.java                        ← Punto de entrada
            ├── conexion/
            │   └── ConexionBaseDatos.java        ← Gestión JDBC (Singleton)
            ├── modelo/
            │   ├── Categoria.java
            │   ├── Usuario.java
            │   └── Gasto.java
            ├── dao/
            │   ├── CategoriaDAO.java             ← CRUD Categoría
            │   ├── UsuarioDAO.java               ← CRUD Usuario
            │   └── GastoDAO.java                 ← CRUD Gasto
            ├── menu/
            │   └── MenuPrincipal.java            ← Navegación en consola
            └── util/
                └── ConsolaUtil.java              ← Formateo de salida
```

---

## Estándares de Codificación Aplicados

| Elemento       | Convención         | Ejemplo                      |
|----------------|--------------------|------------------------------|
| Clases         | PascalCase         | `GastoDAO`, `MenuPrincipal`  |
| Métodos        | camelCase          | `insertarGasto()`, `leerFecha()` |
| Variables      | camelCase          | `idCategoria`, `listaGastos` |
| Constantes     | UPPER_SNAKE_CASE   | `URL_JDBC`, `LINEA_DOBLE`    |
| Paquetes       | minúsculas         | `com.eoapp.dao`              |

---

## Requisitos

- Java JDK 17 o superior
- MySQL 8.x
- Driver JDBC: `mysql-connector-j-8.x.x.jar` (descargar de https://dev.mysql.com/downloads/connector/j/)

---

## Configuración y Ejecución

### 1. Crear la base de datos
```sql
-- Ejecutar en MySQL Workbench o desde consola:
source /ruta/al/proyecto/sql/eoapp_database.sql
```

### 2. Ajustar credenciales
Editar `src/com/eoapp/conexion/ConexionBaseDatos.java`:
```java
private static final String USUARIO_BD    = "root";      // tu usuario MySQL
private static final String CONTRASENA_BD = "root";      // tu contraseña MySQL
```

### 3. Compilar
```bash
javac -cp lib/mysql-connector-j-8.x.x.jar -d out \
  src/com/eoapp/*.java \
  src/com/eoapp/conexion/*.java \
  src/com/eoapp/modelo/*.java \
  src/com/eoapp/dao/*.java \
  src/com/eoapp/menu/*.java \
  src/com/eoapp/util/*.java
```

### 4. Ejecutar
```bash
java -cp out:lib/mysql-connector-j-8.x.x.jar com.eoapp.Main
```

---

## Funcionalidades CRUD

| Módulo      | Insertar | Consultar | Actualizar | Eliminar |
|-------------|----------|-----------|------------|----------|
| Gastos      | ✔        | ✔         | ✔          | ✔        |
| Categorías  | ✔        | ✔         | ✔          | ✔        |
| Usuarios    | ✔        | ✔         | ✔          | ✔        |

### Funciones adicionales:
- Autenticación de usuario con correo y contraseña
- Total de gastos del mes en curso
- Consulta de gastos por categoría

---

## Repositorio Git
[Enlace del repositorio GitHub aquí]

### Comandos Git usados:
```bash
git init
git add .
git commit -m "feat: codificación inicial módulo EoApp - GA7-220501096-AA2-EV01"
git remote add origin https://github.com/USUARIO/EoApp.git
git push -u origin main
```

---

## Datos de prueba incluidos
- **Usuario:** juan.perez@correo.com | Contraseña: **1234**
- **6 categorías** predefinidas
- **5 gastos** de ejemplo

---

*Evidencia: GA7-220501096-AA2-EV01 | SENA - Análisis y Desarrollo de Software*

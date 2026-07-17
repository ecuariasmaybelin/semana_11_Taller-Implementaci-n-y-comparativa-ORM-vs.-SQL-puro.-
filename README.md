# Taller: Implementacion y Comparativa ORM vs SQL Puro

Proyecto que implementa el mismo CRUD dos veces:
1. **JDBC puro** con `PreparedStatement`
2. **Spring Data JPA** con Hibernate

Ambas implementaciones trabajan sobre la misma tabla `productos` en PostgreSQL.

## Tecnologias

- Java 21
- Maven
- PostgreSQL 16
- Spring Boot 3.4.1
- Hibernate
- Bootstrap 5.3.2

## Requisitos

- Java 21
- Maven 3.9+
- PostgreSQL 16+

## Configuracion

1. Crear la base de datos en PostgreSQL:

```sql
CREATE DATABASE taller_orm;
```

2. Actualizar la contrasena de PostgreSQL en:
   - `src/main/java/com/taller/jdbc/ConexionBD.java`
   - `src/main/resources/application.properties`

## Ejecucion

### Spring Boot (interfaz web)

```bash
mvn spring-boot:run
```

Abrir en el navegador: http://localhost:8080

### JDBC (consola)

```powershell
mvn compile exec:java "-Dexec.mainClass=com.taller.jdbc.Main"
```

## Estructura del Proyecto

```
src/main/java/com/taller/
├── jdbc/
│   ├── ConexionBD.java
│   ├── Producto.java
│   ├── ProductoDAO.java
│   ├── Main.java
│   └── EjemploSQLInjection.java
├── spring/
│   ├── entity/Producto.java
│   ├── repository/ProductoRepository.java
│   ├── service/ProductoService.java
│   └── controller/ProductoController.java
└── TallerApplication.java

src/main/resources/
├── application.properties
├── schema.sql
├── data.sql
└── templates/
    ├── index.html
    └── crear.html
```

## Operaciones Implementadas

1. **Listar** - Muestra todos los productos con medicion de tiempo
2. **Crear** - Formulario para agregar productos
3. **Eliminar** - Boton con confirmacion

## Medicion de Tiempo

Ambas implementaciones miden el tiempo de la operacion LISTAR con `System.nanoTime()`. Los resultados se imprimen en consola.

## Seguridad

El archivo `EjemploSQLInjection.java` contiene un ejemplo educativo sobre SQL Injection y como prevenirlo con `PreparedStatement`.

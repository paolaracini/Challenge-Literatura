# LiterAlura

Proyecto Java con Spring Boot para consultar libros desde la API de Gutendex, almacenarlos en base de datos y consultarlos desde un menú por consola.

## Funcionalidades

- Buscar libro por título en la API de Gutendex.
- Guardar libro y autor en base de datos evitando duplicados por `apiId`.
- Listar libros registrados.
- Listar autores registrados.
- Listar autores vivos en un año determinado.
- Listar libros por idioma.

## Tecnologías

- Java 17
- Spring Boot
- Spring Data JPA
- PostgreSQL
- H2 (perfil opcional para pruebas rápidas)
- Maven
- Gutendex API

## Estructura del proyecto

```text
literalura
├── pom.xml
├── README.md
├── .gitignore
└── src
    └── main
        ├── java
        │   └── com/pao/literalura
        │       ├── LiteraluraApplication.java
        │       ├── client
        │       ├── dto
        │       ├── model
        │       ├── principal
        │       ├── repository
        │       └── service
        └── resources
            ├── application.properties
            └── application-h2.properties
```

## Requisitos

- JDK 17 o superior
- Maven 3.9+
- PostgreSQL (opcional si deseas usar H2)

## Configuración con PostgreSQL

Crea la base de datos:

```sql
CREATE DATABASE literalura;
```

Ajusta credenciales en `src/main/resources/application.properties` si hace falta:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/literalura
spring.datasource.username=postgres
spring.datasource.password=postgres
```

## Ejecutar con PostgreSQL

```bash
mvn spring-boot:run
```

## Ejecutar con H2

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=h2
```

## Ejemplo de menú

```text
***** LITERALURA *****
1 - Buscar libro por título
2 - Listar libros registrados
3 - Listar autores registrados
4 - Listar autores vivos en un determinado año
5 - Listar libros por idioma
0 - Salir
```

## GitHub

Para subirlo a tu repositorio:

```bash
git init
git add .
git commit -m "Primer commit - LiterAlura"
git branch -M main
git remote add origin TU_URL_DEL_REPOSITORIO
git push -u origin main
```

## Nota

Este proyecto está preparado para el challenge tipo LiterAlura con persistencia local y consumo real de API. Si quieres ampliarlo, lo natural sería agregar estadísticas, top de idiomas y búsqueda de autores por nombre.

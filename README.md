# Literalura Backend

Catálogo de libros interactivo desarrollado con Spring Boot. Consume la API pública [Gutendex](https://gutendex.com/) para buscar y persistir libros y autores en una base de datos PostgreSQL. La aplicación corre en la consola (CLI).

> **Nota:** El frontend (`literalura-frontend`) aún se encuentra en desarrollo.

---

## Demo

![Demo consola](../assets/demo-backend-consola.gif)

---

## Tecnologías

- Java 17
- Spring Boot 4.0.3
- Spring Data JPA / Hibernate
- PostgreSQL
- Jackson (JSON)
- Lombok
- Maven

---

## Funcionalidades

El menú interactivo ofrece las siguientes opciones:

| Opción | Descripción |
|--------|-------------|
| 1 | Buscar libro por título (consulta Gutendex y guarda en BD) |
| 2 | Listar todos los libros registrados |
| 3 | Listar todos los autores registrados |
| 4 | Listar autores vivos en un año determinado |
| 5 | Listar libros por idioma (es, en, fr, pt) |
| 6 | Top 5 libros más descargados |
| 0 | Salir |

---

## Estructura del proyecto

```
src/main/java/com/fernandez/literalura_backend/
├── LiteraluraBackendApplication.java   # Entry point (CommandLineRunner)
├── config/
│   └── CorsConfiguration.java          # Configuración CORS
├── model/
│   ├── Author.java                     # Entidad autor
│   ├── AuthorData.java                 # DTO autor (API)
│   ├── Book.java                       # Entidad libro
│   ├── BookData.java                   # DTO libro (API)
│   ├── Language.java                   # Enum de idiomas
│   └── Results.java                    # DTO respuesta Gutendex
├── repository/
│   ├── AuthorRepository.java           # Repositorio JPA autores
│   └── BookRepository.java             # Repositorio JPA libros
├── service/
│   ├── ApiConsumer.java                # Cliente HTTP
│   ├── DataConverter.java              # Deserialización JSON
│   └── IDataConverter.java             # Interfaz del converter
└── view/
    └── Menu.java                       # Menú interactivo CLI
```

---

## Configuración

Las credenciales de la base de datos se inyectan mediante variables de entorno:

| Variable     | Descripción              |
|--------------|--------------------------|
| `DB_HOST`    | Host de PostgreSQL        |
| `DB_NAME`    | Nombre de la base de datos |
| `DB_USER`    | Usuario de PostgreSQL     |
| `DB_PASSWORD`| Contraseña de PostgreSQL  |

**Ejemplo** (Linux/macOS):
```bash
export DB_HOST=localhost
export DB_NAME=literalura
export DB_USER=postgres
export DB_PASSWORD=secret
```

**Ejemplo** (Windows PowerShell):
```powershell
$env:DB_HOST="localhost"
$env:DB_NAME="literalura"
$env:DB_USER="postgres"
$env:DB_PASSWORD="secret"
```

---

## Cómo ejecutar

```bash
# Clonar el repositorio y entrar a la carpeta
cd literalura-backend

# Compilar y ejecutar con Maven
./mvnw spring-boot:run
```

O bien desde tu IDE favorito ejecutando `LiteraluraBackendApplication.java`.

---

## Autor

Desarrollado por **Fernandez Reyes** como parte del challenge LiterAlura - Alura ONE.

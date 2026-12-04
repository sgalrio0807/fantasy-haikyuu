# fantasy-haikyuu

Aplicación web de tipo Fantasy Sports ambientada en el universo del anime Haikyuu!!

## Stack tecnológico

- **Backend:** Java 21 + Spring Boot (Spring Web, Spring Data JPA)
- **Base de datos:** MySQL 8.0
- **Documentación API:** `docs/api.md`

## Puesta en marcha del Backend

1. **Base de datos:** Ejecutar en MySQL 8.0 los scripts `database/schema.sql` y `database/datos_prueba.sql` para crear la base de datos `fantasy_haikyuu` y cargar los datos iniciales.
2. **Variables de entorno:** Copiar `.env.example` a `.env` en la raíz del proyecto y rellenar las credenciales locales (`DB_USER` y `DB_PASSWORD`).
3. **Arranque del servidor:** Abrir el proyecto en VS Code o IntelliJ IDEA, cargar las dependencias Maven y ejecutar `BackendApplication.java`. La API quedará disponible en `http://localhost:8080/api/equipos`.

## Equipo
- Sergio Galán
- Juan Manuel Domínguez (https://github.com/Juanma200343)
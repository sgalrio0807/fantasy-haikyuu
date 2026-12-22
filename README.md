### 3. `README.md`
```markdown
# fantasy-haikyuu

Aplicación web de tipo Fantasy Sports ambientada en el universo del anime Haikyuu!!

## Stack tecnológico

- **Backend:** Java 21 + Spring Boot (Spring Web, Spring Data JPA, Spring Security + JWT)
- **Base de datos:** MySQL 8.0
- **Frontend:** HTML, CSS (Bootstrap + `custom.css`) y JavaScript (`fetch`)
- **Documentación API:** `docs/api.md`
- **Plan de despliegue:** `docs/despliegue.md`

## Variables de entorno

Copiar `.env.example` a `.env` en la raíz del proyecto y rellenar:
- `SERVER_PORT` (por defecto `8080`)
- `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USER`, `DB_PASSWORD`
- `JWT_SECRET` (clave secreta larga y aleatoria para firmar los tokens JWT)
- `FRONTEND_URL` (por defecto `http://127.0.0.1:5500`)

## Usuarios de prueba

Tras ejecutar `database/schema.sql` y `database/datos_prueba.sql`:
- **Usuario normal:** `usuario@haikyuu.es` / `Prueba1234` (rol: `USER`)
- **Administrador:** `admin@haikyuu.es` / `Prueba1234` (rol: `ADMIN`)

## Puesta en marcha

1. **Base de datos:** Ejecutar en MySQL 8.0 los scripts `database/schema.sql` y `database/datos_prueba.sql` para crear la base de datos `fantasy_haikyuu` y cargar los datos iniciales.
2. **Backend:** Abrir la carpeta `backend/` en VS Code o IntelliJ IDEA, cargar las dependencias Maven y ejecutar `BackendApplication.java`. La API quedará disponible en `http://localhost:8080/api`.
3. **Frontend:** Abrir `frontend/login.html` con *Live Server* en VS Code (`http://127.0.0.1:5500`).

## Equipo
- Sergio Galán
- Juan Manuel Domínguez (https://github.com/Juanma200343)

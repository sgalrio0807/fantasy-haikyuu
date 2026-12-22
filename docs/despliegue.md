# Plan de despliegue - Fantasy Haikyuu

## 1. Dónde irá cada parte
- **Backend (API REST):** Render (Web Service) o Railway ejecutando Java 21 + Spring Boot.
- **Frontend:** Render (Static Site) o Netlify sirviendo la carpeta `frontend/`.
- **Base de datos:** MySQL 8.0 gestionado en la nube (por ejemplo, Railway MySQL o Aiven) con codificación `utf8mb4`.

## 2. Requisitos
- Java 21, Maven y Spring Boot 3.3.5.
- Instancia remota de MySQL 8.0 (con soporte `utf8mb4` para tildes y caracteres especiales como *Águilas Blancas*).
- Cuenta en el proveedor de despliegue conectada al repositorio `sgalrio0807/fantasy-haikyuu`.
- Thunder Client para la verificación post-despliegue.

## 3. Variables de entorno de producción
Se definen en el panel *Environment* de la plataforma (sin valores en el repositorio; en el repo solo se sube `.env.example` sin valores reales):
- **Base de datos:** MySQL 8.0 gestionado en la nube (por ejemplo, Railway MySQL o Aiven).

## 2. Requisitos
- Java 21 y Maven.
- Instancia remota de MySQL 8.0.
- Cuenta en el proveedor de despliegue conectada al repositorio `sgalrio0807/fantasy-haikyuu`.

## 3. Variables de entorno de producción
Se definen en el panel *Environment* de la plataforma (sin valores en el repositorio):
- `SERVER_PORT`
- `DB_HOST`
- `DB_PORT`
- `DB_NAME`
- `DB_USER`
- `DB_PASSWORD`
- `JWT_SECRET`
- `FRONTEND_URL`

## 4. Pasos para desplegar desde cero
1. Crear la base de datos MySQL 8.0 en la nube (con `CHARACTER SET utf8mb4`) y obtener las credenciales de conexión.
2. Ejecutar `database/schema.sql` y `database/datos_prueba.sql` sobre la base de datos remota.
3. Crear un *Web Service* en Render/Railway conectado al repositorio `sgalrio0807/fantasy-haikyuu` apuntando a la carpeta `backend/`.
4. Configurar el comando de compilación (`mvn clean package -DskipTests`) y arranque (`java -jar target/*.jar`).
5. Añadir las variables de entorno en el panel del servicio (`DB_*`, `JWT_SECRET` y `FRONTEND_URL`).
6. Desplegar la carpeta `frontend/` como *Static Site*, actualizar la URL base de la API en el JS del frontend y configurar `FRONTEND_URL` en el backend con la URL asignada (para CORS).
7. Comprobar que la API responde correctamente (por ejemplo en `GET /api/auth/login` o `GET /api/equipos` autenticado).

## 5. Base de datos y copias de seguridad
- Las tablas se crean con `database/schema.sql` y los datos iniciales (incluidos los usuarios de prueba `USER` y `ADMIN` y los equipos) se cargan con `database/datos_prueba.sql`.
- Se realizará una copia de seguridad semanal usando `mysqldump` (o mediante la herramienta de exportación de MySQL Workbench).

## 6. Comprobación
- Ejecutar la colección `FantasyHaikyuu` de Thunder Client (`docs/pruebas/`) usando el entorno de producción y verificar que las **15/15 pruebas** (`Auth`, CRUD de `Equipos` y casos de seguridad `401`, `403`, `409`) pasan en verde.
- Abrir `login.html` en el navegador, iniciar sesión con un usuario válido y confirmar que `equipos.html` carga los datos reales desde la base de datos.

## 7. Vuelta atrás (Rollback)
- En caso de fallo, volver al despliegue anterior desde el panel de Render/Railway (o restaurar la etiqueta anterior de `main`, como `v0.3`) y recuperar la copia de seguridad de MySQL si hubo cambios de esquema.

1. Crear la base de datos MySQL 8.0 en la nube y obtener las credenciales de conexión.
2. Ejecutar `database/schema.sql` y `database/datos_prueba.sql` sobre la base de datos remota.
3. Crear un *Web Service* en Render/Railway conectado al repositorio `sgalrio0807/fantasy-haikyuu` apuntando a la carpeta `backend/`.
4. Configurar el comando de compilación (`mvn clean package -DskipTests`) y arranque (`java -jar target/*.jar`).
5. Añadir las variables de entorno en el panel del servicio.
6. Desplegar la carpeta `frontend/` como *Static Site* y actualizar `FRONTEND_URL` con la URL asignada.
7. Comprobar que la API responde en `GET /api/equipos` o `GET /api/personajes`.

## 5. Base de datos y copias de seguridad
- Las tablas se crean con `database/schema.sql` y los datos iniciales se cargan con `database/datos_prueba.sql`.
- Se realizará una copia de seguridad semanal usando `mysqldump`.

## 6. Comprobación
- Ejecutar la colección de Thunder Client (`docs/pruebas/`) usando el entorno de producción y verificar que los tests de login, `401`, `403`, `409` y CRUD pasan en verde.

## 7. Vuelta atrás (Rollback)
- En caso de fallo, volver al despliegue anterior desde el panel de Render/Railway (o restaurar la etiqueta anterior de `main`, como `v0.3`) y recuperar la copia de seguridad de MySQL si hubo cambios de esquema.

# Plan de despliegue - Fantasy Haikyuu

## 1. Dónde irá cada parte
- **Backend (API REST):** Render (Web Service) o Railway ejecutando Java 21 + Spring Boot.
- **Frontend:** Render (Static Site) o Netlify sirviendo la carpeta `frontend/`.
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

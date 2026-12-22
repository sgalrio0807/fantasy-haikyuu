# Backend y diseño del CRUD

## 1. Elección del backend

| Opción | Lenguaje | A favor | En contra |
| :--- | :--- | :--- | :--- |
| Spring Boot | Java | Lo conocemos de Programación y facilita estructurar entidades y reglas de negocio | Más configuración inicial |
| Node.js + Express | JavaScript | Mismo lenguaje que el frontend | Hay que montar más piezas a mano |
| Laravel | PHP | Trae casi todo hecho | Lenguaje nuevo para el equipo |

**Decisión:** Elegimos **Spring Boot** (cambiando respecto a Node.js de la primera entrega) porque ya dominamos Java, lo que nos permite organizar mejor las capas del proyecto y evitar errores al programar las reglas del juego.

## 2. Tabla de permisos por rol (Sprint 3)

| Acción / Ruta | Sin sesión | Usuario (`USER`) | Administrador (`ADMIN`) |
| :--- | :---: | :---: | :---: |
| `POST /api/auth/registro` | Sí (201) | - | - |
| `POST /api/auth/login` | Sí (200) | - | - |
| `GET /api/auth/yo` | No (401) | Sí (200) | Sí (200) |
| `GET /api/personajes` y `GET /api/personajes/:id` | Sí (200) | Sí (200) | Sí (200) |
| `POST` / `PUT` / `DELETE /api/personajes` | No (401) | No (403) | Sí (200 / 201) |
| `GET /api/equipos` y `GET /api/equipos/:id` | Sí (200) | Sí (200) | Sí (200) |
| `POST /api/equipos` | No (401) | Sí (201) | Sí (201) |
| `PUT /api/equipos/:id` | No (401) | Propio (200) / Otro (403) | Sí (200) |
| `DELETE /api/equipos/:id` | No (401) | No (403) | Sí (200) |
| `GET /api/usuarios/:id/equipos` | No (401) | Propio (200) / Otro (403) | Sí (200) |
| `GET` / `POST` `/api/ligas` | No (401) | Sí (200 / 201) | Sí (200 / 201) |

## 3. Diseño del CRUD

### Autenticación y Usuarios
| Método | Ruta | Qué hace | Recibe / Devuelve | HU / RN |
| :--- | :--- | :--- | :--- | :--- |
| POST | /api/auth/registro | Crea una cuenta nueva con contraseña cifrada (BCrypt) y rol `USER` | Recibe: nombre, email, password. Devuelve: 201, 400 o 409 (email repetido) | HU-01, RN-01 |
| POST | /api/auth/login | Inicia sesión y devuelve el token JWT | Recibe: email, password. Devuelve: 200 `{ token, usuario }` o 401 | HU-02, RN-01 |
| GET | /api/auth/yo | Devuelve los datos del usuario del token (sin contraseña) | Devuelve: 200 o 401 sin token | HU-02 |
| POST | /api/auth/logout | Cierra la sesión en el cliente | Devuelve: 200 o 401 | HU-03 |
| PUT | /api/usuarios/me | Edita los datos del perfil | Recibe: campos a cambiar. Devuelve: 200, 400 o 401 | HU-15 |
| GET | /api/usuarios/:id/equipos | Lista los equipos de un usuario con datos de su liga (JOIN) | Devuelve: 200, 403 o 404 | HU-07, RN-04 |

### Personajes (Entidad relacionada - CRUD Sprint 3)
| Método | Ruta | Qué hace | Recibe / Devuelve | HU / RN |
| :--- | :--- | :--- | :--- | :--- |
| GET | /api/personajes | Lista todos los personajes | Devuelve: 200 + lista | HU-04, RN-05 |
| GET | /api/personajes/:id | Muestra un personaje | Devuelve: 200, 400 (ID inválido) o 404 | HU-05, RN-05 |
| POST | /api/personajes | Crea un nuevo personaje (solo `ADMIN`) | Devuelve: 201, 400, 401 o 403 | RN-05 |
| PUT | /api/personajes/:id | Modifica un personaje (solo `ADMIN`) | Devuelve: 200, 400, 401, 403 o 404 | RN-05 |
| DELETE | /api/personajes/:id | Elimina un personaje (solo `ADMIN`) | Devuelve: 200, 401, 403, 404 o 409 (tiene relaciones) | RN-05 |

### Equipos Fantasy (Implementado)
| Método | Ruta | Qué hace | Recibe / Devuelve | HU / RN |
| :--- | :--- | :--- | :--- | :--- |
| GET | /api/equipos | Lista todos los equipos Fantasy registrados | Devuelve: 200 OK + lista JSON | HU-07, RN-04 |
| GET | /api/equipos/:id | Consulta un equipo Fantasy por su ID | Devuelve: 200 OK, 400 Bad Request o 404 Not Found | HU-07, RN-04 |
| POST | /api/equipos | Crea un equipo Fantasy asociado a usuario y liga | Recibe: nombre, presupuesto, puntos, idUsuario, idLiga. Devuelve: 201, 400, 401, 404 o 409 | HU-06, RN-01, RN-04 |
| PUT | /api/equipos/:id | Modifica nombre, presupuesto o puntos de un equipo | Recibe: nombre, presupuesto, puntos. Devuelve: 200, 400, 401, 403 o 404 | HU-06, HU-07, RN-04 |
| DELETE | /api/equipos/:id | Elimina un equipo Fantasy existente (solo `ADMIN`) | Devuelve: 200 OK + mensaje JSON, 401, 403 o 404 | HU-06, RN-04 |
| PUT | /api/equipos/:id/alineacion | Guarda los titulares de la jornada *(planificado)* | Recibe: jornada, alineacion. Devuelve: 200 o 400 | HU-06, HU-07, RN-04 |

### Ligas y partidos
| Método | Ruta | Qué hace | Recibe / Devuelve | HU / RN |
| :--- | :--- | :--- | :--- | :--- |
| GET | /api/ligas | Lista las ligas del usuario | Devuelve: 200 + lista | HU-10, RN-03 |
| POST | /api/ligas | Crea una liga privada | Recibe: nombre. Devuelve: 201 o 400 | HU-08, RN-01, RN-02 |
| POST | /api/ligas/:id/invitar | Une o invita a un usuario a la liga | Recibe: email o cod_invitacion. Devuelve: 200 o 404 | HU-09, RN-02, RN-03 |
| GET | /api/ligas/:id/clasificacion | Muestra la tabla de puntos | Devuelve: 200, 403 o 404 | HU-13, RN-03, RN-08 |
| GET | /api/ligas/:id/partidos | Lista los partidos jugados | Devuelve: 200, 403 o 404 | HU-14, RN-03, RN-07 |
| POST | /api/ligas/:id/partidos/simular | Simula un partido y reparte puntos | Recibe: equipos, jornada. Devuelve: 201 o 400 | HU-11, HU-12, RN-06, RN-07, RN-08 |

## 4. Códigos de error e integridad
- **400 Bad Request:** Datos incompletos o identificador con formato inválido.
- **401 Unauthorized:** Petición sin token, token inválido/caducado o credenciales incorrectas.
- **403 Forbidden:** Rol sin permiso para la operación o intento de acceder a datos de otro usuario.
- **404 Not Found:** El recurso o entidad relacionada (usuario, liga, personaje o equipo) no existe.
- **409 Conflict:** Email duplicado en el registro o intento de borrar un registro con datos relacionados.

## 5. Ejemplo JSON de POST /api/equipos

```json
// Petición
{
  "nombre": "Karasuno Prueba",
  "presupuesto": 5000000.00,
  "puntos": 0,
  "idUsuario": 2,
  "idLiga": 2
}

// Respuesta (201 Created)
{
  "idEquipo": 10,
  "nombre": "Karasuno Prueba",
  "presupuesto": 5000000.00,
  "puntos": 0,
  "idUsuario": 2,
  "idLiga": 2
}

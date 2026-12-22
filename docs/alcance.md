# Alcance del MVP y Definition of Done — Fantasy Haikyuu

Documento de alcance del Producto Mínimo Viable (MVP) para el proyecto **Fantasy Haikyuu** (2.º DAM — IES Torre de los Guzmanes), elaborado por Sergio Galán Ríos y Juan Manuel Domínguez.

---

## 1. Tres objetivos medibles

| Objetivo | Cómo se mide | Fecha |
| :--- | :--- | :--- |
| **1. Persistencia e integridad relacional de los datos** | Ejecución limpia de `schema.sql` y `datos_prueba.sql` en MySQL verificando las tablas, claves foráneas, restricciones `CHECK` y columnas calculadas sin errores. | Sprint 1 |
| **2. Gestión completa de equipos y reglas de negocio en la API** | Funcionamiento de los 5 endpoints CRUD de `/api/equipos` contra MySQL aplicando las reglas de negocio (`RN-01` a `RN-04`) y devolviendo respuestas uniformes ante errores (`400`, `404` y `409`). | Sprint 2 |
| **3. Fiabilidad verificada mediante pruebas automatizadas** | Ejecución secuencial (`Run All`) de la colección de Thunder Client en `docs/pruebas/` con las 9 peticiones y sus validaciones de código HTTP y JSON aprobadas (`0 Failed`). | Sprint 2 |

---

## 2. Qué entra y qué no (MoSCoW)

| Debe tener (`Must`) | Debería tener (`Should`) | Podría tener (`Could`) | No tendrá en este proyecto (`Won't`) |
| :--- | :--- | :--- | :--- |
| Registro, inicio y cierre de sesión de usuarios. | Mercado de fichajes dinámico con compra y venta de personajes. | Modo claro/oscuro seleccionable por el usuario. | Pagos con tarjeta o compras integradas (`pay-to-win`). |
| Creación de ligas privadas e incorporación mediante código o invitación. | Filtrado y búsqueda avanzada en el catálogo por posición o instituto. | Sistema de notificaciones en tiempo real dentro de la web. | Aplicación móvil nativa para iOS o Android. |
| Consulta del catálogo de personajes y creación de equipo Fantasy con presupuesto limitado. | Historial detallado de jornadas y estadísticas individuales por jugador. | Personalización de escudos y colores del equipo Fantasy. | Integración de vídeo o retransmisión en directo de partidos del anime. |
| Simulación automática de partidos (sin empate, 2 o 3 puntos) y tabla de clasificación por liga. | Gestión de alineación titular y banquillo por jornada. | Exportación de la clasificación o plantilla en PDF/imagen. | Ligas públicas masivas con emparejamiento global automático. |

---

## 3. Definition of Done (DoD)

Una tarea o historia de usuario del proyecto se considera terminada (**Hecho**) cuando cumple todas estas condiciones:

* El código está subido a `develop` mediante una Pull Request revisada y aprobada por el otro miembro del equipo, sin errores de compilación.
* Los endpoints asociados a la tarea están incluidos en la colección de Thunder Client en `docs/pruebas/` con sus pruebas y todos los tests pasan en verde.
* La documentación (`docs/api.md`, `docs/alcance.md` y `README.md`) está actualizada con los endpoints, reglas de negocio o pasos de arranque correspondientes.
* No se suben credenciales ni archivos `.env` al repositorio, y `.env.example` está al día.
* La funcionalidad cumple los criterios de aceptación y funciona en el entorno del compañero siguiendo únicamente el `README.md`.
* La tarjeta de Trello tiene sus subtareas marcadas y está en la columna **Hecho**.
# Mimo · Plataforma de adopción y acogida de animales

Trabajo de Fin de Grado del ciclo de Desarrollo de Aplicaciones Multiplataforma (IES Virgen de la Paloma, curso 2026-2027).
Autora: Sheila Maria Morales Barón. Tutor: Pedro Pablo García García.

## Qué es Mimo en tres líneas

1. Una app para que cualquier persona busque un animal para adoptar o acoger cerca de su casa.
2. Un sistema (Salesforce) para que el personal de las protectoras gestione los animales y las solicitudes.
3. Un servidor (backend) en medio, que guarda los datos y conecta las dos partes.

## Proyecto a día de hoy

| Parte | Estado | Qué hay |
|---|---|---|
| Base de datos (PostgreSQL) | Terminada | 13 tablas, con datos de prueba |
| Salesforce | Configurada | Objetos, permisos, roles, flujos y la aplicación Mimo |
| Backend (Spring Boot) | En proceso | Modelo de datos completo y conexión con Salesforce (solo enviar un solicitante). Todavía no hay API para la app: solo un endpoint de prueba |
| Frontend (React) | Empezado | Las 3 pantallas de bienvenida (onboarding), terminadas y con diseño accesible. Aún no está conectado al backend |


## Cómo se organiza el trabajo

El proyecto lo estoy haciendo en sprints de dos semanas en Jira. Cada sprint se centra en una funcionalidad completa, y dentro de ella se hacen sus partes: base de datos, backend, pantallas de React y, si hace falta, Salesforce. La idea es que cada funcionalidad quede terminada y probada antes de empezar la siguiente. 

El detalle de cada sprint viene documentado en la memoria de proyecto, que está en proceso.


## Cómo está organizado el repositorio

```
tfg-adopcion-animales/
├── database/      Base de datos: tablas y datos de prueba
├── backend/       Servidor en Java (Spring Boot)
├── frontend/      App en React (se ve en móvil y en navegador)
├── salesforce/    Configuración de Salesforce para las protectoras
└── diagrams/      Diagramas del diseño
```

### `diagrams/` 
Cinco: casos de uso, clases, entidad-relación, modelo relacional y arquitectura. 

### `database/`
- `schema.sql`: crea las 13 tablas (personas, solicitantes, cuestionario, centros, animales con sus imágenes, perros, gatos y exóticos, solicitudes, pagos, favoritos y notificaciones).
- `seed.sql`: datos de prueba. No son los finales, ya que parte de esos datos se cargarán desde Salesforce en lugar de Postgres, es solo para ir probando.

### `backend/`
El código está en `backend/src/main/java/com/mimo/backend/`:

-  `integration/salesforce/`:  La conexión con Salesforce: pedir el pase (token), traducir un solicitante a un Contact de Salesforce y enviarlo.

### `salesforce/`
Configuración de la org de Salesforce (Service Cloud). Tiene su propio `salesforce/README.md`, que explica qué contiene.

## Tecnologías

React + TypeScript (PWA), Java 21 con Spring Boot, PostgreSQL, Salesforce Service Cloud y API REST.

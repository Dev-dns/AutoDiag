# Ficha de desglose de tareas y planificación

**Proyecto Intermodular (0492) — 2º DAM · Sesión 8 · Práctica 3.2**

**Equipo:** PaconiDevs (Basilio Mateo Gabaldón y David Nicolás Sánchez) **Fecha:** 09/12/2026

*(Esta ficha se guarda en docs/hito3/ del repositorio, junto con planificacion.md, que contiene el diagrama de Gantt.)*

---

## 1. Estructura de desglose del trabajo (EDT)

Hemos metido las tareas técnicas de las historias *Must* (HU-01 a HU-07) y las tareas transversales. Ninguna tarea pasa de 8 horas. Las tareas del camino crítico están marcadas con **(CC)**.

| ID | Tarea | Historia | Horas | Resp. | Pred. | Recursos y logística |
|----|-------|----------|-------|-------|-------|----------------------|
| T01 | Crear el repositorio en GitHub, las ramas y el README **(CC)** | Transversal | 2 | David | — | Cuenta de GitHub (gratis) |
| T02 | Conectar GitHub con Jira | Transversal | 1 | David | T01 | Jira Free y app GitHub for Jira |
| T03 | Crear el proyecto Spring Boot con la estructura por capas | Transversal | 4 | David | T01 | IntelliJ, JDK 17 |
| T04 | Crear el proyecto Android (Kotlin + Compose), tema Material 3 y navegación base **(CC)** | Transversal | 8 | Basilio | T01 | Android Studio, emulador y móvil Android |
| T05 | Configurar Firebase (Authentication y Firestore) | Transversal | 4 | David | T03 | Cuenta de Google, plan gratuito de Firebase |
| T06 | [Front] Pantallas de registro, inicio de sesión y recuperar contraseña **(CC)** | HU-01 | 8 | Basilio | T04, T05 | Android Studio, wireframes de la sesión 5 |
| T07 | [Back] Autenticación con Firebase Auth y alta del usuario | HU-01 | 6 | David | T05 | IntelliJ, Firebase Admin SDK |
| T08 | Pruebas de HU-01 | HU-01 | 2 | David | T06, T07 | Móvil Android, correo de prueba |
| T09 | [Back] Modelo Vehículo y API para crear vehículo | HU-02 | 6 | David | T07 | IntelliJ, Postman |
| T10 | [Front] Formulario «Añadir vehículo» y test inicial **(CC)** | HU-02 | 8 | Basilio | T06 | Android Studio |
| T11 | Pruebas de HU-02 | HU-02 | 2 | Basilio | T09, T10 | Datos de nuestros dos coches |
| T12 | [Back] API para ver y editar vehículos (con validación de km) | HU-03 | 4 | David | T09 | IntelliJ, Postman |
| T13 | [Front] Pantalla «Mi garaje», ficha del coche y edición **(CC)** | HU-03 | 6 | Basilio | T10, T12 | Android Studio, wireframe «Mi vehículo» |
| T14 | Pruebas de HU-03 | HU-03 | 2 | David | T12, T13 | Móvil Android |
| T15 | [Datos] Síntomas, testigos y averías del coche de Basilio | HU-04 | 5 | Basilio | — | Manual del coche, foros y webs de mecánica |
| T16 | [Datos] Síntomas, testigos y averías del coche de David | HU-04 | 5 | David | — | Manual del coche, foros y webs de mecánica |
| T17 | [Back] Modelo de datos del catálogo y script de carga en Firestore | HU-04 | 8 | David | T05, T15, T16 | IntelliJ, consola de Firebase |
| T18 | Revisar el catálogo cargado (gravedades y relaciones) | HU-04 | 2 | Basilio | T17 | Consola de Firebase |
| T19 | [Back] API para listar síntomas y testigos por modelo | HU-05 | 4 | David | T17 | IntelliJ, Postman |
| T20 | [Front] Asistente para elegir coche, síntomas y testigos con iconos **(CC)** | HU-05 | 8 | Basilio | T13, T19 | Android Studio, iconos de testigos (Material Icons o propios) |
| T21 | Pruebas de HU-05 | HU-05 | 2 | David | T19, T20 | Móvil Android |
| T22 | [Back] Algoritmo de análisis y ordenación de averías | HU-06 | 8 | David | T19 | IntelliJ |
| T23 | [Front] Llamada al análisis, indicador de carga y aviso de modelo no disponible **(CC)** | HU-06 | 4 | Basilio | T20, T22 | Android Studio |
| T24 | Pruebas de HU-06 | HU-06 | 2 | Basilio | T22, T23 | Móvil Android, cronómetro (límite de 3 s) |
| T25 | [Back] Reglas de gravedad: «Detén el vehículo» y resultado no concluyente | HU-07 | 5 | David | T22 | IntelliJ |
| T26 | [Front] Pantalla de resultado con gravedad en texto e icono y avisos **(CC)** | HU-07 | 8 | Basilio | T23, T25 | Android Studio, wireframe «Pantalla resultado» |
| T27 | Pruebas de HU-07 **(CC)** | HU-07 | 2 | David | T26 | Móvil Android |
| T28 | Integración app + backend + Firebase y prueba del flujo completo **(CC)** | Transversal | 6 | David | T08, T11, T14, T21, T24, T27 | Los dos móviles, backend en local |
| T29 | Prueba con usuarios reales usando nuestros coches | Transversal | 4 | Basilio | T28 | Nuestros dos coches, 2 o 3 familiares o amigos |
| T30 | Despliegue para la demo: backend en hosting gratuito y APK de la app **(CC)** | Transversal | 6 | David | T28 | Hosting con capa gratuita, Firebase |
| T31 | Memoria, parte 1 (análisis y diseño) | Transversal | 8 | Basilio | — | Fichas de los hitos anteriores, Google Docs |
| T32 | Memoria, parte 2 (implementación y pruebas) | Transversal | 8 | David | — | Repositorio, Jira, resultados de pruebas |
| T33 | Manual de usuario y manual de instalación | Transversal | 6 | Basilio | T30, T31 | APK final, capturas de pantalla |
| T34 | Preparar la presentación de la defensa **(CC)** | Transversal | 6 | Basilio | T30, T31, T32 | Google Slides |
| T35 | Ensayo de la defensa y vídeo de la demo de respaldo **(CC)** | Transversal | 4 | David | T34 | Grabador de pantalla del móvil |

**Total:** 174 horas (Basilio 85 h · David 89 h).

*Resp.: persona responsable. Pred.: tareas predecesoras (las que tienen que terminar antes).*

---

## 2. Camino crítico

**Secuencia de tareas del camino crítico:** T01 → T04 → T06 → T10 → T13 → T20 → T23 → T26 → T27 → T28 → T30 → T34 → T35

**Duración total estimada del camino crítico:** unos **22 días de trabajo** (76 horas, contando unas 4 horas al día y redondeando cada tarea a días completos, como en el Gantt).

El camino crítico pasa sobre todo por las pantallas de la app, porque cada pantalla del diagnóstico necesita la anterior. Si Basilio se retrasa en alguna, se retrasa todo el proyecto. Por eso David hace la parte de backend un poco antes, para que Basilio no tenga que esperarle.

---

## 3. Tareas que dependen de terceros

| Tarea | De quién depende (servicio, cuenta, permiso…) | Margen de espera previsto |
|-------|-----------------------------------------------|---------------------------|
| T05, T07 | Firebase (Google): cuenta y límites del plan gratuito | 1–2 días |
| T06, T08 | Correo de recuperación de contraseña de Firebase Auth (a veces llega a spam) | 1 día |
| T15, T16 | Conseguir el manual de nuestros coches e información fiable de averías | 1 semana |
| T29 | Que familiares o amigos puedan venir a probar la app con los coches | 1 semana |
| T30 | Hosting gratuito para el backend (puede tardar en arrancar o tener límites) | 3 días |
| HU-14 (Should, fuera de esta EDT) | Google Maps Platform: hace falta crear una cuenta de facturación para la clave de la API | 1 semana |

---

## 4. Carga de trabajo por persona y semana (horas)

Semana 1 = 7–13 dic · Semana 2 = 14–20 dic · Semana 3 = 21–27 dic · Semana 4 = 28 dic–3 ene

| Persona | Semana 1 | Semana 2 | Semana 3 | Semana 4 | Total |
|---------|----------|----------|----------|----------|-------|
| Basilio | 16 (T04, T06) | 15 (T10, T11, T15) | 8 (T13, T18) | 8 (T20) | 47 |
| David | 12 (T05, T07, T08) | 15 (T09, T12, T16) | 10 (T14, T17) | 12 (T19, T22) | 49 |
| **Total del equipo** | **28** | **30** | **18** | **20** | **96** |

**¿Hay alguna persona sobrecargada alguna semana? ¿Qué se ha cambiado para evitarlo?**

Sí. En la semana 1 Basilio tiene 16 horas, porque tiene que terminar el proyecto Android y hacer las pantallas de login, y además es la semana de entrega del Hito 3. Para compensarlo, David se encarga esa semana de pasar a limpio y subir las fichas del hito.

Al principio también teníamos en la semana 2 a Basilio con el formulario del coche y la pantalla del garaje a la vez (más de 20 horas). Pasamos la pantalla del garaje (T13) a la semana 3 y en su lugar Basilio prepara los datos de su coche (T15), que es más ligero.

Las semanas 3 y 4 son Navidad, así que hemos puesto menos horas a propósito.

---

## 5. Estimación del coste del proyecto

| Concepto | Cantidad | Coste unitario | Total |
|----------|----------|----------------|-------|
| Horas de trabajo del equipo | 174 h | 15 €/h | 2.610 € |
| Servicios en la nube, dominios, cuentas de desarrollador | Firebase (plan gratuito), hosting gratuito, GitHub y Jira Free. No usamos dominio. La cuenta de Google Play no hace falta para la demo porque usamos la APK | 0 € | 0 € |
| Licencias o recursos de pago | Android Studio e IntelliJ (gratis o con licencia de estudiante) | 0 € | 0 € |
| **Total estimado** | | | **2.610 €** |

Hemos puesto 15 €/h como sueldo aproximado de un programador junior. Los portátiles y los móviles son nuestros, así que no los contamos. Si algún día publicáramos la app en Google Play, habría que pagar la cuenta de desarrollador (un pago único de 25 $).

---

## 6. Diagrama de Gantt

Enlace al fichero: [docs/hito3/planificacion.md](./planificacion.md) (diagrama en Mermaid)

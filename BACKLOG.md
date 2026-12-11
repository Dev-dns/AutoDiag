# Product Backlog — AutoDiag

**Proyecto Intermodular (0492) — 2º DAM · Sesión 7 · Práctica 3.1**

**Equipo:** EruditDevs (Basilio Mateo Gabaldón y David Nicolás Sánchez) **Fecha:** 30/11/2026

**Product Owner:** David Nicolás Sánchez

**Acuerdos de trabajo y Definición de Hecho:** [DEFINICION_HECHO.md](./DEFINICION_HECHO.md)

Para nosotros una historia está terminada cuando:
- la hemos probado los desarrolladores,
- la ha probado un usuario de prueba o la hemos usado en un caso real,
- está subida al repositorio y funcionando.

*(Este fichero se guarda como BACKLOG.md en la raíz del repositorio. Las historias están ordenadas de mayor a menor prioridad.)*

> **Nota:** el backlog lo hemos hecho a partir de los casos de uso del Hito 2 (sesión 3), la arquitectura de la sesión 4 (app Android con Kotlin y Jetpack Compose, backend con Spring Boot, Firebase y Google Maps) y los wireframes de la sesión 5.
>
> Para que nos dé tiempo a terminar en febrero, vamos a probar la app con **nuestros dos coches**, así que los datos de averías, piezas, precios y mantenimiento solo estarán cargados para esos dos modelos (aunque se podrían añadir más). La búsqueda de gasolineras y el panel de administración los dejamos fuera. Tampoco entra lo que ya descartamos en el Hito 1: conexión OBD2/Bluetooth, pedir cita en talleres, vender piezas o dar diagnósticos seguros al 100%.
>
> Algunos valores de los criterios (8 caracteres de contraseña, 3 segundos, 1.000 km, radios de 5 y 20 km, 15 averías) los hemos puesto nosotros y se pueden cambiar si hace falta.

---

## 1. Resumen del backlog

| ID | Historia (título breve) | Prioridad (MoSCoW) | Puntos | Origen (caso de uso / requisito) |
|----|-------------------------|--------------------|--------|----------------------------------|
| HU-01 | Registrarse e iniciar sesión | Must | 5 | CU02 Registro / Inicio de sesión |
| HU-02 | Registrar un vehículo | Must | 5 | CU03 Registrar vehículo |
| HU-03 | Ver y editar mis vehículos | Must | 3 | CU04 · Wireframe «Mi vehículo» |
| HU-04 | Cargar síntomas, testigos y averías | Must | 5 | Admin: actualizar catálogo de síntomas y códigos |
| HU-05 | Elegir vehículo y síntomas en el asistente | Must | 3 | CU05 · Wireframe «Pantalla de diagnóstico» |
| HU-06 | Analizar los síntomas | Must | 5 | CU05 Diagnosticar avería |
| HU-07 | Ver el informe de gravedad | Must | 5 | CU06 (extiende CU05) · Wireframe «Pantalla resultado» |
| HU-08 | Ver el historial de diagnósticos | Should | 3 | CU06 (postcondición) |
| HU-09 | Cargar piezas, precios y mantenimiento | Should | 3 | Admin: actualizar precios y contenidos |
| HU-10 | Ver piezas afectadas y consejos | Should | 5 | CU07 (extiende CU06) |
| HU-11 | Ver el coste aproximado de la reparación | Should | 5 | CU10 (extiende CU07) |
| HU-12 | Libro de mantenimiento | Should | 5 | CU09 |
| HU-13 | Plan de mantenimiento preventivo | Should | 5 | CU08 |
| HU-14 | Ver talleres cercanos | Should | 5 | CU12 (extiende CU06) · Google Maps |
| HU-15 | Buscar talleres sin GPS | Should | 3 | CU12 (flujos alternativos) |
| HU-16 | Ver y editar mi perfil | Should | 3 | CU01 |
| HU-17 | Eliminar un vehículo | Should | 2 | CU04 (flujo alternativo) |
| HU-18 | Cambiar contraseña y darse de baja | Could | 3 | CU01 |
| HU-19 | Panel de administración | Won't | — | Admin: gestionar vehículos, marcas y modelos |
| HU-20 | Buscar gasolineras baratas | Won't | — | CU11 |

**Total por prioridad:** Must 31 puntos · Should 39 puntos · Could 3 puntos.

---

## 2. Historias de usuario

### HU-01 — Registrarse e iniciar sesión

Como **conductor**, quiero **crearme una cuenta y entrar con mi correo y contraseña** para **que mis coches y diagnósticos se guarden en mi cuenta y nadie más los vea**.

**Criterios de aceptación:**
- Dado que no tengo cuenta, cuando me registro con un correo válido y una contraseña de al menos 8 caracteres, entonces se crea la cuenta y entro a la pantalla de inicio.
- Dado que el correo ya está registrado, cuando intento registrarme otra vez, entonces me sale un aviso y la opción de iniciar sesión.
- Dado que pongo mal el correo o la contraseña, cuando pulso «Entrar», entonces sale un error que no dice cuál de los dos está mal.
- Dado que he olvidado la contraseña, cuando pido recuperarla, entonces me llega un correo para cambiarla.

**Prioridad:** Must · **Puntos:** 5 · **Origen:** CU02 Registro / Inicio de sesión

---

### HU-02 — Registrar un vehículo

Como **conductor**, quiero **añadir mi coche con sus datos** para **que los diagnósticos se adapten a mi coche**.

**Criterios de aceptación:**
- Dado que estoy en «Mi garaje», cuando pulso «Añadir vehículo» y relleno marca, modelo, año, motor, combustible y kilómetros, entonces el coche se guarda en mi cuenta.
- Dado que me falta algún dato obligatorio, cuando intento guardar, entonces el campo se marca en rojo y no se guarda hasta que lo relleno.
- Dado que entro por primera vez y no tengo coches, cuando llego a la pantalla de inicio, entonces me aparece el test inicial para registrar mi coche.

**Prioridad:** Must · **Puntos:** 5 · **Origen:** CU03 Registrar vehículo

---

### HU-03 — Ver y editar mis vehículos

Como **conductor**, quiero **ver la ficha de mis coches y cambiar sus datos** para **tenerlos actualizados, por ejemplo los kilómetros**.

**Criterios de aceptación:**
- Dado que tengo coches registrados, cuando entro en «Mi garaje», entonces veo la lista y puedo abrir la ficha de cada uno.
- Dado que estoy en la ficha de un coche, cuando cambio datos correctos y pulso «Guardar», entonces se actualizan y sale un mensaje de confirmación.
- Dado que pongo unos kilómetros negativos o menores que los que tenía, cuando intento guardar, entonces no me deja y me dice por qué.

**Prioridad:** Must · **Puntos:** 3 · **Origen:** CU04 Consultar y gestionar información del vehículo · Wireframe «Mi vehículo» (sesión 5)

---

### HU-04 — Cargar síntomas, testigos y averías

Como **administrador**, quiero **meter en Firebase los síntomas, testigos y averías de nuestros dos coches, con la gravedad de cada avería** para **que el diagnóstico funcione con datos reales**.

**Criterios de aceptación:**
- Dado que tenemos preparados los datos de nuestros coches, cuando hacemos la carga inicial, entonces hay al menos 15 averías comunes con sus síntomas y testigos.
- Dado que se guarda una avería, cuando está en la base de datos, entonces tiene una gravedad (Leve, Moderada o Grave) y pone si se puede seguir circulando.
- Dado que hay que corregir un dato, cuando lo cambiamos en la consola de Firebase, entonces la app muestra el cambio sin tener que sacar otra versión.

**Prioridad:** Must · **Puntos:** 5 · **Origen:** Administrador: actualizar el catálogo de códigos de error, síntomas y contenidos

---

### HU-05 — Elegir vehículo y síntomas en el asistente

Como **conductor que no sabe de mecánica**, quiero **marcar en un asistente los síntomas y testigos que noto** para **explicar lo que le pasa al coche sin saber palabras técnicas**.

**Criterios de aceptación:**
- Dado que entro en «Diagnóstico», cuando todavía no he elegido coche, entonces tengo que elegir uno de mi garaje para seguir.
- Dado que se muestran los testigos del salpicadero, cuando los voy viendo, entonces cada uno tiene su icono y su nombre, ordenados por categorías.
- Dado que no he marcado nada, cuando pulso «Analizar», entonces me pide marcar al menos un síntoma o testigo.
- Dado que me he equivocado, cuando vuelvo atrás en el asistente, entonces puedo cambiarlo sin perder lo que ya había marcado.

**Prioridad:** Must · **Puntos:** 3 · **Origen:** CU05 Diagnosticar avería · Wireframe «Pantalla de diagnóstico» (sesión 5)

---

### HU-06 — Analizar los síntomas

Como **conductor**, quiero **que la app compare mis síntomas con los datos de mi coche** para **saber qué averías son las más probables**.

**Criterios de aceptación:**
- Dado que he marcado síntomas o testigos, cuando pulso «Analizar», entonces en menos de 3 segundos salen las posibles averías ordenadas de más a menos probable.
- Dado que la app está analizando, cuando espero, entonces veo un indicador de carga.
- Dado que mi coche no es de un modelo que esté en los datos, cuando pulso «Analizar», entonces me avisa de que ese modelo todavía no está disponible.

**Prioridad:** Must · **Puntos:** 5 · **Origen:** CU05 Diagnosticar avería por síntomas o testigos

---

### HU-07 — Ver el informe de gravedad

Como **conductor**, quiero **ver las posibles causas, lo grave que es y si puedo seguir conduciendo** para **saber qué hacer en ese momento sin ponerme en peligro**.

**Criterios de aceptación:**
- Dado que se ha generado el informe, cuando lo abro, entonces veo cada causa explicada de forma sencilla y su gravedad con texto e icono (no solo con un color).
- Dado que alguna causa es Grave, cuando se muestra el informe, entonces sale destacado «Detén el vehículo» y nunca dice que puedo seguir circulando.
- Dado que ninguna avería encaja bien, cuando se genera el informe, entonces dice que no está claro y que añada más síntomas o vaya a un mecánico.
- Dado que veo cualquier informe, cuando lo consulto, entonces sale un aviso de que es orientativo y no un diagnóstico profesional.

**Prioridad:** Must · **Puntos:** 5 · **Origen:** CU06 Consultar informe de diagnóstico y gravedad (extiende CU05) · Wireframe «Pantalla resultado» (sesión 5)

---

### HU-08 — Ver el historial de diagnósticos

Como **conductor**, quiero **ver los diagnósticos que he hecho antes de cada coche** para **enseñárselos al mecánico o ver si un problema se repite**.

**Criterios de aceptación:**
- Dado que se ha generado un informe, cuando termina el diagnóstico, entonces se guarda solo en el historial del coche con la fecha.
- Dado que estoy en la ficha de un coche, cuando abro «Diagnósticos anteriores», entonces veo la lista del más nuevo al más antiguo y puedo abrir cada uno.
- Dado que el coche no tiene diagnósticos, cuando abro el historial, entonces sale un mensaje que lo dice y un botón para hacer uno.

**Prioridad:** Should · **Puntos:** 3 · **Origen:** CU06 (postcondición: el informe se guarda en el historial)

---

### HU-09 — Cargar piezas, precios y mantenimiento

Como **administrador**, quiero **añadir a los datos las piezas de cada avería, sus precios aproximados y el plan de mantenimiento de nuestros coches** para **que la app pueda dar consejos, costes y avisos de revisiones**.

**Criterios de aceptación:**
- Dado que una avería afecta a piezas concretas, cuando la cargamos, entonces cada pieza tiene un precio mínimo y máximo y las horas de mano de obra.
- Dado que cargamos el plan de mantenimiento de un modelo, cuando se guarda, entonces cada revisión (aceite, filtros, frenos, distribución…) tiene cada cuántos kilómetros se hace.

**Prioridad:** Should · **Puntos:** 3 · **Origen:** Administrador: actualizar precios orientativos y contenidos

---

### HU-10 — Ver piezas afectadas y consejos

Como **conductor**, quiero **ver qué piezas están afectadas y qué me recomiendan hacer** para **entender la avería antes de ir al taller**.

**Criterios de aceptación:**
- Dado que tengo un informe de diagnóstico, cuando pulso «Ver piezas y consejos», entonces veo las piezas afectadas y una explicación sencilla.
- Dado que estoy viendo las piezas, cuando leo las recomendaciones, entonces me dice si hay que repararlo ya o cambiar la pieza.
- Dado que la avería es general y no tiene piezas concretas, cuando abro el detalle, entonces sale una nota que recomienda revisar el coche a simple vista.

**Prioridad:** Should · **Puntos:** 5 · **Origen:** CU07 Consultar piezas afectadas y recomendaciones (extiende CU06)

---

### HU-11 — Ver el coste aproximado de la reparación

Como **conductor**, quiero **ver un precio mínimo y máximo de la reparación** para **saber más o menos cuánto me va a costar antes de ir al taller**.

**Criterios de aceptación:**
- Dado que estoy viendo las piezas afectadas, cuando pulso «Ver coste estimado», entonces veo el precio mínimo y máximo separando piezas y mano de obra.
- Dado que no hay precios de piezas para mi modelo, cuando miro el coste, entonces solo sale la mano de obra según lo difícil que sea la reparación.
- Dado que veo cualquier estimación, cuando la consulto, entonces pone que los precios son aproximados.

**Prioridad:** Should · **Puntos:** 5 · **Origen:** CU10 Consultar estimación de costes (extiende CU07)

---

### HU-12 — Libro de mantenimiento

Como **conductor**, quiero **apuntar las reparaciones y revisiones que le hago al coche** para **tener todo el historial en el móvil**.

**Criterios de aceptación:**
- Dado que estoy en «Libro de mantenimiento», cuando añado un registro con fecha, tipo de trabajo e importe (el taller es opcional) y lo guardo, entonces aparece en el historial ordenado por fecha.
- Dado que falta la fecha o el concepto, cuando intento guardar, entonces el campo se marca en rojo y no se guarda.
- Dado que pulso «Eliminar» en un registro, cuando sale la ventana de confirmación, entonces puedo cancelar y no se borra nada.

**Prioridad:** Should · **Puntos:** 5 · **Origen:** CU09 Gestionar historial de mantenimiento

---

### HU-13 — Plan de mantenimiento preventivo

Como **conductor**, quiero **ver qué revisiones le tocan a mi coche según sus kilómetros** para **adelantarme a las averías**.

**Criterios de aceptación:**
- Dado que el coche tiene los kilómetros puestos, cuando abro «Mantenimiento», entonces veo cada revisión con su estado en texto e icono: «Al día», «Próxima» (faltan menos de 1.000 km) o «Caducada».
- Dado que el coche no tiene los kilómetros puestos, cuando abro «Mantenimiento», entonces me pide meterlos antes de enseñar el plan.
- Dado que cambio los kilómetros del coche, cuando vuelvo a «Mantenimiento», entonces los estados se actualizan.

**Prioridad:** Should · **Puntos:** 5 · **Origen:** CU08 Consultar recomendaciones de mantenimiento preventivo

---

### HU-14 — Ver talleres cercanos

Como **conductor con una avería**, quiero **ver los talleres que tengo cerca** para **llevar el coche a arreglar**.

**Criterios de aceptación:**
- Dado que tengo la ubicación activada, cuando pulso «Buscar talleres», entonces veo en un mapa y en una lista los talleres a menos de 5 km, ordenados por distancia.
- Dado que estoy viendo un informe de diagnóstico, cuando pulso «Buscar taller», entonces voy directamente a la búsqueda.
- Dado que elijo un taller, cuando abro su ficha, entonces veo la dirección, el teléfono y en qué está especializado.

**Prioridad:** Should · **Puntos:** 5 · **Origen:** CU12 Buscar talleres (extiende CU06) · Arquitectura (sesión 4): Google Maps

---

### HU-15 — Buscar talleres sin GPS

Como **conductor**, quiero **poder buscar talleres aunque no tenga la ubicación o no haya ninguno cerca** para **no quedarme sin opciones**.

**Criterios de aceptación:**
- Dado que no tengo la ubicación activada, cuando busco talleres, entonces puedo escribir un código postal o un pueblo.
- Dado que no hay talleres a menos de 5 km, cuando termina la búsqueda, entonces se amplía sola a 20 km y me avisa.
- Dado que tampoco hay talleres a 20 km, cuando termina la búsqueda, entonces me recomienda llamar a la asistencia en carretera.

**Prioridad:** Should · **Puntos:** 3 · **Origen:** CU12 Buscar talleres (flujos alternativos)

---

### HU-16 — Ver y editar mi perfil

Como **conductor**, quiero **ver y cambiar los datos de mi cuenta** para **tenerlos al día**.

**Criterios de aceptación:**
- Dado que he iniciado sesión, cuando entro en «Mi perfil», entonces veo mis datos.
- Dado que cambio mis datos y están bien, cuando pulso «Guardar», entonces se actualizan y sale un mensaje de confirmación.
- Dado que dejo algo vacío o mal escrito, cuando pulso «Guardar», entonces me dice qué campo está mal y no guarda los cambios.

**Prioridad:** Should · **Puntos:** 3 · **Origen:** CU01 Gestionar perfil de usuario

---

### HU-17 — Eliminar un vehículo

Como **conductor**, quiero **borrar un coche que ya no tengo** para **tener el garaje ordenado**.

**Criterios de aceptación:**
- Dado que tengo más de un coche, cuando pulso «Eliminar» y confirmo, entonces el coche desaparece del garaje.
- Dado que solo tengo un coche, cuando intento borrarlo, entonces no me deja y me explica por qué.

**Prioridad:** Should · **Puntos:** 2 · **Origen:** CU04 (flujo alternativo)

---

### HU-18 — Cambiar contraseña y darse de baja

Como **conductor**, quiero **cambiar mi contraseña o borrar mi cuenta** para **controlar la seguridad y mis datos**.

**Criterios de aceptación:**
- Dado que estoy en «Ajustes», cuando pongo mi contraseña actual y una nueva de al menos 8 caracteres, entonces se cambia la contraseña.
- Dado que pido darme de baja, cuando lo confirmo, entonces se borran mi cuenta, mis coches y mis diagnósticos, y vuelvo a la pantalla de entrar.
- Dado que pulso «Darse de baja» sin querer, cuando sale la ventana de confirmación, entonces puedo cancelar y no se borra nada.

**Prioridad:** Could · **Puntos:** 3 · **Origen:** CU01 Gestionar perfil de usuario

---

### HU-19 — Panel de administración

Como **administrador**, quiero **gestionar marcas, modelos y averías desde una pantalla propia** para **no tener que tocar la base de datos directamente**.

**Prioridad:** Won't (en esta versión) · **Puntos:** — · **Origen:** Administrador: gestionar la base de datos de vehículos, marcas y modelos

**Motivo:** como solo vamos a tener los datos de dos coches, podemos mantenerlos desde la consola de Firebase (HU-04 y HU-09). Hacer un panel con roles y permisos sería casi otra aplicación y no nos da tiempo. Lo dejamos en el backlog para que se vea que lo hemos tenido en cuenta.

---

### HU-20 — Buscar gasolineras baratas

Como **conductor**, quiero **ver las gasolineras más baratas cerca de mí para mi combustible** para **ahorrar al repostar**.

**Prioridad:** Won't (en esta versión) · **Puntos:** — · **Origen:** CU11 Buscar gasolineras económicas

**Motivo:** necesitaríamos sacar los precios de una fuente externa y mantenerlos actualizados, y no tiene que ver con lo principal de la app, que es el diagnóstico. Preferimos dedicar ese tiempo al mantenimiento y a los talleres. Lo dejamos en el backlog para que se vea que lo hemos tenido en cuenta.

---

## 3. Registro de la estimación (Planning Poker)

*Solo apuntamos las historias en las que nuestras estimaciones fueron muy distintas.*

| ID | Estimaciones iniciales (Basilio · David) | Estimación final | Qué se descubrió en la discusión |
|----|------------------------------------------|------------------|----------------------------------|
| HU-01 | 2 · 5 | 5 | Basilio solo pensaba en las pantallas de registro y login. David tuvo en cuenta la recuperación de contraseña por correo y que el error no diga qué dato está mal. Al final lo hacemos con Firebase Authentication, que ya trae casi todo. |
| HU-04 | 3 · 8 | 5 | Basilio pensaba que era solo meter datos. David vio que hay que pensar bien cómo relacionar síntomas, testigos y averías en Firestore (que no es una base de datos relacional) y hacer un script de carga. Acordamos empezar con unas 15 averías. |
| «Diagnosticar avería» (CU05) | 8 · 13 | 13 | Era demasiado grande para un sprint, así que la dividimos en HU-05 y HU-06 (ver apartado 4). |
| HU-14 | 3 · 8 | 5 | Ninguno de los dos ha usado Google Maps en Android: hay que crear la clave de la API, pedir permisos de ubicación y decidir de dónde sacamos los talleres. Añadimos una tarea de prueba de concepto antes de empezarla. |

---

## 4. Historias divididas

| Épica o historia original | Se divide en |
|---------------------------|--------------|
| «Diagnosticar avería» (CU05, 13 puntos) | HU-05 Elegir vehículo y síntomas (3) · HU-06 Analizar los síntomas (5) |
| «Cargar el catálogo» (8 puntos) | HU-04 Síntomas, testigos y averías (5) · HU-09 Piezas, precios y mantenimiento (3) |
| «Buscar talleres» (CU12, 8 puntos) | HU-14 Ver talleres cercanos (5) · HU-15 Buscar talleres sin GPS (3) |
| «Informe de diagnóstico» (CU06) | HU-07 Ver el informe de gravedad (5) · HU-08 Historial de diagnósticos (3) |
| «Gestionar perfil» (CU01) | HU-16 Ver y editar mi perfil (3) · HU-18 Cambiar contraseña y darse de baja (3) |
| «Gestionar vehículo» (CU04) | HU-03 Ver y editar mis vehículos (3) · HU-17 Eliminar un vehículo (2) |

---

## 5. Comprobación INVEST

| Criterio | ¿Se cumple en todas las historias? | Historias que hay que revisar |
|----------|------------------------------------|-------------------------------|
| Independiente | Casi todas. El diagnóstico va en cadena (HU-05 → HU-06 → HU-07 → HU-10 → HU-11) y necesita los datos de HU-04 y HU-09. Lo hemos tenido en cuenta al ordenar los sprints. | HU-06, HU-07, HU-10, HU-11 |
| Negociable | Sí. Los valores concretos (8 caracteres, 3 segundos, 1.000 km, 5 y 20 km, 15 averías) los hemos puesto nosotros y se pueden cambiar. | — |
| Valiosa | Sí. Todas tienen un «para» que explica para qué sirve. HU-04 y HU-09 no las ve el usuario, pero sin esos datos no funciona el diagnóstico. | HU-04, HU-09 |
| Estimable | Sí, después de hablarlo en el Planning Poker. HU-14 es la que tiene más dudas porque no hemos usado nunca Google Maps, por eso hacemos antes una prueba de concepto. | HU-14 |
| Pequeña | Sí. Después de dividir las historias grandes (apartado 4), ninguna pasa de 5 puntos y todas caben en un sprint de dos semanas. | — |
| Comprobable | Sí. Todas tienen criterios Dado / Cuando / Entonces que se pueden pasar a casos de prueba en el Hito 4. | — |

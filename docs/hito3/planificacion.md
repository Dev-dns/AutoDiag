# Planificación — AutoDiag

Diagrama de Gantt del proyecto. Las tareas (T01–T35) son las de la EDT de [desglose_tareas.md](./desglose_tareas.md).

- Contamos unas **4 horas de trabajo al día** por persona (8 h ≈ 2 días).
- No contamos los fines de semana ni los festivos de Navidad (25 dic, 1 ene y 6 ene).
- Las tareas en rojo son las del **camino crítico**. Las tareas ya terminadas aparecen marcadas como hechas.

```mermaid
gantt
    title AutoDiag - Planificación
    dateFormat YYYY-MM-DD
    excludes weekends, 2026-12-25, 2027-01-01, 2027-01-06

    section Setup
    T01 Repositorio GitHub                 :done, crit, t01, 2026-11-16, 1d
    T02 Conectar GitHub con Jira           :done, t02, 2026-11-17, 1d
    T03 Proyecto Spring Boot               :done, t03, 2026-11-18, 1d
    T04 Proyecto Android base              :active, crit, t04, 2026-12-07, 2d
    T05 Configurar Firebase                :active, t05, 2026-12-07, 1d

    section Basilio
    T06 Pantallas login y registro         :crit, t06, 2026-12-09, 2d
    T10 Formulario añadir vehiculo         :crit, t10, 2026-12-14, 2d
    T11 Pruebas HU-02                      :t11, 2026-12-16, 1d
    T15 Datos coche Basilio                :t15, 2026-12-17, 2d
    T13 Mi garaje y ficha del coche        :crit, t13, 2026-12-21, 2d
    T18 Revisar catalogo                   :t18, 2026-12-23, 1d
    T20 Asistente de sintomas              :crit, t20, 2026-12-29, 2d
    T23 Llamada al analisis                :crit, t23, 2027-01-04, 1d
    T24 Pruebas HU-06                      :t24, 2027-01-05, 1d
    T26 Pantalla de resultado              :crit, t26, 2027-01-08, 2d

    section David
    T07 Autenticacion Firebase Auth        :t07, 2026-12-08, 2d
    T08 Pruebas HU-01                      :t08, 2026-12-11, 1d
    T09 API crear vehiculo                 :t09, 2026-12-14, 2d
    T12 API ver y editar vehiculos         :t12, 2026-12-16, 1d
    T16 Datos coche David                  :t16, 2026-12-17, 2d
    T17 Catalogo y script de carga         :t17, 2026-12-21, 2d
    T14 Pruebas HU-03                      :t14, 2026-12-23, 1d
    T19 API sintomas y testigos            :t19, 2026-12-28, 1d
    T22 Algoritmo de analisis              :t22, 2026-12-29, 2d
    T21 Pruebas HU-05                      :t21, 2027-01-04, 1d
    T25 Reglas de gravedad                 :t25, 2027-01-05, 2d
    T27 Pruebas HU-07                      :crit, t27, 2027-01-12, 1d

    section Integracion y demo
    T28 Integracion y flujo completo       :crit, t28, 2027-01-13, 2d
    T29 Prueba con usuarios reales         :t29, 2027-01-15, 1d
    T30 Despliegue para la demo            :crit, t30, 2027-01-15, 2d

    section Resto del backlog (Should y Could)
    HU-08 HU-09 HU-17 Historial y datos    :s1, 2027-01-19, 5d
    HU-10 HU-11 HU-16 Piezas costes perfil :s2, after s1, 5d
    HU-12 HU-13 Mantenimiento              :s3, after s2, 5d
    HU-14 HU-15 HU-18 Talleres y ajustes   :s4, after s3, 5d

    section Documentacion y defensa
    T31 Memoria parte 1 (Basilio)          :t31, 2027-02-09, 2d
    T32 Memoria parte 2 (David)            :t32, 2027-02-09, 2d
    T33 Manuales de usuario e instalacion  :t33, 2027-02-11, 2d
    T34 Presentacion de la defensa         :crit, t34, 2027-02-15, 2d
    T35 Ensayo y video de la demo          :crit, t35, 2027-02-17, 1d

    section Hitos
    Entrega del Hito 3                     :milestone, m1, 2026-12-12, 0d
    MVP terminado (historias Must)         :milestone, m2, 2027-01-18, 0d
    Entrega final                          :milestone, m3, 2027-02-22, 0d
```

package com.example.autodiag.data

/**
 * Punto único donde se crea el repositorio, para que los ViewModel no dependan
 * de una implementación concreta.
 * TODO: sustituir por Hilt cuando el proyecto crezca.
 */
object ServiceLocator {
    val repositorio: AutoDiagRepository by lazy { FakeAutoDiagRepository() }
}

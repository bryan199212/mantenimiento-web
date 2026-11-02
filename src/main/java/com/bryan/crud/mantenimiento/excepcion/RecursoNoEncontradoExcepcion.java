package com.bryan.crud.mantenimiento.excepcion;

/**
 * EXCEPCIÓN PERSONALIZADA: Recurso no encontrado
 *
 * Se lanza cuando intentamos buscar un registro que no existe.
 * Ejemplo:
 *   - Buscar un motor con id 9999
 *   - Buscar un área con id 1234
 *
 * El GlobalExceptionHandler la capturará y devolverá un HTTP 404.
 */
public class RecursoNoEncontradoExcepcion extends RuntimeException {

    public RecursoNoEncontradoExcepcion(String mensaje) {
        super(mensaje);
    }
}

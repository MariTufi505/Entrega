package com.techlab.articulo.utils;

/**
 * CONSIGNA DE ESTA CLASE
 * ------------------------------------------------------------
 * Esta clase debe encargarse de generar códigos automáticos.
 *
 * Debe manejar por separado:
 * - código de artículos
 * - código de categorías
 *
 * RECOMENDACIÓN
 * ------------------------------------------------------------
 * Hacerla utilitaria:
 * - clase final
 * - constructor privado
 * - atributos static
 * - métodos static
 *
 * MÉTODOS ESPERADOS
 * ------------------------------------------------------------
 * - generarCodigoArticulo()
 * - generarCodigoCategoria()
 *
 * OBJETIVO
 * ------------------------------------------------------------
 * Centralizar la lógica de generación de IDs en un solo lugar.
 */
public final class Secuencias {

    // TODO:

    private static int contadorCategoria = 0;
    private static int contadorArticulo = 0;

    // Crear atributos static para llevar la secuencia.

    private Secuencias() {
    }

    // I mplementar generarCodigoArticulo()
    public static int generarCodigoArticulo(){
        return contadorArticulo++;
    }

    // Implementar generarCodigoCategoria()
    public static int generarCodigoCategoria(){
        return contadorCategoria++;
    }
}

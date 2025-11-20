package util;

import modelo.EntidadBase;

/**
 * Clase utilitaria para demostrar polimorfismo en tiempo de ejecución.
 */
public class POOExplainer {
    public static String descripcionTipo(EntidadBase e) {
        // Polimorfismo: el método getTipo() se resuelve según la clase concreta
        return e.getTipo();
    }
}

package modelo;

/**
 * Clase base que demuestra Abstracción y Herencia.
 * Todas las entidades del sistema extienden EntidadBase.
 */
public abstract class EntidadBase {
    protected int id;

    public EntidadBase() { this.id = -1; }
    public EntidadBase(int id) { this.id = id; }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    // Método abstracto que será implementado por las subclases -> Polimorfismo
    public abstract String getTipo();
}

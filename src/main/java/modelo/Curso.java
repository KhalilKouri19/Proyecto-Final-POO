package modelo;

/**
 * Curso extiende EntidadBase -> demuestra Herencia y Encapsulación.
 */
public class Curso extends EntidadBase {
    private String nombre;
    private String codigo;

    public Curso() { super(); }
    public Curso(int id, String nombre, String codigo) {
        super(id);
        this.nombre = nombre;
        this.codigo = codigo;
    }
    public Curso(String nombre, String codigo) {
        this(-1, nombre, codigo);
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    @Override
    public String getTipo() {
        return "Curso";
    }

    @Override
    public String toString() {
        return id + " - " + nombre + " (" + codigo + ")";
    }
}

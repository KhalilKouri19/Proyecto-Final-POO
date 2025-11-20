package modelo;

/**
 * Estudiante extiende EntidadBase -> demuestra Herencia.
 * Atributos privados con getters/setters -> Encapsulación.
 */
public class Estudiante extends EntidadBase {
    private String nombre;
    private String dni;
    private String email;

    public Estudiante() { super(); }
    public Estudiante(int id, String nombre, String dni, String email) {
        super(id);
        this.nombre = nombre;
        this.dni = dni;
        this.email = email;
    }
    public Estudiante(String nombre, String dni, String email) {
        this(-1, nombre, dni, email);
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String getTipo() {
        return "Estudiante"; // implementación polimórfica
    }

    @Override
    public String toString() {
        return id + " - " + nombre + " (" + dni + ")";
    }
}

package es.studium.practica;

// Clase simple (POJO) para representar una persona
public class Persona {
    private String nombre;

    public Persona() {}
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    @Override
    public String toString() {
        return "      Persona\n      Nombre: " + nombre;
    }
}

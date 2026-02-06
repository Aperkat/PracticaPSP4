package es.studium.practica;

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
package es.studium.practica;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class Habitacion {

    private String nombreHabitacion;
    private Integer pisoHabitacion;
    private Boolean tieneVentana;

    // Aquí está la función de la imagen: Inyección directa del inquilino
    @Autowired
    @Qualifier("inquilino")
    private Persona inquilino;

    public Habitacion() {}

    // Getters y Setters
    public String getNombreHabitacion() { return nombreHabitacion; }
    public void setNombreHabitacion(String nombreHabitacion) { this.nombreHabitacion = nombreHabitacion; }

    public Integer getPisoHabitacion() { return pisoHabitacion; }
    public void setPisoHabitacion(Integer pisoHabitacion) { this.pisoHabitacion = pisoHabitacion; }

    public Boolean getTieneVentana() { return tieneVentana; }
    public void setTieneVentana(Boolean tieneVentana) { this.tieneVentana = tieneVentana; }

    public Persona getInquilino() { return inquilino; }
    public void setInquilino(Persona inquilino) { this.inquilino = inquilino; }

    @Override
    public String toString() {
        return "  Habitación\n" +
               "    Nombre: " + nombreHabitacion + "\n" +
               "    Piso: " + pisoHabitacion + "\n" +
               "    Tiene ventana: " + tieneVentana + "\n" +
               "    Inquilino:\n" + inquilino;
    }
}
package es.studium.practica;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("casa1")
public class Casa {

    /*
     * SE UTILIZA @VALUE PARA ASIGNAR EL VALOR DE NOMBRE A LA CASA
     * DESDE EL ARCHIVO EXTERNO PROPIEDADES.
     * LO HAGO ASÍ PORQUE ESTE SERÁ EL VALOR POR DEFECTO DE CASA.
     */
    @Value("${nombre.casa}")
    private String nombreCasa;

    /*
     * SE UTILIZA @AUTOWIRED PARA INYECTAR AUTOMÁTICAMENTE LA LISTA DE HABITACIONES
     * DEFINIDA COMO BEAN EN EL CONTENEDOR DE SPRING.
     * * @QUALIFIER INDICA QUÉ BEAN CONCRETO DEBE INYECTARSE.
     */
    @Autowired
    @Qualifier("habitacionesCasa")
    private List<Habitacion> habitaciones;

    /*
     * SE INYECTA EL BEAN DE TIPO PERSONA QUE ACTUARÁ COMO *PROPIETARIO* DE LA CASA
     */
    @Autowired
    @Qualifier("propietarioPersona") // Necesario para distinguir entre inquilino y propietario
    private Persona propietario;

    public Casa() {
        nombreCasa = "";
    }

    // Getters y Setters
    public String getNombreCasa() { return nombreCasa; }
    public void setNombreCasa(String nombreCasa) { this.nombreCasa = nombreCasa; }

    public List<Habitacion> getHabitaciones() { return habitaciones; }
    public void setHabitaciones(List<Habitacion> habitaciones) { this.habitaciones = habitaciones; }

    public Persona getPropietario() { return propietario; }
    public void setPropietario(Persona propietario) { this.propietario = propietario; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Casa\n");
        sb.append("  Nombre: ").append(nombreCasa).append("\n");
        sb.append("  Propietario:\n").append(propietario).append("\n");
        sb.append("  Habitaciones:\n    [\n");
        for (int i = 0; i < habitaciones.size(); i++) {
            sb.append(habitaciones.get(i));
            if (i < habitaciones.size() - 1) sb.append(",\n");
        }
        sb.append("]");
        return sb.toString();
    }
}
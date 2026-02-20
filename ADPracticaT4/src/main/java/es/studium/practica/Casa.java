package es.studium.practica;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

// Registra esta clase como un Bean en Spring con el ID "casa1"
@Component("casa1")
public class Casa {

    // Inyecta el valor definido en el archivo de propiedades externo (nombre.casa)
    @Value("${nombre.casa}")
    private String nombreCasa;

    // Inyecta automáticamente la lista de habitaciones
    @Autowired
    // Especifica exactamente qué bean de la configuración (XML) debe usarse aquí
    @Qualifier("habitacionesCasa")
    private List<Habitacion> habitaciones;

    // Inyecta el bean 'propietarioPersona' como dueño de la casa
    @Autowired
    @Qualifier("propietarioPersona") 
    private Persona propietario;

    public Casa() {
        nombreCasa = "";
    }

    // Métodos de acceso a los atributos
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
	
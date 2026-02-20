package es.studium.practica;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Principal {
    public static void main(String[] args) {
        // Carga el contenedor de Spring leyendo la configuración del XML
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
        
        // Solicita al contenedor el objeto 'casa1' totalmente construido
        Casa casa = context.getBean("casa1", Casa.class);
        
        // Muestra el objeto y sus dependencias en consola
        System.out.println(casa);
        
        // Cierra el contexto para liberar recursos
        context.close();
    }
}


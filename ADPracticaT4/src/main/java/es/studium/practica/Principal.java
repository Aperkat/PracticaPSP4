package es.studium.practica;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Principal {
    public static void main(String[] args) {
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
        Casa casa = context.getBean("casa1", Casa.class);
        System.out.println(casa);
        context.close();
    }
} 
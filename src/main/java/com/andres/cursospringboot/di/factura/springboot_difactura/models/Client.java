package com.andres.cursospringboot.di.factura.springboot_difactura.models;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Client {

    @Value("${client.name}") 
    private String name;

    @Value("${client.lastname}")
    private String lastname;
    
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getLastname() {
        return lastname;
    }
    public void setLastname(String lastname) {
        this.lastname = lastname;
    }
}

/*
 * Hemos usado la anotacion @Value para poder acceder a los textos presentes en el archivo
 * data.properties. 
 * NOTA: Recordar que este archivo hay que linkarlo a la aplicación con una clase de configuración
 * que en este caso es AppConfig
 */
package com.andres.cursospringboot.di.factura.springboot_difactura;

import java.util.Arrays;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
//import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.PropertySource;

import com.andres.cursospringboot.di.factura.springboot_difactura.models.Item;
import com.andres.cursospringboot.di.factura.springboot_difactura.models.Product;

@Configuration
@PropertySource(value="classpath:data.properties", encoding="UTF8")
public class AppConfig {

    @Bean
    List<Item> itemsInvoice(){
        Product p1 = new Product("Camara de fotos", 888);
        Product p2 = new Product("Bicicleta", 9000);
        
        return Arrays.asList(new Item(p1, 2), new Item(p2, 4));
    }

    @Bean
    //@Primary
    List<Item> itemsInvoiceOficina(){
        Product p1 = new Product("Monitor Asus", 500);
        Product p2 = new Product("Teclado", 60);
        Product p3 = new Product("Ratón", 10);
        Product p4 = new Product("Escritorio", 600);
        
        return Arrays.asList(
            new Item(p1, 4), 
            new Item(p2, 5),
            new Item(p3, 3),
            new Item(p4, 10)
            );
    }

}
 /*
  * Esta clase de configuracion se ha creado para añadir el archivo de propiedades data.properties
  * que contiene informacion sobre textos
  *
  * Tambien se ha usado para crear el Bean, es un metodo que devolvera una lista de items 
  * de la factura. Se crea aqui para poder inyectarlo
  */

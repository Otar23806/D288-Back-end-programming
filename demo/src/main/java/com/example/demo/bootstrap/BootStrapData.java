package com.example.demo.bootstrap;

import com.example.demo.dao.DivisionRepository;
import com.example.demo.entities.Customer;
import com.example.demo.dao.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class BootStrapData implements CommandLineRunner {

    private final CustomerRepository customerRepository;
    private final DivisionRepository divisionRepository;

    public BootStrapData(CustomerRepository customerRepository, DivisionRepository divisionRepository){
        this.customerRepository = customerRepository;
        this.divisionRepository = divisionRepository;
    }


    @Override
    public void run(String... args) throws Exception {
        Customer eric = new Customer();
        eric.setFirstName("Eric");
        eric.setLastName("Evans");
        eric.setAddress("123 Norad Drive");
        eric.setPostal_code("80907");
        eric.setPhone("2813002645");

        Customer julius = new Customer();
        julius.setFirstName("Julius");
        julius.setLastName("Smith");
        julius.setAddress("508 bird lane");
        julius.setPostal_code("80917");
        julius.setPhone("2815469875");

        Customer steve = new Customer();
        steve.setFirstName("Steve");
        steve.setLastName("Aoki");
        steve.setAddress("367 five fingers road");
        steve.setPostal_code("80978");
        steve.setPhone("2816654477");


        Customer guy = new Customer();
        guy.setFirstName("guy");
        guy.setLastName("fieri");
        guy.setAddress("123 food ave");
        guy.setPostal_code("80905");
        guy.setPhone("2815446987");

        Customer nick = new Customer();
        nick.setFirstName("Nick");
        nick.setLastName("Cannon");
        nick.setAddress("255 Rapper lane");
        nick.setPostal_code("80069");
        nick.setPhone("2813655544");

        customerRepository.save(eric);
        customerRepository.save(julius);
        customerRepository.save(steve);
        customerRepository.save(guy);
        customerRepository.save(nick);
    }

}
package com.example.webdev2.runner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class PetSmokeTestRunner implements CommandLineRunner {
@Override
public void run(String... args) {
System.out.println("MyPetCare Week 8 - Pet App is running OK!");
}
}
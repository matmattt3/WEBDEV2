package com.example.webdev2.runner;

import com.example.webdev2.model.Product;
import com.example.webdev2.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartReportRunner implements CommandLineRunner {

private final ProductRepository productRepository;

public StartReportRunner(ProductRepository productRepository) {
this.productRepository = productRepository;
}

@Override
public void run(String... args) {
System.out.println("=== Product Report ===");
for (Product p : productRepository.findAll()) {
System.out.println(p.getName() + " - " + p.getPrice());
}
}
}

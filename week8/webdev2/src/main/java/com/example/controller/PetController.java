package com.example.controller;

import com.example.webdev2.entity.Pet;
import com.example.webdev2.service.PetService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/pets")
public class PetController {
private final PetService service;
public PetController(PetService service) { this.service = service; }

@GetMapping
public List<Pet> getAll() { return service.getAllPets(); }

@PostMapping
public Pet addPet(@RequestBody Pet pet) { return service.savePet(pet); }

@GetMapping("/{id}")
public Pet getOne(@PathVariable Long id) { return service.getPetById(id); }

@DeleteMapping("/{id}")
public void delete(@PathVariable Long id) { service.deletePet(id); }
}

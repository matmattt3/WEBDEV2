package com.example.webdev2.service;

package com.example.webdev2.service;
import com.example.webdev2.entity.Pet;
import com.example.webdev2.repository.PetRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PetService {
private final PetRepository repo;
public PetService(PetRepository repo) { this.repo = repo; }

public List<Pet> getAllPets() { return repo.findAll(); }
public Pet savePet(Pet pet) { return repo.save(pet); }
public Pet getPetById(Long id) { return repo.findById(id).orElse(null); }
public void deletePet(Long id) { repo.deleteById(id); }
}

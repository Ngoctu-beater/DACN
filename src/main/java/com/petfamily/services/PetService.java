package com.petfamily.services;

import com.petfamily.models.Pet;
import com.petfamily.models.PetType;
import com.petfamily.repository.PetRepository;
import com.petfamily.repository.PetTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PetService {
    @Autowired
    private PetRepository petRepository;

    @Autowired
    private PetTypeRepository petTypeRepository;

    public Page<Pet> getPetsPaginated(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());
        return petRepository.findAll(pageable);
    }

    public Page<Pet> getPetsByTypeIdPaginated(int typeId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return petRepository.findByTypeId(typeId, pageable);
    }

    public List<Pet> getLatestPets() {
        return petRepository.findTop4ByOrderByIdDesc();
    }

    public Pet getPetById(Integer id) {
        return petRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy thú cưng với ID: " + id));
    }

    public Pet getById(Integer id)
    {
        return petRepository.findById(id).get();
    }

    public List<PetType> getAllPetTypes() {
        return petTypeRepository.findAll();
    }

    public void save(Pet pet) {
        petRepository.save(pet);
    }

    public void update(Pet pet) {
        petRepository.save(pet);
    }

    public void deleteById(Integer id) {
        petRepository.deleteById(id);
    }

    public Page<Pet> searchPaginated(String keyword, int page, int size) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return petRepository.findAll(PageRequest.of(page, size));
        }
        return petRepository.findByNameContainingIgnoreCase(keyword, PageRequest.of(page, size));
    }
}

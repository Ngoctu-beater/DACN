package com.petfamily.repository;

import com.petfamily.models.Pet;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PetRepository extends JpaRepository<Pet, Integer> {
    Page<Pet> findByTypeId(int typeId, Pageable pageable);
    List<Pet> findTop4ByOrderByIdDesc();
    Page<Pet> findByNameContainingIgnoreCase(String keyword, Pageable pageable);
}

package com.petfamily.repository;

import com.petfamily.models.Cart;
import com.petfamily.models.CartDetail;
import com.petfamily.models.Pet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartDetailRepository extends JpaRepository<CartDetail, Integer> {
    Optional<CartDetail> findByCartAndPet(Cart cart, Pet pet);
}

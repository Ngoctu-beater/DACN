package com.petfamily.services;

import com.petfamily.DTO.Item;
import com.petfamily.models.Pet;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CartService {

    public List<Item> addCart(Pet pet, int quantity, List<Item> items) {
        var find = false;
        for (Item item : items) {
            if (item.getId().equals(pet.getId())) {
                item.setQuantity(item.getQuantity() + 1);
                item.setTotal(item.getPrice() * item.getQuantity());
                find = true;
                break;
            }
        }
        if (!find) {
            items.add(new Item(pet, quantity));
        }
        return items;
    }

    public void updateCart(List<Item> items, Integer petId, Integer quantity) {
        if (items != null) {
            for (Item item : items) {
                if (item.getId().equals(petId)) {
                    item.setQuantity(quantity);
                    item.setTotal(item.getPrice() * quantity);
                    break;
                }
            }
        }
    }

    public void removeFromCart(List<Item> items, Integer petId) {
        if (items != null) {
            items.removeIf(item -> item.getId().equals(petId));
        }
    }
}

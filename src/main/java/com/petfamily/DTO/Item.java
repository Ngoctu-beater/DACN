package com.petfamily.DTO;

import com.petfamily.models.Pet;

public class Item {
    private Integer id;
    private String name;
    private float price;
    private String image;
    private int quantity;
    private float total;

    public Item() {}

    // Constructor mặc định khi quantity = 1
    public Item(Pet pet) {
        this(pet, 1);
    }

    // Constructor có quantity
    public Item(Pet pet, int quantity) {
        this.id = pet.getId();
        this.name = pet.getName();
        this.price = pet.getPrice();
        this.image = pet.getImage();
        this.quantity = quantity;
        this.total = pet.getPrice() * quantity;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
        this.total = this.price * quantity; // update lại total luôn
    }

    public float getTotal() {
        return total;
    }

    public void setTotal(float total) {
        this.total = total;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }
}

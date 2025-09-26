package com.petfamily.models;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "cartdetails")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cartdetail_id")
    private Integer cartDetailId;

    @ManyToOne
    @JoinColumn(name = "pet_id", nullable = false)
    private Pet pet;

    @ManyToOne
    @JoinColumn(name = "cart_id", nullable = false)
    private Cart cart;

    @Column(name = "quantity_to_buy", nullable = false)
    private Integer quantityToBuy;

    @Column(name = "price_at_add", nullable = false, precision = 15, scale = 0)
    private BigDecimal priceAtAdd;

    @Column(name = "added_at", insertable = false, updatable = false)
    private LocalDateTime addedAt;
}

package com.petfamily.models;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "pets")
public class Pet implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pet_id")
    private Integer id;

    @Column(name = "pet_name")
    private String name;

    @Column(name = "price")
    private float price;

    @Column(name = "age")
    private String age;

    @Enumerated(EnumType.STRING)
    @Column(name = "gender", columnDefinition = "ENUM('Đực', 'Cái')")
    private Gender gender;

    @Column(name = "color")
    private String color;

    @Column(name = "origin")
    private String origin;

    @Column(name = "health")
    private String health;

    @Column(name = "characteristics", columnDefinition = "TEXT")
    private String characteristics;

    @Column(name = "image")
    private String image;

    @ManyToOne
    @JoinColumn(name = "type_id", referencedColumnName = "id")
    private PetType type;

    // Enum cho giới tính
    public enum Gender {
        Đực, Cái
    }
}

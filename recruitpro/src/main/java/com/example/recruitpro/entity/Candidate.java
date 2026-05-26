package com.recruitpro.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "candidates")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Candidate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String fullName;

    private String email;

    private Integer age;

    private Integer yearsOfExperience;

    // ========== THÊM 2 TRƯỜNG MỚI ==========
    @Column(length = 500)
    private String address;

    @Column(length = 200)
    private String bio;
    // ======================================
}
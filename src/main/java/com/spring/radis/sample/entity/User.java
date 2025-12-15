package com.spring.radis.sample.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.io.Serializable;

import java.util.UUID;

@Entity
@Table(name = "users")
@Data
public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(updatable = false, nullable = false)
    private UUID id;

    private String name;
    private String email;
}
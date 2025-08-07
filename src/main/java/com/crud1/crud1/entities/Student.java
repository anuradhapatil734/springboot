package com.crud1.crud1.entities;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name ="Student")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String studentName;
    private String address;
    private String email;
    private String password;
}

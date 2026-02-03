package com.example.Toda.Entity;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "_jwt")
public class JWTEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;
    @Column(length = 64, nullable = false)
    String token;
    @OneToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    UserEntity user;
    Date created_at;
    Date expiration_date;
}

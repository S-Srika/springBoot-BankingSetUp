package com.company.indianVOne.user.entity;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@Entity
@Data
@NoArgsConstructor
@Table(name = "users")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "username", unique = true)
    @NonNull
    private String userName;

    @Column(name = "password")
    @NonNull
    private String password;

    @Column(name = "email", unique = true)
    private String email;

    @Column(name = "role_id")
    @NonNull
    private Integer roleId;
}
/*
id INT auto_increment primary key,
username varchar(100) Unique not NULL,
password varchar(255) NOT NULL,
email varchar(150) unique,
role_id int not null,*/

package com.example.crud.model;

import javax.annotation.processing.Generated;

import jakarta.persistence.*;

@Entity
public class Persona {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;

    //GYS
    public Long getId(){return id;}
    public void setId(Long id){this.id = id;}
    public String setNombre(){return nombre;}
}

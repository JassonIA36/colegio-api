package com.example.jasson;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;

@Entity
public class Materia extends PanacheEntity {
    public String nombre;

    @ManyToOne
    public Profesor profesor;
}

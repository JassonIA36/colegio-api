package com.example.jasson;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;

@Entity
public class Nota extends PanacheEntity {
    public Double valor;

    @ManyToOne
    public Alumno alumno;

    @ManyToOne
    public Materia materia;
}
                                                                                                                                        
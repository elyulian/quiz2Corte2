package com.example.QuizCorte2.Model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

@Entity
@Data
public class Entrenador {

    @Id
    @Column(name = "id_entrenador")
    private Long id_entrenador;
    @Column(name = "nombre", length = 100, nullable = false)
    private String nombre;
    @Column(name = "especialidad", length = 100)
    private String especialidad;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_equipo", nullable = false)
    @ToString.Exclude
    private Equipo equipo;
}

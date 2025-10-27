package com.example.QuizCorte2.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Entity
@Data
public class Equipo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_equipo")
    private Long id_equipo;
    @Column(name = "nombre", length = 100, nullable = false)
    private String nombre;
    @Column(name = "ciudad", length = 100, nullable = false)
    private String ciudad;
    @Column(name = "fundacion")
    private String fundacion;

    @OneToMany(mappedBy = "equipo", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @ToString.Exclude
    @JsonIgnore
    private List<Jugador> jugadores;
}

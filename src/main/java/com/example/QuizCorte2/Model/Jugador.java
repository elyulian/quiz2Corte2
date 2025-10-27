package com.example.QuizCorte2.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

@Entity
@Data
public class Jugador {
    @Id
    @Column(name = "id_jugador")
    private Long id_jugador;
    @Column(name = "nombre", length = 100)
    private String nombre;
    @Column(name = "posicion", length = 50)
    private String posicion;
    @Column(name = "dorsal", nullable = false)
    private Long dorsal;
    @Column(name = "fecha_nac")
    private String fechaNac;
    @Column(name = "nacionalidad", length = 100)
    private String nacionalidad;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_equipo", nullable = false)
    @ToString.Exclude
    @JsonIgnore
    private Equipo equipo;

}

package com.example.QuizCorte2.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

@Entity
@Data
public class Partido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_partido")
    private Long id_partido;
    @Column(name = "fecha")
    private String fecha;
    @Column(name = "estadio", length = 100, nullable = false)
    private String estadio;
    @Column(name = "goles_local")
    private Long goles_local;
    @Column(name = "goles_visitante")
    private Long goles_visitante;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "equipo_local", nullable = false)
    @ToString.Exclude
    @JsonIgnore
    private Equipo equipoLocal;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "equipo_visita", nullable = false)
    @JsonIgnore
    @ToString.Exclude
    private Equipo equipoVisita;

}

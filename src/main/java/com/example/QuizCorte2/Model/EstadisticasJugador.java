package com.example.QuizCorte2.Model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

@Entity
@Data
public class EstadisticasJugador {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_estadistica")
    private Long idEstadistica;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_jugador", nullable = false)
    @ToString.Exclude
    private Jugador jugador;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_partido", nullable = false)
    @ToString.Exclude
    private Partido partido;

    @Column(name = "minutos_jugados")
    private Long minutosJugados;

    @Column(name = "goles")
    private Long goles;

    @Column(name = "asistencias")
    private Long asistencias;

    @Column(name = "tarjetas_amarillas")
    private Long tarjetasAmarillas;

    @Column(name = "tarjetas_rojas")
    private Long tarjetasRojas;
}

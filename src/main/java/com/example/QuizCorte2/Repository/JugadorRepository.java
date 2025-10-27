package com.example.QuizCorte2.Repository;

import com.example.QuizCorte2.Model.Jugador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JugadorRepository extends JpaRepository<Jugador, Long> {

    @Query(
            value = "SELECT * FROM jugador WHERE id_equipo = :idEquipo",
            nativeQuery = true
    )
    List<Jugador> jugadoresPorEquipo(@Param("idEquipo") Long idEquipo);

    @Query("SELECT j FROM Jugador j WHERE j.equipo.nombre = :nombreEquipo")
    List<Jugador> findByEquipo(@Param("nombreEquipo") String nombreEquipo);

    @Query("""
        SELECT j FROM Jugador j 
        JOIN EstadisticasJugador e ON j.id_jugador = e.jugador.id_jugador
        GROUP BY j
        HAVING SUM(e.goles) > :minGoles
        """)
    List<Jugador> findJugadoresConMasDe(@Param("minGoles") Long minGoles);


}

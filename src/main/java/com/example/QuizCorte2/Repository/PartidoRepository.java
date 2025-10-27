package com.example.QuizCorte2.Repository;

import com.example.QuizCorte2.Model.Partido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PartidoRepository extends JpaRepository<Partido, Long> {
    @Query("""
        SELECT e.nombre, SUM(
            CASE 
                WHEN p.equipoLocal.id_equipo = e.id_equipo THEN p.goles_local
                WHEN p.equipoVisita.id_equipo = e.id_equipo THEN p.goles_visitante
                ELSE 0
            END
        )
        FROM Equipo e
        JOIN Partido p ON e.id_equipo IN (p.equipoLocal.id_equipo, p.equipoVisita.id_equipo)
        WHERE e.id_equipo = :idEquipo
        GROUP BY e.id_equipo, e.nombre
        """)
    List<Object[]> totalGolesPorEquipo(@Param("idEquipo") Long idEquipo);

    // 4️⃣ Resultados de todos los partidos
    @Query("""
        SELECT p.equipoLocal.nombre, p.equipoVisita.nombre, p.goles_local, p.goles_visitante, p.estadio, p.fecha 
        FROM Partido p
        ORDER BY p.fecha
        """)
    List<Object[]> resultadosPartidos();
}

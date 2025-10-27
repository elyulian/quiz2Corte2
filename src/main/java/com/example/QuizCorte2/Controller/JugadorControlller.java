package com.example.QuizCorte2.Controller;

import com.example.QuizCorte2.Model.Entrenador;
import com.example.QuizCorte2.Model.Jugador;
import com.example.QuizCorte2.Service.EntrenadorService;
import com.example.QuizCorte2.Service.JugadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jugador")
public class JugadorControlller {
    @Autowired
    public JugadorService jugadorService;

    @PostMapping("/guardar")
    public ResponseEntity<Jugador> crear(@RequestBody Jugador jugador) {
        jugadorService.guardar(jugador);
        return ResponseEntity.created(null).body(jugador);
    }

    @GetMapping("/listar")
    public List<Jugador> obtenerTodos() {
        return jugadorService.listar();
    }

    @GetMapping("/listar/{idEquipo}")
    public List<Jugador> obtenerTodos(@PathVariable Long idEquipo) {
        return jugadorService.jugadoresPorEquipo(idEquipo);
    }
    @GetMapping("/goles/minimo/{minGoles}")
    public List<Jugador> jugadorTantosGoles(@PathVariable Long minGoles) {
        return jugadorService.jugadorTantosGoles(minGoles);
    }
}

package com.example.QuizCorte2.Controller;

import com.example.QuizCorte2.Model.Jugador;
import com.example.QuizCorte2.Model.Partido;
import com.example.QuizCorte2.Service.PartidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/partido")
public class PartidoController {

    @Autowired
    public PartidoService partidoService;

    @PostMapping("/guardar")
    public ResponseEntity<Partido> crear(@RequestBody Partido partido) {
        partidoService.guardar(partido);
        return ResponseEntity.created(null).body(partido);
    }

    @GetMapping("/listar")
    public List<Partido> obtenerTodos() {
        return partidoService.listar();
    }

    @GetMapping("/goles/equipo/{idEquipo}")
    public ResponseEntity<List<Object[]> > getTotalGolesPorEquipo(@PathVariable Long idEquipo) {
        return ResponseEntity.ok(partidoService.totalGolesPorEquipo(idEquipo));
    }
    @GetMapping("/resultados")
    public List<Object[]> resultadosPartidos() {
        return partidoService.resultadosPartidos();
    }
}

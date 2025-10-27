package com.example.QuizCorte2.Controller;

import com.example.QuizCorte2.Model.Equipo;
import com.example.QuizCorte2.Model.Jugador;
import com.example.QuizCorte2.Service.EquipoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipo")
public class EquipoController {

    @Autowired
    public EquipoService equipoService;

    @PostMapping("/guardar")
    public ResponseEntity<Equipo> crear(@RequestBody Equipo equipo) {
        equipoService.guardar(equipo);
        return ResponseEntity.created(null).body(equipo);
    }

    @GetMapping("/listar")
    public List<Equipo> obtenerTodos() {
        return equipoService.listar();
    }
}

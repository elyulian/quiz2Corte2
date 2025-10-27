package com.example.QuizCorte2.Controller;

import com.example.QuizCorte2.Model.Entrenador;
import com.example.QuizCorte2.Model.Partido;
import com.example.QuizCorte2.Service.EntrenadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/entrenador")
public class EntrenadorController {
    @Autowired
    public EntrenadorService entrenadorService;

    @PostMapping("/guardar")
    public ResponseEntity<Entrenador> crear(@RequestBody Entrenador entrenador){
        entrenadorService.guardar(entrenador);
        return ResponseEntity.created(null).body(entrenador);
    }

    @GetMapping("/listar")
    public List<Entrenador> obtenerTodos() {
        return entrenadorService.listar();
    }
}

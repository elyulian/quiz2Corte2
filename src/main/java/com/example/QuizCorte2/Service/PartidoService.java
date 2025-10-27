package com.example.QuizCorte2.Service;

import com.example.QuizCorte2.Model.Partido;
import com.example.QuizCorte2.Repository.PartidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PartidoService {
    @Autowired
    public PartidoRepository partidoRepository;

    public Partido guardar(Partido partido) {
        return partidoRepository.save(partido);
    }

    public List<Partido> listar() {
        return partidoRepository.findAll();
    }

    public Optional<Partido> obtenerPorId(Long id) {
        return partidoRepository.findById(id);
    }

    public List<Object[]> totalGolesPorEquipo(Long idEquipo) {
        return partidoRepository.totalGolesPorEquipo(idEquipo);
    }
    public List<Object[]> resultadosPartidos() {
        return partidoRepository.resultadosPartidos();
    }

}

package com.example.QuizCorte2.Service;

import com.example.QuizCorte2.Model.Entrenador;
import com.example.QuizCorte2.Model.Jugador;
import com.example.QuizCorte2.Repository.JugadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JugadorService {

    @Autowired // se utiliza para hacer una inyeccion
    public JugadorRepository jugadorRepository;

    public Jugador guardar(Jugador jugador) {
        return jugadorRepository.save(jugador);
    }

    //Metodo para listar
    public List<Jugador> listar() {
        return jugadorRepository.findAll();
    }
    public Optional<Jugador> obtenerPorId(Long id) {
        return jugadorRepository.findById(id);
    }
    public List<Jugador> jugadoresPorEquipo(Long idEquipo) {
        return jugadorRepository.jugadoresPorEquipo(idEquipo);
    }
    public List<Jugador> jugadorTantosGoles(Long minGoles) {
        return jugadorRepository.findJugadoresConMasDe(minGoles);
    }
}

package com.example.QuizCorte2.Service;

import com.example.QuizCorte2.Model.EstadisticasJugador;
import com.example.QuizCorte2.Repository.EstadisticasJugadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstadisticasJugadorService {
    @Autowired // se utiliza para hacer una inyeccion
    public EstadisticasJugadorRepository estadisticasJugadorRepository;

//    public EstadisticasJugadorRepository guardar(EstadisticasJugador estadisticasJugador) {
//        return estadisticasJugadorRepository.save(estadisticasJugador);
//    }

    //Metodo para listar
    public List<EstadisticasJugador> listar() {
        return estadisticasJugadorRepository.findAll();
    }
}

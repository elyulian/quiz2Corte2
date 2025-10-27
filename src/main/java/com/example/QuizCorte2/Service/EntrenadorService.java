package com.example.QuizCorte2.Service;

import com.example.QuizCorte2.Model.Entrenador;
import com.example.QuizCorte2.Repository.EntrenadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EntrenadorService {
    @Autowired // se utiliza para hacer una inyeccion
    public EntrenadorRepository entrenadorRepository;

    public Entrenador guardar(Entrenador entrenador) {
        return entrenadorRepository.save(entrenador);
    }

    //Metodo para listar
    public List<Entrenador> listar() {
        return entrenadorRepository.findAll();
    }

    public Optional<Entrenador> obtenerPorId(Long id) {
        return entrenadorRepository.findById(id);
    }
}

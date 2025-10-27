package com.example.QuizCorte2.Service;

import com.example.QuizCorte2.Model.Entrenador;
import com.example.QuizCorte2.Model.Equipo;
import com.example.QuizCorte2.Repository.EntrenadorRepository;
import com.example.QuizCorte2.Repository.EquipoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EquipoService {
    @Autowired // se utiliza para hacer una inyeccion
    public EquipoRepository equipoRepository;

    public Equipo guardar(Equipo equipo) {
        return equipoRepository.save(equipo);
    }

    //Metodo para listar
    public List<Equipo> listar() {
        return equipoRepository.findAll();
    }
    public Optional<Equipo> obtenerPorId(Long id) {
        return equipoRepository.findById(id);
    }

}

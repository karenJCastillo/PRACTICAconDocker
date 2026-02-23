package com.example.demo.Service;

import com.example.demo.Model.Estudiante;
import com.example.demo.Repository.EstudianteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service


public class EstudianteServiceIMP implements  EstudianteService{

    private  final EstudianteRepository  estudianteRepository; //servicio inyectado

    public EstudianteServiceIMP(EstudianteRepository estudianteRepository) { //con este constructor se une el servicio con el repositorio
        this.estudianteRepository = estudianteRepository;
    }


    @Override
    public List<Estudiante> listar() {
        return estudianteRepository.findAll(); //traer toda la lista de la base de datos
    }

    @Override
    public Estudiante guardar(Estudiante estudiante) {
        return estudianteRepository.save(estudiante); // guardar los estudiantes que lleguen
    }


}

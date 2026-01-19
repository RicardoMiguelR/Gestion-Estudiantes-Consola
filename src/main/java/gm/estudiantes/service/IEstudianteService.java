package gm.estudiantes.service;

import gm.estudiantes.model.Estudiante;

import java.util.List;

public interface IEstudianteService {
    public List<Estudiante> listarEstudiantes();

    public Estudiante buscarEstudiantePorId(Integer idEstudiante);

    public void guardarEstudiante(Estudiante estudiante);

    public void eliminarEstudiante(Estudiante estudiante);
}

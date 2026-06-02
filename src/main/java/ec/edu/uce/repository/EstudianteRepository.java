package ec.edu.uce.repository;

import java.util.List;

import ec.edu.uce.domain.model.Estudiante;

public interface EstudianteRepository {
    public void crearEstudiante(Estudiante estudiante);
    public Estudiante seleccionarPorId(Integer id);
    public void actualizar(Estudiante estudiante);
    public void eliminar(Integer id);

    public List<Estudiante> seleccionarTodosCriteria();
    public List<Estudiante> seleccionarPorNombreCriteria(String nombre);
    public List<Estudiante> seleccionarDinamicoCriteria(String nombre, String apellido);
    


}

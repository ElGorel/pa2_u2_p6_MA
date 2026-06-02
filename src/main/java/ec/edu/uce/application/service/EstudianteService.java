package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

//Programaremos todos los casos de uso del estudiante
//es decir, toda la logica de negocio
@ApplicationScoped
public class EstudianteService {

    @Inject
    private EstudianteRepository estudianteRepository;
    
    public void guardarEstudiante(Estudiante estudiante){
        this.estudianteRepository.crearEstudiante(estudiante);
    }

    public Estudiante buscarEstudiante(Integer id){
        return this.estudianteRepository.seleccionarPorId(id);
    }

    public void actualizarEstudiante(Estudiante estudiante){
        this.estudianteRepository.actualizar(estudiante);
    }

    public void eliminarEstudiante(Integer id){
        this.estudianteRepository.eliminar(id);
    }

    public void seleccionarTodosCriteria(){

        this.estudianteRepository.seleccionarTodosCriteria();
        System.out.println("Consulta de todos por Criteria Query:");
    }

    public void seleccionarPorNombreCriteria(String nombre){

        this.estudianteRepository.seleccionarPorNombreCriteria(nombre);
        System.out.println("Profesores con el nombre: " + nombre);
    }

    public void seleccionarDinamicoCriteria(String nombre, String apellido){

        this.estudianteRepository.seleccionarDinamicoCriteria(nombre, apellido);
        System.out.println("Profesores con el nombre: " + nombre + apellido);


    }


}


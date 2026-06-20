package ec.edu.uce;

import ec.edu.uce.application.service.AlumnoService;
import ec.edu.uce.application.service.MateriaService;
import ec.edu.uce.domain.model.Alumno;
import ec.edu.uce.domain.model.Materia;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@QuarkusMain
public class Main {

    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        AlumnoService alumnoService;
        @Inject
        MateriaService materiaService;
        

        @Inject
        EntityManager em;

        @Override
        public int run(String... args) {

            System.out.println("inicio del programa");

            //Alumno que tomo 2 materias

            //Alumno a1 = new Alumno();
           // a1.setNombre("Marco");

            //Materia m1 = new Materia();

           // m1.setNombre("Av2");
           // m1.setNumeroCreditos(4);

           // Materia m2 = new Materia();

           // m2.setNombre("PWeb");
           // m2.setNumeroCreditos(6);

           // List<Materia> listaMaterias = List.of(m1,m2);

           // a1.setMaterias(listaMaterias);

           // alumnoService.registrarAlumno(a1);

           // Materia m3 = new Materia();

           // m3.setNombre("Distribuida");
           // m3.setNumeroCreditos(8);

           // Alumno a2 = new Alumno();
            //a2.setNombre("Jorge");
            //a2.setMaterias(List.of(m3));

            //Alumno a3 = new Alumno();
           // a3.setNombre("Camilo");
           // a3.setMaterias(List.of(m3));

            //m3.setAlumnos(List.of(a2,a3));

            //materiaService.registrarMateria(m3);


            Materia materias= materiaService.consultarMateria(1);

            System.out.println("Materia consultada: " + materias.getNombre());
            System.out.println("--- Lista de Estudiantes Inscritos ---");

            // 2. Obtienes la lista de alumnos de esa materia y los recorres
            if (materias.getAlumnos() != null && !materias.getAlumnos().isEmpty()) {
    
                // Opción A: Usando un bucle for-each tradicional
                for (Alumno alu : materias.getAlumnos()) {
                 System.out.println("- " + alu.getNombre());
                }
    
            } else {
                System.out.println("No hay estudiantes registrados en esta materia.");
            }
            
            // 1. Buscas al alumno por su ID (ejemplo: ID 1)
            Alumno alu = alumnoService.consultarAlumno(1); 

            System.out.println("Alumno consultado: " + alu.getNombre());
            System.out.println("--- Lista de Materias Inscritas ---");

            // 2. Obtienes la lista de materias de ese alumno y las recorres
            if (alu.getMaterias() != null && !alu.getMaterias().isEmpty()) {
    
                // Usamos un bucle for-each tradicional para listar cada materia
                for (Materia mat : alu.getMaterias()) {
                    System.out.println("- " + mat.getNombre() + " (" + mat.getNumeroCreditos() + " créditos)");
                }
    
            } else {
                System.out.println("Este alumno no tiene materias registradas.");
            }



            return 0;
        }
    }
}

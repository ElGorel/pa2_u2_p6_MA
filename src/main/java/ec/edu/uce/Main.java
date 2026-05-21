package ec.edu.uce;
import java.time.LocalDate;

import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.domain.model.Estudiante;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;


@QuarkusMain
public class Main {

    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }

    
    public static class App implements QuarkusApplication {
            
        @Inject
            private EstudianteService estudianteService;



        @Override
        public int run(String... args) {
            
            System.out.println("Conexion a base de datos");

            Estudiante estudiante2 = new Estudiante();
            estudiante2.setNombre("Juan");
            estudiante2.setApellido("Andrade");
            estudiante2.setGenero("M");
            estudiante2.setFechaNacimiento(LocalDate.of(2000, 07, 07));

            this.estudianteService.guardar(estudiante2);

            this.estudianteService.buscar(4);
            //estudiante.setNombre("Carlo");

            //this.estudianteService.actualizar(estudiante);

            return 0;
        }
    }
}
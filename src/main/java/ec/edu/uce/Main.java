package ec.edu.uce;
 
import java.time.LocalDate;
 
import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.domain.model.Estudiante;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
 
@QuarkusMain
public class Main {
 
    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }
 
    public static class App implements QuarkusApplication {
 
        @Inject
        private EstudianteService estudianteService;
 
        @Inject
        EntityManager em;
 
        @Override
        @Transactional
        public int run(String... args) {
 
            //em.createNativeQuery("TRUNCATE TABLE estudiante RESTART IDENTITY CASCADE").executeUpdate();
            //System.out.println("Tabla limpiada y secuencia reiniciada a 1.");
            System.out.println("Conexion a base de datos exitosa");
            Estudiante estudiante = new Estudiante();
            estudiante.setNombre("Marco");
            estudiante.setApellido("Andrade");
            estudiante.setGenero("M");
            estudiante.setFechaNacimiento(LocalDate.of(2000, 12, 12));
 
            
 
            //Criteria API Query
            this.estudianteService.seleccionarTodosCriteria();
 
            //Criteria API Query por nombre
            this.estudianteService.seleccionarPorNombreCriteria("Daniel");
           
            //Criteria API Query dinamica
            this.estudianteService.seleccionarDinamicoCriteria("Daniel", "Lamar");
            this.estudianteService.seleccionarDinamicoCriteria("Daniel", null);
            this.estudianteService.seleccionarDinamicoCriteria(null, "Lamar");
            this.estudianteService.seleccionarDinamicoCriteria(null, null); //da todos los datos porque no hay predicados debido a que no cumple ningun if
            return 0;
        }
    }
}
 
package ec.edu.uce.infrastructure.repository;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;


@Transactional
@ApplicationScoped
public class EstudianteRepositoryimp implements EstudianteRepository {


    @Inject
    private EntityManager em;


    @Override
    public void crear(Estudiante estudiante) {

        this.em.persist(estudiante);

    }

    @Override
    public Estudiante seleccionarPorId(Integer id) {
        
        System.out.println("Se busco tu estudiante");
        return this.em.find(Estudiante.class, id);

    }

    @Override
    public void actualizar(Estudiante estudiante) {
        
        this.em.merge(estudiante); // Cuando se hace un Merge se tiene que tener ID

    }

    @Override
    public void eliminar(Integer id) {
        
        this.em.remove(this.seleccionarPorId(id));

    }

}

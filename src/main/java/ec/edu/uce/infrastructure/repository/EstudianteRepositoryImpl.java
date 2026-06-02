package ec.edu.uce.infrastructure.repository;

import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional //esta anotacion es para que el contenedor se encargue de manejar las transacciones, es decir, que cuando se ejecute un metodo de esta clase, el contenedor se encargue de abrir una transaccion, ejecutar el metodo
public class EstudianteRepositoryImpl implements EstudianteRepository {

    //Principal que gestiona e implementa url (CRUD) de la clase Estudiante
    @Inject
    //esta nos la provee el contenedor para que el pueda inyectar el EntityManager
    private EntityManager em;
    @Override
    public void crearEstudiante(Estudiante estudiante) {
        this.em.persist(estudiante);  //persist es el metodo que se encarga de insertar un nuevo registro en la base de datos
    }

    @Override
    public Estudiante seleccionarPorId(Integer id) {
       //find recibe dos atributos, el primero es la clase del objeto que queremos buscar y el segundo es el id del objeto que queremos buscar
       return this.em.find(Estudiante.class, id); 
    }

    @Override
    public void actualizar(Estudiante estudiante) {
       //cuando hago merge si o si debe tener el id del estudiante, porque si no seria un persist y no un merge
        this.em.merge(estudiante); //merge es el metodo que se encarga de actualizar un registro en la base de datos
    }

    @Override
    public void eliminar(Integer id) {
        this.em.remove(this.seleccionarPorId(id)); //remove es el metodo que se encarga de eliminar un registro en la base de datos, pero para eliminar un registro primero debo buscarlo, por eso llamo al metodo seleccionarPorId
    }



    @Override
    public List<Estudiante> seleccionarTodosCriteria() {
       
        //crea una instancia de la clase que se encarga de la contruccion 
        CriteriaBuilder cb = this.em.getCriteriaBuilder();

        // se define el tipo de objeto que retorna
        CriteriaQuery <Estudiante> myQuery = cb.createQuery(Estudiante.class);

        // se definen las entidades del FROM
        Root<Estudiante> root=myQuery.from(Estudiante.class);

        //defino con que tipo de SQL trabajar : SELECT
        myQuery.select(root);

        //Termina la construccion de la Query 

        //Transformamos el Query a un query ejecutable
        TypedQuery<Estudiante> query=this.em.createQuery(myQuery);
        
        return query.getResultList();

    }



    @Override
    public List<Estudiante> seleccionarPorNombreCriteria(String nombre) {
        
        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Estudiante> myQuery = cb.createQuery(Estudiante.class);
        Root<Estudiante> root = myQuery.from(Estudiante.class);

        //WHERE e.apellido = "Andrade"
        // equal 1. Que voy a comparar 
        //equal 2. Contra que voy a comparar
        Predicate p1=cb.equal(root.get("nombre"), nombre);
        myQuery.select(root).where(p1);


        TypedQuery<Estudiante> query = this.em.createQuery(myQuery);
        return query.getResultList();

    }


    @Override
    public List<Estudiante> seleccionarDinamicoCriteria(String nombre, String apellido) {
        
        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Estudiante> myQuery = cb.createQuery(Estudiante.class);
        Root<Estudiante> root = myQuery.from(Estudiante.class);

        List<Predicate> condiciones= new ArrayList<>();

        if(nombre!=null){
            Predicate p1= cb.equal(root.get("nombre"), nombre);
            condiciones.add(p1);
        }

        if(apellido!=null){
            Predicate p2= cb.equal(root.get("apellido"), apellido);
            condiciones.add(p2);
        }

        myQuery.select(root).where(condiciones);

        TypedQuery<Estudiante> query = this.em.createQuery(myQuery);
        return query.getResultList();



    }


    



}

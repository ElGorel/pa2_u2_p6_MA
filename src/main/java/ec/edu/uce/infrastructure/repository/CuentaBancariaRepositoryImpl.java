package ec.edu.uce.infrastructure.repository;

import ec.edu.uce.domain.model.CuentaBancaria;
import ec.edu.uce.domain.repository.CuentaBancariaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class CuentaBancariaRepositoryImpl implements CuentaBancariaRepository{

    @Inject 
    private EntityManager em;


    @Override
    public void insertar(CuentaBancaria cuentaBancaria) {
        this.em.persist(cuentaBancaria);
    }

    @Override
    public CuentaBancaria consultar(String numero) {
        return this.em.find(CuentaBancaria.class, numero);
    }

}

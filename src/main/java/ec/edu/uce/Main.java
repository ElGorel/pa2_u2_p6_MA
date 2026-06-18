package ec.edu.uce;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.ClienteService;
import ec.edu.uce.domain.model.Cliente;
import ec.edu.uce.domain.model.Pedido;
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
        private ClienteService clienteService;
        

        @Inject
        EntityManager em;

        @Override
        public int run(String... args) {

            System.out.println("inicio del programa");


            Cliente c = new Cliente();
            c.setNombre("Marco Andrade");
            c.setCedula("1805223045");
        
            Pedido p = new Pedido();
            p.setTotal(100.0);
            p.setFecha(LocalDate.of(2026, 06, 16));
            p.setCliente(c);

            Pedido p1 = new Pedido();
            p1.setTotal(10.0);
            p1.setFecha(LocalDate.of(2026, 06, 17));
            p1.setCliente(c);

            List<Pedido> pedidos = new ArrayList<>();
            pedidos.add(p);
            pedidos.add(p1);



            return 0;
        }
    }
}

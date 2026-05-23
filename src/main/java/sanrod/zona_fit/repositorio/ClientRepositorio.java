package sanrod.zona_fit.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import sanrod.zona_fit.modelo.Client;



public interface ClientRepositorio extends JpaRepository<Client, Integer>  {

}

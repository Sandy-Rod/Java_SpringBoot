package sanrod.zona_fit.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sanrod.zona_fit.modelo.Client;
import sanrod.zona_fit.repositorio.ClientRepositorio;

import java.util.List;
import java.util.Optional;

@Service
public class ClientServicio implements IClientServicio{

    @Autowired
    private ClientRepositorio clientRepositorio;

    @Override
    public List<Client> listClients() {
        List<Client> clients = clientRepositorio.findAll();
        return clients;
    }

    @Override
    public Client findClientById(Integer idClient) {
        Client cliente = clientRepositorio.findById(idClient).orElse(null);  //si el cliente no se encuentra, devuelvo null
        return cliente;
    }

    @Override
    public void saveClient(Client client) {
        clientRepositorio.save(client);
    }

    @Override
    public void deletClient(Client client) {
        clientRepositorio.delete(client);
    }

    @Override
    public Optional<Client> clientByID(Integer idClient) {
        return clientRepositorio.findById(idClient);
    }
}
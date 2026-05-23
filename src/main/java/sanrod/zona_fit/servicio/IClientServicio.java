package sanrod.zona_fit.servicio;


import sanrod.zona_fit.modelo.Client;

import javax.swing.*;
import java.util.List;
import java.util.Optional;

public interface IClientServicio {
    public List<Client> listClients();

    public Client findClientById(Integer idClient);

    public void saveClient(Client client);

    public void deletClient(Client client);
    public Optional<Client> clientByID(Integer idClient);
}

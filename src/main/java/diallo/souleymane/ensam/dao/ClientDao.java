package diallo.souleymane.ensam.dao;

import diallo.souleymane.ensam.entities.Client;
import java.util.List;

public interface ClientDao extends GenericDao<Client, Long> {
    Client findByEmail(String email);
    Client findByCin(String cin);
    List<Client> findByNomContaining(String nom);
    List<Client> findByPrenomContaining(String prenom);
}
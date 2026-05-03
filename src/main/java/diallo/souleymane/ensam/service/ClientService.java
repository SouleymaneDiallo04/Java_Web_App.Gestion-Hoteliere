package diallo.souleymane.ensam.service;

import diallo.souleymane.ensam.dao.ClientDao;
import diallo.souleymane.ensam.entities.Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ClientService {
    
    @Autowired
    private ClientDao clientDao;
    
    public Client createClient(Client client) {
        // Vérifier l'unicité de l'email
        Client existingByEmail = clientDao.findByEmail(client.getEmail());
        if (existingByEmail != null) {
            throw new RuntimeException("Un client avec l'email " + client.getEmail() + " existe déjà");
        }
        
        // Vérifier l'unicité du CIN si fourni
        if (client.getCin() != null && !client.getCin().isEmpty()) {
            Client existingByCin = clientDao.findByCin(client.getCin());
            if (existingByCin != null) {
                throw new RuntimeException("Un client avec le CIN " + client.getCin() + " existe déjà");
            }
        }
        
        return clientDao.save(client);
    }
    
    public Client updateClient(Client client) {
        return clientDao.update(client);
    }
    
    public void deleteClient(Long id) {
        clientDao.delete(id);
    }
    
    public Client getClientById(Long id) {
        return clientDao.findById(id);
    }
    
    public List<Client> getAllClients() {
        return clientDao.findAll();
    }
    
    public Client getClientByEmail(String email) {
        return clientDao.findByEmail(email);
    }
    
    public Client getClientByCin(String cin) {
        return clientDao.findByCin(cin);
    }
    
    public List<Client> searchClientsByNom(String nom) {
        return clientDao.findByNomContaining(nom);
    }
    
    public List<Client> searchClientsByPrenom(String prenom) {
        return clientDao.findByPrenomContaining(prenom);
    }
    
    public long countClients() {
        return getAllClients().size();
    }
}
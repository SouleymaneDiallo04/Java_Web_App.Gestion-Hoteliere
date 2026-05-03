package diallo.souleymane.ensam.dao;

import diallo.souleymane.ensam.entities.Client;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Repository
public class ClientDaoImpl implements ClientDao {
    
    @PersistenceContext
    private EntityManager entityManager;
    
    @Override
    public Client save(Client entity) {
        entityManager.persist(entity);
        return entity;
    }
    
    @Override
    public Client update(Client entity) {
        return entityManager.merge(entity);
    }
    
    @Override
    public void delete(Long id) {
        Client client = findById(id);
        if (client != null) {
            entityManager.remove(client);
        }
    }
    
    @Override
    public Client findById(Long id) {
        return entityManager.find(Client.class, id);
    }
    
    @Override
    public List<Client> findAll() {
        return entityManager.createQuery("SELECT c FROM Client c ORDER BY c.nom, c.prenom", Client.class)
                .getResultList();
    }
    
    @Override
    public Client findByEmail(String email) {
        try {
            return entityManager.createQuery(
                    "SELECT c FROM Client c WHERE c.email = :email", Client.class)
                    .setParameter("email", email)
                    .getSingleResult();
        } catch (Exception e) {
            return null;
        }
    }
    
    @Override
    public Client findByCin(String cin) {
        try {
            return entityManager.createQuery(
                    "SELECT c FROM Client c WHERE c.cin = :cin", Client.class)
                    .setParameter("cin", cin)
                    .getSingleResult();
        } catch (Exception e) {
            return null;
        }
    }
    
    @Override
    public List<Client> findByNomContaining(String nom) {
        return entityManager.createQuery(
                "SELECT c FROM Client c WHERE LOWER(c.nom) LIKE LOWER(:nom) ORDER BY c.nom", 
                Client.class)
                .setParameter("nom", "%" + nom + "%")
                .getResultList();
    }
    
    @Override
    public List<Client> findByPrenomContaining(String prenom) {
        return entityManager.createQuery(
                "SELECT c FROM Client c WHERE LOWER(c.prenom) LIKE LOWER(:prenom) ORDER BY c.prenom", 
                Client.class)
                .setParameter("prenom", "%" + prenom + "%")
                .getResultList();
    }
}
package diallo.souleymane.ensam.dao;

import diallo.souleymane.ensam.entities.Chambre;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Repository
public class ChambreDaoImpl implements ChambreDao {
    
    @PersistenceContext
    private EntityManager entityManager;
    
    @Override
    public Chambre save(Chambre entity) {
        entityManager.persist(entity);
        return entity;
    }
    
    @Override
    public Chambre update(Chambre entity) {
        return entityManager.merge(entity);
    }
    
    @Override
    public void delete(Long id) {
        Chambre chambre = findById(id);
        if (chambre != null) {
            entityManager.remove(chambre);
        }
    }
    
    @Override
    public Chambre findById(Long id) {
        return entityManager.find(Chambre.class, id);
    }
    
    @Override
    public List<Chambre> findAll() {
        return entityManager.createQuery("SELECT c FROM Chambre c ORDER BY c.numero", Chambre.class)
                .getResultList();
    }
    
    @Override
    public List<Chambre> findByDisponible(boolean disponible) {
        return entityManager.createQuery(
                "SELECT c FROM Chambre c WHERE c.disponible = :disponible ORDER BY c.numero", 
                Chambre.class)
                .setParameter("disponible", disponible)
                .getResultList();
    }
    
    @Override
    public Chambre findByNumero(String numero) {
        try {
            return entityManager.createQuery(
                    "SELECT c FROM Chambre c WHERE c.numero = :numero", Chambre.class)
                    .setParameter("numero", numero)
                    .getSingleResult();
        } catch (Exception e) {
            return null;
        }
    }
    
    @Override
    public List<Chambre> findByType(String type) {
        return entityManager.createQuery(
                "SELECT c FROM Chambre c WHERE c.type = :type ORDER BY c.numero", 
                Chambre.class)
                .setParameter("type", type)
                .getResultList();
    }
    
    @Override
    public List<Chambre> findByPrixBetween(Double min, Double max) {
        return entityManager.createQuery(
                "SELECT c FROM Chambre c WHERE c.prixParNuit BETWEEN :min AND :max ORDER BY c.prixParNuit", 
                Chambre.class)
                .setParameter("min", min)
                .setParameter("max", max)
                .getResultList();
    }
}
package diallo.souleymane.ensam.dao;

import diallo.souleymane.ensam.entities.ServiceSupplementaire;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TemporalType;
import java.util.Date;
import java.util.List;

@Repository
public class ServiceSupplementaireDaoImpl implements ServiceSupplementaireDao {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public ServiceSupplementaire save(ServiceSupplementaire entity) {
        entityManager.persist(entity);
        return entity;
    }

    @Override
    public ServiceSupplementaire update(ServiceSupplementaire entity) {
        return entityManager.merge(entity);
    }

    @Override
    public void delete(Long id) {
        ServiceSupplementaire service = findById(id);
        if (service != null) {
            entityManager.remove(service);
        }
    }

    @Override
    public ServiceSupplementaire findById(Long id) {
        return entityManager.find(ServiceSupplementaire.class, id);
    }

    @Override
    public List<ServiceSupplementaire> findAll() {
        return entityManager.createQuery("SELECT s FROM ServiceSupplementaire s ORDER BY s.dateService DESC", ServiceSupplementaire.class)
                .getResultList();
    }

    @Override
    public List<ServiceSupplementaire> findByFactureId(Long factureId) {
        return entityManager.createQuery("SELECT s FROM ServiceSupplementaire s WHERE s.facture.id = :factureId ORDER BY s.dateService", ServiceSupplementaire.class)
                .setParameter("factureId", factureId)
                .getResultList();
    }

    @Override
    public List<ServiceSupplementaire> findByType(String type) {
        return entityManager.createQuery("SELECT s FROM ServiceSupplementaire s WHERE s.type = :type ORDER BY s.dateService DESC", ServiceSupplementaire.class)
                .setParameter("type", type)
                .getResultList();
    }

    @Override
    public List<ServiceSupplementaire> findByDateService(Date date) {
        return entityManager.createQuery("SELECT s FROM ServiceSupplementaire s WHERE s.dateService = :date ORDER BY s.type", ServiceSupplementaire.class)
                .setParameter("date", date, TemporalType.DATE)
                .getResultList();
    }

    @Override
    public Double getTotalServicesByFacture(Long factureId) {
        try {
            return entityManager.createQuery("SELECT SUM(s.prix) FROM ServiceSupplementaire s WHERE s.facture.id = :factureId", Double.class)
                    .setParameter("factureId", factureId)
                    .getSingleResult();
        } catch (Exception e) {
            return 0.0;
        }
    }
}

package diallo.souleymane.ensam.dao;

import diallo.souleymane.ensam.entities.Facture;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TemporalType;
import java.util.Date;
import java.util.List;

@Repository
public class FactureDaoImpl implements FactureDao {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Facture save(Facture entity) {
        entityManager.persist(entity);
        return entity;
    }

    @Override
    public Facture update(Facture entity) {
        return entityManager.merge(entity);
    }

    @Override
    public void delete(Long id) {
        Facture facture = findById(id);
        if (facture != null) {
            entityManager.remove(facture);
        }
    }

    @Override
    public Facture findById(Long id) {
        return entityManager.find(Facture.class, id);
    }

    @Override
    public List<Facture> findAll() {
        return entityManager.createQuery("SELECT f FROM Facture f ORDER BY f.dateFacture DESC", Facture.class)
                .getResultList();
    }

    @Override
    public Facture findByNumeroFacture(String numeroFacture) {
        try {
            return entityManager.createQuery("SELECT f FROM Facture f WHERE f.numeroFacture = :numeroFacture", Facture.class)
                    .setParameter("numeroFacture", numeroFacture)
                    .getSingleResult();
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public Facture findByReservationId(Long reservationId) {
        try {
            return entityManager.createQuery("SELECT f FROM Facture f WHERE f.reservation.id = :reservationId", Facture.class)
                    .setParameter("reservationId", reservationId)
                    .getSingleResult();
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public List<Facture> findByStatutPaiement(String statut) {
        return entityManager.createQuery("SELECT f FROM Facture f WHERE f.statutPaiement = :statut ORDER BY f.dateFacture DESC", Facture.class)
                .setParameter("statut", statut)
                .getResultList();
    }

    @Override
    public List<Facture> findByClientId(Long clientId) {
        return entityManager.createQuery(
                "SELECT f FROM Facture f WHERE f.reservation.client.id = :clientId ORDER BY f.dateFacture DESC", 
                Facture.class)
                .setParameter("clientId", clientId)
                .getResultList();
    }

    @Override
    public List<Facture> findByDateFactureBetween(Date start, Date end) {
        return entityManager.createQuery(
                "SELECT f FROM Facture f WHERE f.dateFacture BETWEEN :start AND :end ORDER BY f.dateFacture", 
                Facture.class)
                .setParameter("start", start, TemporalType.DATE)
                .setParameter("end", end, TemporalType.DATE)
                .getResultList();
    }
}
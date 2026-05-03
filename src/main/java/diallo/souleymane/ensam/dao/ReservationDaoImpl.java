package diallo.souleymane.ensam.dao;


import diallo.souleymane.ensam.entities.Reservation;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TemporalType;
import java.util.Date;
import java.util.List;

@Repository
public class ReservationDaoImpl implements ReservationDao {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Reservation save(Reservation entity) {
        entityManager.persist(entity);
        return entity;
    }

    @Override
    public Reservation update(Reservation entity) {
        return entityManager.merge(entity);
    }

    @Override
    public void delete(Long id) {
        Reservation reservation = findById(id);
        if (reservation != null) {
            entityManager.remove(reservation);
        }
    }

    @Override
    public Reservation findById(Long id) {
        return entityManager.find(Reservation.class, id);
    }

    @Override
    public List<Reservation> findAll() {
        return entityManager.createQuery("SELECT r FROM Reservation r ORDER BY r.dateReservation DESC", Reservation.class)
                .getResultList();
    }

    @Override
    public List<Reservation> findByClientId(Long clientId) {
        return entityManager.createQuery("SELECT r FROM Reservation r WHERE r.client.id = :clientId ORDER BY r.dateReservation DESC", Reservation.class)
                .setParameter("clientId", clientId)
                .getResultList();
    }

    @Override
    public List<Reservation> findByChambreId(Long chambreId) {
        return entityManager.createQuery("SELECT r FROM Reservation r WHERE r.chambre.id = :chambreId ORDER BY r.dateReservation DESC", Reservation.class)
                .setParameter("chambreId", chambreId)
                .getResultList();
    }

    @Override
    public List<Reservation> findByStatut(String statut) {
        return entityManager.createQuery("SELECT r FROM Reservation r WHERE r.statut = :statut ORDER BY r.dateReservation DESC", Reservation.class)
                .setParameter("statut", statut)
                .getResultList();
    }

    @Override
    public List<Reservation> findByDateArriveeBetween(Date start, Date end) {
        return entityManager.createQuery("SELECT r FROM Reservation r WHERE r.dateArrivee BETWEEN :start AND :end ORDER BY r.dateArrivee", Reservation.class)
                .setParameter("start", start, TemporalType.DATE)
                .setParameter("end", end, TemporalType.DATE)
                .getResultList();
    }

    @Override
    public List<Reservation> findReservationsActives(Date date) {
        return entityManager.createQuery(
                "SELECT r FROM Reservation r WHERE r.dateArrivee <= :date AND r.dateDepart >= :date AND r.statut = 'CONFIRMEE'", 
                Reservation.class)
                .setParameter("date", date, TemporalType.DATE)
                .getResultList();
    }

    @Override
    public List<Reservation> findByChambreAndDates(Long chambreId, Date dateArrivee, Date dateDepart) {
        return entityManager.createQuery(
                "SELECT r FROM Reservation r WHERE r.chambre.id = :chambreId AND " +
                "((r.dateArrivee BETWEEN :dateArrivee AND :dateDepart) OR " +
                "(r.dateDepart BETWEEN :dateArrivee AND :dateDepart) OR " +
                "(r.dateArrivee <= :dateArrivee AND r.dateDepart >= :dateDepart)) AND " +
                "r.statut != 'ANNULEE'", 
                Reservation.class)
                .setParameter("chambreId", chambreId)
                .setParameter("dateArrivee", dateArrivee, TemporalType.DATE)
                .setParameter("dateDepart", dateDepart, TemporalType.DATE)
                .getResultList();
    }
}

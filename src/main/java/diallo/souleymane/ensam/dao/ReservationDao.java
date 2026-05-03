package diallo.souleymane.ensam.dao;

import diallo.souleymane.ensam.entities.Reservation;
import java.util.Date;
import java.util.List;

public interface ReservationDao extends GenericDao<Reservation, Long> {
    List<Reservation> findByClientId(Long clientId);
    List<Reservation> findByChambreId(Long chambreId);
    List<Reservation> findByStatut(String statut);
    List<Reservation> findByDateArriveeBetween(Date start, Date end);
    List<Reservation> findReservationsActives(Date date);
    List<Reservation> findByChambreAndDates(Long chambreId, Date dateArrivee, Date dateDepart); // AJOUTÉE
}
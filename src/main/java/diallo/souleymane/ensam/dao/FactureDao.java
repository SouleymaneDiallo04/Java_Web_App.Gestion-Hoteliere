package diallo.souleymane.ensam.dao;

import diallo.souleymane.ensam.entities.Facture;
import java.util.Date;
import java.util.List;

public interface FactureDao extends GenericDao<Facture, Long> {
    Facture findByNumeroFacture(String numeroFacture);
    Facture findByReservationId(Long reservationId);
    List<Facture> findByStatutPaiement(String statut);
    List<Facture> findByClientId(Long clientId);
    List<Facture> findByDateFactureBetween(Date start, Date end); // AJOUTÉE
}
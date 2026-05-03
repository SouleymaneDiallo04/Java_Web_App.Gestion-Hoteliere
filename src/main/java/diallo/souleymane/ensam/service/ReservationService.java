package diallo.souleymane.ensam.service;

import diallo.souleymane.ensam.dao.ReservationDao;
import diallo.souleymane.ensam.entities.Chambre;
import diallo.souleymane.ensam.entities.Client;
import diallo.souleymane.ensam.entities.Reservation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
@Transactional
public class ReservationService {
    
    @Autowired
    private ReservationDao reservationDao;
    
    @Autowired
    private ChambreService chambreService;
    
    @Autowired
    private ClientService clientService;
    
    @Autowired
    private FactureService factureService;
    
    public Reservation createReservation(Reservation reservation) {
        // Vérifier la disponibilité de la chambre
        Chambre chambre = reservation.getChambre();
        if (chambre == null || chambre.getId() == null) {
            throw new RuntimeException("Chambre invalide");
        }
        
        Chambre chambrePersistee = chambreService.getChambreById(chambre.getId());
        if (!chambrePersistee.getDisponible()) {
            throw new RuntimeException("La chambre " + chambrePersistee.getNumero() + " n'est pas disponible");
        }
        
        // Vérifier les dates de réservation
        if (reservation.getDateArrivee() == null || reservation.getDateDepart() == null) {
            throw new RuntimeException("Les dates sont obligatoires");
        }
        
        if (reservation.getDateArrivee().after(reservation.getDateDepart())) {
            throw new RuntimeException("La date d'arrivée doit être avant la date de départ");
        }
        
        // Vérifier si la chambre est déjà réservée pour ces dates
        List<Reservation> reservationsExistantes = reservationDao.findByChambreAndDates(
            chambre.getId(), 
            reservation.getDateArrivee(), 
            reservation.getDateDepart()
        );
        
        if (!reservationsExistantes.isEmpty()) {
            throw new RuntimeException("La chambre est déjà réservée pour ces dates");
        }
        
        // Vérifier le client
        Client client = reservation.getClient();
        if (client == null || client.getId() == null) {
            throw new RuntimeException("Client invalide");
        }
        
        Client clientPersiste = clientService.getClientById(client.getId());
        if (clientPersiste == null) {
            throw new RuntimeException("Client non trouvé");
        }
        
        // Marquer la chambre comme occupée
        chambrePersistee.setDisponible(false);
        chambreService.updateChambre(chambrePersistee);
        
        // Sauvegarder la réservation
        reservation.setClient(clientPersiste);
        reservation.setChambre(chambrePersistee);
        reservation.setDateReservation(new Date());
        reservation.setStatut("CONFIRMEE");
        
        Reservation savedReservation = reservationDao.save(reservation);
        
        // Créer une facture automatiquement
        factureService.createFactureForReservation(savedReservation);
        
        return savedReservation;
    }
    
    public void annulerReservation(Long reservationId) {
        Reservation reservation = reservationDao.findById(reservationId);
        if (reservation != null) {
            // Libérer la chambre
            Chambre chambre = reservation.getChambre();
            chambre.setDisponible(true);
            chambreService.updateChambre(chambre);
            
            // Marquer la réservation comme annulée
            reservation.setStatut("ANNULEE");
            reservationDao.update(reservation);
        }
    }
    
    public void terminerReservation(Long reservationId) {
        Reservation reservation = reservationDao.findById(reservationId);
        if (reservation != null) {
            // Libérer la chambre
            Chambre chambre = reservation.getChambre();
            chambre.setDisponible(true);
            chambreService.updateChambre(chambre);
            
            // Marquer la réservation comme terminée
            reservation.setStatut("TERMINEE");
            reservationDao.update(reservation);
        }
    }
    
    public Reservation updateReservation(Reservation reservation) {
        return reservationDao.update(reservation);
    }
    
    public void deleteReservation(Long id) {
        reservationDao.delete(id);
    }
    
    public Reservation getReservationById(Long id) {
        return reservationDao.findById(id);
    }
    
    public List<Reservation> getAllReservations() {
        return reservationDao.findAll();
    }
    
    public List<Reservation> getReservationsByClient(Long clientId) {
        return reservationDao.findByClientId(clientId);
    }
    
    public List<Reservation> getReservationsByChambre(Long chambreId) {
        return reservationDao.findByChambreId(chambreId);
    }
    
    public List<Reservation> getReservationsByStatut(String statut) {
        return reservationDao.findByStatut(statut);
    }
    
    public List<Reservation> getReservationsActives() {
        return reservationDao.findReservationsActives(new Date());
    }
    
    public List<Reservation> getReservationsByDateRange(Date start, Date end) {
        return reservationDao.findByDateArriveeBetween(start, end);
    }
    
    public boolean isChambreDisponible(Long chambreId, Date dateArrivee, Date dateDepart) {
        List<Reservation> reservations = reservationDao.findByChambreAndDates(
            chambreId, dateArrivee, dateDepart);
        return reservations.isEmpty();
    }
    
    public long countReservations() {
        return getAllReservations().size();
    }
    
    public long countReservationsByStatut(String statut) {
        return reservationDao.findByStatut(statut).size();
    }
}
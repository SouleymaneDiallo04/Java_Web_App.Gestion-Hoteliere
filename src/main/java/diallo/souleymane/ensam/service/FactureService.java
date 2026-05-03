package diallo.souleymane.ensam.service;

import diallo.souleymane.ensam.dao.FactureDao;
import diallo.souleymane.ensam.entities.Facture;
import diallo.souleymane.ensam.entities.Reservation;
import diallo.souleymane.ensam.entities.ServiceSupplementaire;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class FactureService {
    
    @Autowired
    private FactureDao factureDao;
    
    @Autowired
    private ReservationService reservationService;
    
    @Autowired
    private ServiceSupplementaireService serviceSupplementaireService;
    
    public Facture createFactureForReservation(Reservation reservation) {
        // Générer un numéro de facture unique
        String numeroFacture = generateNumeroFacture();
        
        Facture facture = new Facture();
        facture.setNumeroFacture(numeroFacture);
        facture.setDateFacture(new Date());
        facture.setReservation(reservation);
        facture.setStatutPaiement("IMPAYEE");
        
        // Calculer les montants
        facture.calculerTotal();
        
        return factureDao.save(facture);
    }
    
    public Facture updateFacture(Facture facture) {
        // Recalculer le total avant mise à jour
        facture.calculerTotal();
        return factureDao.update(facture);
    }
    
    public void deleteFacture(Long id) {
        factureDao.delete(id);
    }
    
    public Facture getFactureById(Long id) {
        return factureDao.findById(id);
    }
    
    public List<Facture> getAllFactures() {
        return factureDao.findAll();
    }
    
    public Facture getFactureByReservationId(Long reservationId) {
        return factureDao.findByReservationId(reservationId);
    }
    
    public Facture getFactureByNumero(String numeroFacture) {
        return factureDao.findByNumeroFacture(numeroFacture);
    }
    
    public List<Facture> getFacturesByStatut(String statut) {
        return factureDao.findByStatutPaiement(statut);
    }
    
    public List<Facture> getFacturesByClientId(Long clientId) {
        return factureDao.findByClientId(clientId);
    }
    
    public void markAsPaid(Long factureId) {
        Facture facture = getFactureById(factureId);
        if (facture != null) {
            facture.setStatutPaiement("PAYEE");
            factureDao.update(facture);
        }
    }
    
    public void addServiceToFacture(Long factureId, ServiceSupplementaire service) {
        Facture facture = getFactureById(factureId);
        if (facture != null) {
            service.setFacture(facture);
            facture.getServicesSupplementaires().add(service);
            facture.calculerTotal();
            factureDao.update(facture);
        }
    }
    
    public Double getTotalRevenus() {
        List<Facture> factures = factureDao.findByStatutPaiement("PAYEE");
        return factures.stream()
            .mapToDouble(Facture::getMontantTotal)
            .sum();
    }
    
    public Double getMontantImpaye() {
        List<Facture> factures = factureDao.findByStatutPaiement("IMPAYEE");
        return factures.stream()
            .mapToDouble(Facture::getMontantTotal)
            .sum();
    }
    
    private String generateNumeroFacture() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
        String date = sdf.format(new Date());
        String uniqueId = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        return "FACT-" + date + "-" + uniqueId;
    }
    
    public long countFactures() {
        return getAllFactures().size();
    }
}
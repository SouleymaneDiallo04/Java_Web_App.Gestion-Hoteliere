package diallo.souleymane.ensam.entities;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "factures")
public class Facture {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false)
    private String numeroFacture;
    
    @Temporal(TemporalType.DATE)
    private Date dateFacture = new Date();
    
    private Double montantChambre;
    private Double montantServices;
    private Double montantTotal;
    private String statutPaiement = "IMPAYEE"; // PAYEE, IMPAYEE, PARTIELLE
    
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reservation_id", nullable = false, unique = true)
    private Reservation reservation;
    
    @OneToMany(mappedBy = "facture", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ServiceSupplementaire> servicesSupplementaires = new ArrayList<>();
    
    // Constructeurs
    public Facture() {}
    
    public Facture(String numeroFacture, Reservation reservation) {
        this.numeroFacture = numeroFacture;
        this.reservation = reservation;
    }
    
    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getNumeroFacture() { return numeroFacture; }
    public void setNumeroFacture(String numeroFacture) { this.numeroFacture = numeroFacture; }
    
    public Date getDateFacture() { return dateFacture; }
    public void setDateFacture(Date dateFacture) { this.dateFacture = dateFacture; }
    
    public Double getMontantChambre() { return montantChambre; }
    public void setMontantChambre(Double montantChambre) { this.montantChambre = montantChambre; }
    
    public Double getMontantServices() { return montantServices; }
    public void setMontantServices(Double montantServices) { this.montantServices = montantServices; }
    
    public Double getMontantTotal() { return montantTotal; }
    public void setMontantTotal(Double montantTotal) { this.montantTotal = montantTotal; }
    
    public String getStatutPaiement() { return statutPaiement; }
    public void setStatutPaiement(String statutPaiement) { this.statutPaiement = statutPaiement; }
    
    public Reservation getReservation() { return reservation; }
    public void setReservation(Reservation reservation) { this.reservation = reservation; }
    
    public List<ServiceSupplementaire> getServicesSupplementaires() { return servicesSupplementaires; }
    public void setServicesSupplementaires(List<ServiceSupplementaire> servicesSupplementaires) { 
        this.servicesSupplementaires = servicesSupplementaires; 
    }
    
    // Méthode pour calculer le total
    public void calculerTotal() {
        montantChambre = reservation.getNombreNuits() * reservation.getChambre().getPrixParNuit();
        
        montantServices = 0.0;
        for (ServiceSupplementaire service : servicesSupplementaires) {
            montantServices += service.getPrix();
        }
        
        montantTotal = montantChambre + montantServices;
    }
}

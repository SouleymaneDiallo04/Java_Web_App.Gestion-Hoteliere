package diallo.souleymane.ensam.entities;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "reservations")
public class Reservation {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Temporal(TemporalType.DATE)
    @Column(nullable = false)
    private Date dateArrivee;
    
    @Temporal(TemporalType.DATE)
    @Column(nullable = false)
    private Date dateDepart;
    
    @Temporal(TemporalType.TIMESTAMP)
    private Date dateReservation = new Date();
    
    private Integer nombrePersonnes;
    private String statut = "CONFIRMEE"; // CONFIRMEE, ANNULEE, TERMINEE
    private String observations;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "chambre_id", nullable = false)
    private Chambre chambre;
    
    @OneToOne(mappedBy = "reservation", cascade = CascadeType.ALL)
    private Facture facture;
    
    // Constructeurs
    public Reservation() {}
    
    public Reservation(Date dateArrivee, Date dateDepart, Client client, Chambre chambre) {
        this.dateArrivee = dateArrivee;
        this.dateDepart = dateDepart;
        this.client = client;
        this.chambre = chambre;
    }
    
    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Date getDateArrivee() { return dateArrivee; }
    public void setDateArrivee(Date dateArrivee) { this.dateArrivee = dateArrivee; }
    
    public Date getDateDepart() { return dateDepart; }
    public void setDateDepart(Date dateDepart) { this.dateDepart = dateDepart; }
    
    public Date getDateReservation() { return dateReservation; }
    public void setDateReservation(Date dateReservation) { this.dateReservation = dateReservation; }
    
    public Integer getNombrePersonnes() { return nombrePersonnes; }
    public void setNombrePersonnes(Integer nombrePersonnes) { this.nombrePersonnes = nombrePersonnes; }
    
    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }
    
    public String getObservations() { return observations; }
    public void setObservations(String observations) { this.observations = observations; }
    
    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }
    
    public Chambre getChambre() { return chambre; }
    public void setChambre(Chambre chambre) { this.chambre = chambre; }
    
    public Facture getFacture() { return facture; }
    public void setFacture(Facture facture) { this.facture = facture; }
    
    // Méthode utilitaire pour calculer le nombre de nuits
    public long getNombreNuits() {
        if (dateArrivee == null || dateDepart == null) return 0;
        long diff = dateDepart.getTime() - dateArrivee.getTime();
        return diff / (1000 * 60 * 60 * 24);
    }
}

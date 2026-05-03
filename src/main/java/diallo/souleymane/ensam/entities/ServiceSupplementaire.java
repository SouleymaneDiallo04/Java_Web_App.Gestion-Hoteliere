package diallo.souleymane.ensam.entities;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "services_supplementaires")
public class ServiceSupplementaire {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String type; // PETIT_DEJEUNER, SPA, MINIBAR, BLANCHISSERIE, PARKING
    
    private String description;
    private Double prix;
    
    @Temporal(TemporalType.DATE)
    private Date dateService = new Date();
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "facture_id", nullable = false)
    private Facture facture;
    
    // Constructeurs
    public ServiceSupplementaire() {}
    
    public ServiceSupplementaire(String type, Double prix, Facture facture) {
        this.type = type;
        this.prix = prix;
        this.facture = facture;
    }
    
    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public Double getPrix() { return prix; }
    public void setPrix(Double prix) { this.prix = prix; }
    
    public Date getDateService() { return dateService; }
    public void setDateService(Date dateService) { this.dateService = dateService; }
    
    public Facture getFacture() { return facture; }
    public void setFacture(Facture facture) { this.facture = facture; }
}

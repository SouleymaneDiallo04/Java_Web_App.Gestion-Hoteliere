package diallo.souleymane.ensam.entities;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;
import diallo.souleymane.ensam.entities.Reservation;

@Entity
@Table(name = "chambres")
public class Chambre {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true, length = 10)
    private String numero;
    
    private String type; // Simple, Double, Suite, Familiale
    private Double prixParNuit;
    private Boolean disponible = true;
    private String description;
    
    @OneToMany(mappedBy = "chambre", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Reservation> reservations = new ArrayList<>();
    
    // Constructeurs
    public Chambre() {}
    
    public Chambre(String numero, String type, Double prixParNuit) {
        this.numero = numero;
        this.type = type;
        this.prixParNuit = prixParNuit;
    }
    
    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }
    
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    
    public Double getPrixParNuit() { return prixParNuit; }
    public void setPrixParNuit(Double prixParNuit) { this.prixParNuit = prixParNuit; }
    
    public Boolean getDisponible() { return disponible; }
    public void setDisponible(Boolean disponible) { this.disponible = disponible; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public List<Reservation> getReservations() { return reservations; }
    public void setReservations(List<Reservation> reservations) { this.reservations = reservations; }
}

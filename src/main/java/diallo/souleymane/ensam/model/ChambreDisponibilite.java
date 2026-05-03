package diallo.souleymane.ensam.model;

import java.util.Date;

public class ChambreDisponibilite {
    
    private Long chambreId;
    private String numero;
    private String type;
    private Double prixParNuit;
    private boolean disponible;
    private Date dateArrivee;
    private Date dateDepart;
    private boolean disponiblePourDates;
    
    // Constructeurs
    public ChambreDisponibilite() {}
    
    // Getters et Setters
    public Long getChambreId() { return chambreId; }
    public void setChambreId(Long chambreId) { this.chambreId = chambreId; }
    
    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }
    
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    
    public Double getPrixParNuit() { return prixParNuit; }
    public void setPrixParNuit(Double prixParNuit) { this.prixParNuit = prixParNuit; }
    
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
    
    public Date getDateArrivee() { return dateArrivee; }
    public void setDateArrivee(Date dateArrivee) { this.dateArrivee = dateArrivee; }
    
    public Date getDateDepart() { return dateDepart; }
    public void setDateDepart(Date dateDepart) { this.dateDepart = dateDepart; }
    
    public boolean isDisponiblePourDates() { return disponiblePourDates; }
    public void setDisponiblePourDates(boolean disponiblePourDates) { this.disponiblePourDates = disponiblePourDates; }
    
    // Méthode de calcul
    public double getPrixTotal() {
        if (dateArrivee == null || dateDepart == null) return 0;
        long jours = (dateDepart.getTime() - dateArrivee.getTime()) / (1000 * 60 * 60 * 24);
        return jours * prixParNuit;
    }
}
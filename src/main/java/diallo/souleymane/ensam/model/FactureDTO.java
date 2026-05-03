package diallo.souleymane.ensam.model;

import java.util.Date;

public class FactureDTO {
    
    private Long id;
    private String numeroFacture;
    private Date dateFacture;
    private String clientNom;
    private String clientPrenom;
    private String chambreNumero;
    private Double montantTotal;
    private String statutPaiement;
    private Date dateArrivee;
    private Date dateDepart;
    
    // Constructeurs
    public FactureDTO() {}
    
    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getNumeroFacture() { return numeroFacture; }
    public void setNumeroFacture(String numeroFacture) { this.numeroFacture = numeroFacture; }
    
    public Date getDateFacture() { return dateFacture; }
    public void setDateFacture(Date dateFacture) { this.dateFacture = dateFacture; }
    
    public String getClientNom() { return clientNom; }
    public void setClientNom(String clientNom) { this.clientNom = clientNom; }
    
    public String getClientPrenom() { return clientPrenom; }
    public void setClientPrenom(String clientPrenom) { this.clientPrenom = clientPrenom; }
    
    public String getChambreNumero() { return chambreNumero; }
    public void setChambreNumero(String chambreNumero) { this.chambreNumero = chambreNumero; }
    
    public Double getMontantTotal() { return montantTotal; }
    public void setMontantTotal(Double montantTotal) { this.montantTotal = montantTotal; }
    
    public String getStatutPaiement() { return statutPaiement; }
    public void setStatutPaiement(String statutPaiement) { this.statutPaiement = statutPaiement; }
    
    public Date getDateArrivee() { return dateArrivee; }
    public void setDateArrivee(Date dateArrivee) { this.dateArrivee = dateArrivee; }
    
    public Date getDateDepart() { return dateDepart; }
    public void setDateDepart(Date dateDepart) { this.dateDepart = dateDepart; }
    
    // Méthode utilitaire
    public String getClientComplet() {
        return clientPrenom + " " + clientNom;
    }
}
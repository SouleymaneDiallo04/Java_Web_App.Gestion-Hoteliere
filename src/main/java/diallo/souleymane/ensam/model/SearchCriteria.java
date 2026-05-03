package diallo.souleymane.ensam.model;

import java.util.Date;

public class SearchCriteria {
    
    private String nomClient;
    private String numeroChambre;
    private String typeChambre;
    private Date dateDebut;
    private Date dateFin;
    private String statutReservation;
    private String statutFacture;
    private Double prixMin;
    private Double prixMax;
    
    // Getters et Setters
    public String getNomClient() { return nomClient; }
    public void setNomClient(String nomClient) { this.nomClient = nomClient; }
    
    public String getNumeroChambre() { return numeroChambre; }
    public void setNumeroChambre(String numeroChambre) { this.numeroChambre = numeroChambre; }
    
    public String getTypeChambre() { return typeChambre; }
    public void setTypeChambre(String typeChambre) { this.typeChambre = typeChambre; }
    
    public Date getDateDebut() { return dateDebut; }
    public void setDateDebut(Date dateDebut) { this.dateDebut = dateDebut; }
    
    public Date getDateFin() { return dateFin; }
    public void setDateFin(Date dateFin) { this.dateFin = dateFin; }
    
    public String getStatutReservation() { return statutReservation; }
    public void setStatutReservation(String statutReservation) { this.statutReservation = statutReservation; }
    
    public String getStatutFacture() { return statutFacture; }
    public void setStatutFacture(String statutFacture) { this.statutFacture = statutFacture; }
    
    public Double getPrixMin() { return prixMin; }
    public void setPrixMin(Double prixMin) { this.prixMin = prixMin; }
    
    public Double getPrixMax() { return prixMax; }
    public void setPrixMax(Double prixMax) { this.prixMax = prixMax; }
    
    // Méthode utilitaire pour vérifier si la recherche est vide
    public boolean isEmpty() {
        return (nomClient == null || nomClient.isEmpty()) &&
               (numeroChambre == null || numeroChambre.isEmpty()) &&
               (typeChambre == null || typeChambre.isEmpty()) &&
               dateDebut == null &&
               dateFin == null &&
               (statutReservation == null || statutReservation.isEmpty()) &&
               (statutFacture == null || statutFacture.isEmpty()) &&
               prixMin == null &&
               prixMax == null;
    }
}
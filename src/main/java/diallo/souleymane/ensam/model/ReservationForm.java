package diallo.souleymane.ensam.model;

import java.util.Date;

public class ReservationForm {
    
    private Long clientId;
    private Long chambreId;
    private Date dateArrivee;
    private Date dateDepart;
    private Integer nombrePersonnes;
    private String observations;
    
    // Constructeurs
    public ReservationForm() {}
    
    // Getters et Setters
    public Long getClientId() { return clientId; }
    public void setClientId(Long clientId) { this.clientId = clientId; }
    
    public Long getChambreId() { return chambreId; }
    public void setChambreId(Long chambreId) { this.chambreId = chambreId; }
    
    public Date getDateArrivee() { return dateArrivee; }
    public void setDateArrivee(Date dateArrivee) { this.dateArrivee = dateArrivee; }
    
    public Date getDateDepart() { return dateDepart; }
    public void setDateDepart(Date dateDepart) { this.dateDepart = dateDepart; }
    
    public Integer getNombrePersonnes() { return nombrePersonnes; }
    public void setNombrePersonnes(Integer nombrePersonnes) { this.nombrePersonnes = nombrePersonnes; }
    
    public String getObservations() { return observations; }
    public void setObservations(String observations) { this.observations = observations; }
}
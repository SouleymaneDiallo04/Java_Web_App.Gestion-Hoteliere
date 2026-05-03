package diallo.souleymane.ensam.model;

public class DashboardStats {
    
    private long totalChambres;
    private long chambresDisponibles;
    private long chambresOccupees;
    private long totalClients;
    private long totalReservations;
    private long reservationsActives;
    private long totalFactures;
    private long facturesPayees;
    private long facturesImpayees;
    private double revenusTotaux;
    private double revenusServices;
    private double montantImpaye;
    
    // Constructeurs
    public DashboardStats() {}
    
    // Getters et Setters
    public long getTotalChambres() { return totalChambres; }
    public void setTotalChambres(long totalChambres) { this.totalChambres = totalChambres; }
    
    public long getChambresDisponibles() { return chambresDisponibles; }
    public void setChambresDisponibles(long chambresDisponibles) { this.chambresDisponibles = chambresDisponibles; }
    
    public long getChambresOccupees() { return chambresOccupees; }
    public void setChambresOccupees(long chambresOccupees) { this.chambresOccupees = chambresOccupees; }
    
    public long getTotalClients() { return totalClients; }
    public void setTotalClients(long totalClients) { this.totalClients = totalClients; }
    
    public long getTotalReservations() { return totalReservations; }
    public void setTotalReservations(long totalReservations) { this.totalReservations = totalReservations; }
    
    public long getReservationsActives() { return reservationsActives; }
    public void setReservationsActives(long reservationsActives) { this.reservationsActives = reservationsActives; }
    
    public long getTotalFactures() { return totalFactures; }
    public void setTotalFactures(long totalFactures) { this.totalFactures = totalFactures; }
    
    public long getFacturesPayees() { return facturesPayees; }
    public void setFacturesPayees(long facturesPayees) { this.facturesPayees = facturesPayees; }
    
    public long getFacturesImpayees() { return facturesImpayees; }
    public void setFacturesImpayees(long facturesImpayees) { this.facturesImpayees = facturesImpayees; }
    
    public double getRevenusTotaux() { return revenusTotaux; }
    public void setRevenusTotaux(double revenusTotaux) { this.revenusTotaux = revenusTotaux; }
    
    public double getRevenusServices() { return revenusServices; }
    public void setRevenusServices(double revenusServices) { this.revenusServices = revenusServices; }
    
    public double getMontantImpaye() { return montantImpaye; }
    public void setMontantImpaye(double montantImpaye) { this.montantImpaye = montantImpaye; }
    
    // Méthodes de calcul
    public double getTauxOccupation() {
        if (totalChambres == 0) return 0;
        return (chambresOccupees * 100.0) / totalChambres;
    }
    
    public double getTauxPaiement() {
        if (totalFactures == 0) return 0;
        return (facturesPayees * 100.0) / totalFactures;
    }
    
    public double getRevenuMoyenParChambre() {
        if (chambresOccupees == 0) return 0;
        return revenusTotaux / chambresOccupees;
    }
}
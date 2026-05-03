package diallo.souleymane.ensam.web;

import diallo.souleymane.ensam.model.DashboardStats;
import diallo.souleymane.ensam.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {
    
    @Autowired
    private ChambreService chambreService;
    
    @Autowired
    private ClientService clientService;
    
    @Autowired
    private ReservationService reservationService;
    
    @Autowired
    private FactureService factureService;
    
    @Autowired
    private ServiceSupplementaireService serviceService;
    
    @GetMapping({"/", "/dashboard", "/index"})
    public String showDashboard(Model model) {
        DashboardStats stats = new DashboardStats();
        
        // Calculer les statistiques
        stats.setTotalChambres(chambreService.getAllChambres().size());
        stats.setChambresDisponibles(chambreService.getChambresDisponibles().size());
        stats.setChambresOccupees(chambreService.getChambresOccupees().size());
        stats.setTotalClients(clientService.getAllClients().size());
        stats.setTotalReservations(reservationService.getAllReservations().size());
        stats.setReservationsActives(reservationService.getReservationsActives().size());
        stats.setTotalFactures(factureService.getAllFactures().size());
        stats.setFacturesPayees(factureService.getFacturesByStatut("PAYEE").size());
        stats.setFacturesImpayees(factureService.getFacturesByStatut("IMPAYEE").size());
        stats.setRevenusTotaux(factureService.getTotalRevenus());
        stats.setRevenusServices(serviceService.getTotalRevenusServices());
        stats.setMontantImpaye(factureService.getMontantImpaye());
        
        model.addAttribute("stats", stats);
        
        return "dashboard/index"; // Retourne la vue du dashboard
    }
}
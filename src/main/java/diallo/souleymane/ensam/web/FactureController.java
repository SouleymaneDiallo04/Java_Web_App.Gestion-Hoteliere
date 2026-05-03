package diallo.souleymane.ensam.web;

import diallo.souleymane.ensam.entities.Facture;
import diallo.souleymane.ensam.service.FactureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@Controller
@RequestMapping("/factures")
public class FactureController {
    
    @Autowired
    private FactureService factureService;
    
    @GetMapping
    public String listFactures(Model model) {
        List<Facture> factures = factureService.getAllFactures();
        model.addAttribute("factures", factures);
        model.addAttribute("total", factures.size());
        model.addAttribute("payees", factureService.getFacturesByStatut("PAYEE").size());
        model.addAttribute("impayees", factureService.getFacturesByStatut("IMPAYEE").size());
        model.addAttribute("totalRevenus", factureService.getTotalRevenus());
        model.addAttribute("montantImpaye", factureService.getMontantImpaye());
        return "facture/list";
    }
    
    @GetMapping("/payees")
    public String listFacturesPayees(Model model) {
        List<Facture> factures = factureService.getFacturesByStatut("PAYEE");
        model.addAttribute("factures", factures);
        model.addAttribute("total", factures.size());
        return "facture/list";
    }
    
    @GetMapping("/impayees")
    public String listFacturesImpayees(Model model) {
        List<Facture> factures = factureService.getFacturesByStatut("IMPAYEE");
        model.addAttribute("factures", factures);
        model.addAttribute("total", factures.size());
        return "facture/list";
    }
    
    @GetMapping("/details/{id}")
    public String showFactureDetails(@PathVariable Long id, Model model) {
        Facture facture = factureService.getFactureById(id);
        if (facture == null) {
            return "redirect:/factures";
        }
        
        model.addAttribute("facture", facture);
        model.addAttribute("services", facture.getServicesSupplementaires());
        
        return "facture/details";
    }
    
    @GetMapping("/payer/{id}")
    public String markFactureAsPaid(@PathVariable Long id) {
        factureService.markAsPaid(id);
        return "redirect:/factures/details/" + id;
    }
    
    @GetMapping("/generer/{reservationId}")
    public String genererFacture(@PathVariable Long reservationId) {
        // Cette méthode est normalement appelée automatiquement lors de la création d'une réservation
        return "redirect:/factures";
    }
    
    @GetMapping("/rechercher")
    public String searchFactures(
            @RequestParam(required = false) String numeroFacture,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date dateDebut,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date dateFin,
            @RequestParam(required = false) String statut,
            Model model) {
        
        List<Facture> factures;
        
        if (numeroFacture != null && !numeroFacture.isEmpty()) {
            Facture facture = factureService.getFactureByNumero(numeroFacture);
            factures = (facture != null) ? List.of(facture) : List.of();
        } else if (statut != null && !statut.isEmpty()) {
            factures = factureService.getFacturesByStatut(statut);
        } else {
            factures = factureService.getAllFactures();
        }
        
        model.addAttribute("factures", factures);
        model.addAttribute("total", factures.size());
        model.addAttribute("statuts", new String[]{"PAYEE", "IMPAYEE", "PARTIELLE"});
        
        return "facture/list";
    }
    
    @GetMapping("/client/{clientId}")
    public String listFacturesByClient(@PathVariable Long clientId, Model model) {
        List<Facture> factures = factureService.getFacturesByClientId(clientId);
        model.addAttribute("factures", factures);
        model.addAttribute("total", factures.size());
        return "facture/list";
    }
}
package diallo.souleymane.ensam.web;

import diallo.souleymane.ensam.entities.Facture;
import diallo.souleymane.ensam.entities.ServiceSupplementaire;
import diallo.souleymane.ensam.service.FactureService;
import diallo.souleymane.ensam.service.ServiceSupplementaireService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/services")
public class ServiceSupplementaireController {
    
    @Autowired
    private ServiceSupplementaireService serviceService;
    
    @Autowired
    private FactureService factureService;
    
    @GetMapping
    public String listServices(Model model) {
        List<ServiceSupplementaire> services = serviceService.getAllServices();
        model.addAttribute("services", services);
        model.addAttribute("total", services.size());
        model.addAttribute("totalRevenus", serviceService.getTotalRevenusServices());
        return "service/list";
    }
    
    @GetMapping("/facture/{factureId}")
    public String listServicesByFacture(@PathVariable Long factureId, Model model) {
        List<ServiceSupplementaire> services = serviceService.getServicesByFactureId(factureId);
        Facture facture = factureService.getFactureById(factureId);
        
        model.addAttribute("services", services);
        model.addAttribute("facture", facture);
        model.addAttribute("total", services.size());
        model.addAttribute("totalFacture", serviceService.getTotalServicesByFacture(factureId));
        
        return "service/list";
    }
    
    @GetMapping("/nouveau/{factureId}")
    public String showCreateForm(@PathVariable Long factureId, Model model) {
        ServiceSupplementaire service = new ServiceSupplementaire();
        Facture facture = factureService.getFactureById(factureId);
        
        if (facture == null) {
            return "redirect:/factures";
        }
        
        model.addAttribute("service", service);
        model.addAttribute("facture", facture);
        model.addAttribute("types", new String[]{
            "PETIT_DEJEUNER", 
            "DEJEUNER", 
            "DINER", 
            "SPA", 
            "MINIBAR", 
            "BLANCHISSERIE", 
            "PARKING", 
            "EXCURSION", 
            "ROOM_SERVICE"
        });
        
        return "service/form";
    }
    
    @PostMapping("/enregistrer/{factureId}")
    public String saveService(@ModelAttribute ServiceSupplementaire service,
                             @PathVariable Long factureId) {
        try {
            serviceService.createService(service, factureId);
            return "redirect:/services/facture/" + factureId;
        } catch (RuntimeException e) {
            return "redirect:/services/nouveau/" + factureId + "?error=" + e.getMessage();
        }
    }
    
    @GetMapping("/editer/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        ServiceSupplementaire service = serviceService.getServiceById(id);
        if (service == null) {
            return "redirect:/services";
        }
        
        model.addAttribute("service", service);
        model.addAttribute("types", new String[]{
            "PETIT_DEJEUNER", 
            "DEJEUNER", 
            "DINER", 
            "SPA", 
            "MINIBAR", 
            "BLANCHISSERIE", 
            "PARKING", 
            "EXCURSION", 
            "ROOM_SERVICE"
        });
        
        return "service/form";
    }
    
    @PostMapping("/modifier/{id}")
    public String updateService(@ModelAttribute ServiceSupplementaire service,
                               @PathVariable Long id) {
        try {
            service.setId(id);
            serviceService.updateService(service);
            return "redirect:/services/facture/" + service.getFacture().getId();
        } catch (RuntimeException e) {
            return "redirect:/services/editer/" + id + "?error=" + e.getMessage();
        }
    }
    
    @GetMapping("/supprimer/{id}")
    public String deleteService(@PathVariable Long id) {
        ServiceSupplementaire service = serviceService.getServiceById(id);
        if (service != null) {
            Long factureId = service.getFacture().getId();
            serviceService.deleteService(id);
            return "redirect:/services/facture/" + factureId;
        }
        return "redirect:/services";
    }
    
    @GetMapping("/rechercher")
    public String searchServices(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) Long factureId,
            Model model) {
        
        List<ServiceSupplementaire> services;
        
        if (type != null && !type.isEmpty()) {
            services = serviceService.getServicesByType(type);
        } else if (factureId != null) {
            services = serviceService.getServicesByFactureId(factureId);
        } else {
            services = serviceService.getAllServices();
        }
        
        model.addAttribute("services", services);
        model.addAttribute("total", services.size());
        model.addAttribute("types", new String[]{
            "PETIT_DEJEUNER", "DEJEUNER", "DINER", "SPA", "MINIBAR", 
            "BLANCHISSERIE", "PARKING", "EXCURSION", "ROOM_SERVICE"
        });
        
        return "service/list";
    }
}
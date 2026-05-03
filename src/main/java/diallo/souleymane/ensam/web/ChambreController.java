package diallo.souleymane.ensam.web;

import diallo.souleymane.ensam.entities.Chambre;
import diallo.souleymane.ensam.service.ChambreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/chambres")
public class ChambreController {
    
    @Autowired
    private ChambreService chambreService;
    
    @GetMapping
    public String listChambres(Model model) {
        List<Chambre> chambres = chambreService.getAllChambres();
        model.addAttribute("chambres", chambres);
        model.addAttribute("total", chambres.size());
        model.addAttribute("disponibles", chambreService.countChambresDisponibles());
        model.addAttribute("occupees", chambreService.countChambresOccupees());
        return "chambre/list";
    }
    
    @GetMapping("/disponibles")
    public String listChambresDisponibles(Model model) {
        List<Chambre> chambres = chambreService.getChambresDisponibles();
        model.addAttribute("chambres", chambres);
        model.addAttribute("total", chambres.size());
        return "chambre/list";
    }
    
    @GetMapping("/occupees")
    public String listChambresOccupees(Model model) {
        List<Chambre> chambres = chambreService.getChambresOccupees();
        model.addAttribute("chambres", chambres);
        model.addAttribute("total", chambres.size());
        return "chambre/list";
    }
    
    @GetMapping("/nouveau")
    public String showCreateForm(Model model) {
        model.addAttribute("chambre", new Chambre());
        model.addAttribute("types", new String[]{"Simple", "Double", "Suite", "Familiale"});
        return "chambre/form";
    }
    
    @PostMapping("/enregistrer")
    public String saveChambre(@ModelAttribute Chambre chambre) {
        try {
            if (chambre.getId() == null) {
                chambreService.createChambre(chambre);
            } else {
                chambreService.updateChambre(chambre);
            }
            return "redirect:/chambres";
        } catch (RuntimeException e) {
            return "redirect:/chambres/nouveau?error=" + e.getMessage();
        }
    }
    
    @GetMapping("/editer/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Chambre chambre = chambreService.getChambreById(id);
        if (chambre == null) {
            return "redirect:/chambres";
        }
        model.addAttribute("chambre", chambre);
        model.addAttribute("types", new String[]{"Simple", "Double", "Suite", "Familiale"});
        return "chambre/form";
    }
    
    @GetMapping("/supprimer/{id}")
    public String deleteChambre(@PathVariable Long id) {
        chambreService.deleteChambre(id);
        return "redirect:/chambres";
    }
    
    @GetMapping("/rechercher")
    public String searchChambres(@RequestParam(required = false) String type, Model model) {
        if (type != null && !type.isEmpty()) {
            List<Chambre> chambres = chambreService.getChambresByType(type);
            model.addAttribute("chambres", chambres);
        } else {
            model.addAttribute("chambres", chambreService.getAllChambres());
        }
        model.addAttribute("types", new String[]{"Simple", "Double", "Suite", "Familiale"});
        return "chambre/list";
    }
}
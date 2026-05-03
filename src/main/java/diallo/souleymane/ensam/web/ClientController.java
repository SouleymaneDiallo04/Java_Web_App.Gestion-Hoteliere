package diallo.souleymane.ensam.web;

import diallo.souleymane.ensam.entities.Client;
import diallo.souleymane.ensam.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/clients")
public class ClientController {
    
    @Autowired
    private ClientService clientService;
    
    @GetMapping
    public String listClients(Model model) {
        List<Client> clients = clientService.getAllClients();
        model.addAttribute("clients", clients);
        model.addAttribute("total", clients.size());
        return "client/list";
    }
    
    @GetMapping("/nouveau")
    public String showCreateForm(Model model) {
        model.addAttribute("client", new Client());
        return "client/form";
    }
    
    @PostMapping("/enregistrer")
    public String saveClient(@ModelAttribute Client client) {
        try {
            if (client.getId() == null) {
                clientService.createClient(client);
            } else {
                clientService.updateClient(client);
            }
            return "redirect:/clients";
        } catch (RuntimeException e) {
            return "redirect:/clients/nouveau?error=" + e.getMessage();
        }
    }
    
    @GetMapping("/editer/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Client client = clientService.getClientById(id);
        if (client == null) {
            return "redirect:/clients";
        }
        model.addAttribute("client", client);
        return "client/form";
    }
    
    @GetMapping("/supprimer/{id}")
    public String deleteClient(@PathVariable Long id) {
        clientService.deleteClient(id);
        return "redirect:/clients";
    }
    
    @GetMapping("/rechercher")
    public String searchClients(@RequestParam(required = false) String nom, 
                               @RequestParam(required = false) String prenom, 
                               Model model) {
        List<Client> clients;
        if (nom != null && !nom.isEmpty()) {
            clients = clientService.searchClientsByNom(nom);
        } else if (prenom != null && !prenom.isEmpty()) {
            clients = clientService.searchClientsByPrenom(prenom);
        } else {
            clients = clientService.getAllClients();
        }
        model.addAttribute("clients", clients);
        model.addAttribute("total", clients.size());
        return "client/list";
    }
    
    @GetMapping("/details/{id}")
    public String showClientDetails(@PathVariable Long id, Model model) {
        Client client = clientService.getClientById(id);
        if (client == null) {
            return "redirect:/clients";
        }
        model.addAttribute("client", client);
        return "client/details";
    }
}
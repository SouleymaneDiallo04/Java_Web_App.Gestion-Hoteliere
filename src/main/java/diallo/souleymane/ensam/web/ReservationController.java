package diallo.souleymane.ensam.web;

import diallo.souleymane.ensam.entities.Chambre;
import diallo.souleymane.ensam.entities.Client;
import diallo.souleymane.ensam.entities.Reservation;
import diallo.souleymane.ensam.service.ChambreService;
import diallo.souleymane.ensam.service.ClientService;
import diallo.souleymane.ensam.service.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@Controller
@RequestMapping("/reservations")
public class ReservationController {

    @Autowired
    private ReservationService reservationService;

    @Autowired
    private ChambreService chambreService;

    @Autowired
    private ClientService clientService;

    @GetMapping
    public String listReservations(Model model) {
        List<Reservation> reservations = reservationService.getAllReservations();
        model.addAttribute("reservations", reservations);
        model.addAttribute("total", reservations.size());
        model.addAttribute("actives", reservationService.countReservationsByStatut("CONFIRMEE"));
        model.addAttribute("annulees", reservationService.countReservationsByStatut("ANNULEE"));
        model.addAttribute("terminees", reservationService.countReservationsByStatut("TERMINEE"));
        return "reservation/list";
    }

    @GetMapping("/actives")
    public String listReservationsActives(Model model) {
        List<Reservation> reservations = reservationService.getReservationsActives();
        model.addAttribute("reservations", reservations);
        model.addAttribute("total", reservations.size());
        return "reservation/list";
    }

    @GetMapping("/nouveau")
    public String showCreateForm(Model model) {
        model.addAttribute("reservation", new Reservation());

        // Liste des chambres disponibles
        List<Chambre> chambresDisponibles = chambreService.getChambresDisponibles();
        model.addAttribute("chambres", chambresDisponibles);

        // Liste des clients
        List<Client> clients = clientService.getAllClients();
        model.addAttribute("clients", clients);

        model.addAttribute("typesChambre", new String[]{"Simple", "Double", "Suite", "Familiale"});

        return "reservation/form";
    }

    @PostMapping("/enregistrer")
    public String saveReservation(@ModelAttribute Reservation reservation,
                                 @RequestParam Long clientId,
                                 @RequestParam Long chambreId) {
        try {
            // Récupérer le client et la chambre
            Client client = clientService.getClientById(clientId);
            Chambre chambre = chambreService.getChambreById(chambreId);

            reservation.setClient(client);
            reservation.setChambre(chambre);

            // Vérifier la disponibilité
            boolean disponible = reservationService.isChambreDisponible(
                chambreId, 
                reservation.getDateArrivee(), 
                reservation.getDateDepart()
            );

            if (!disponible) {
                return "redirect:/reservations/nouveau?error=Chambre non disponible pour ces dates";
            }

            reservationService.createReservation(reservation);
            return "redirect:/reservations";
        } catch (RuntimeException e) {
            return "redirect:/reservations/nouveau?error=" + e.getMessage();
        }
    }

    @GetMapping("/editer/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Reservation reservation = reservationService.getReservationById(id);
        if (reservation == null) {
            return "redirect:/reservations";
        }

        model.addAttribute("reservation", reservation);
        model.addAttribute("chambres", chambreService.getAllChambres());
        model.addAttribute("clients", clientService.getAllClients());
        model.addAttribute("statuts", new String[]{"CONFIRMEE", "ANNULEE", "TERMINEE"});

        return "reservation/form";
    }

    @GetMapping("/supprimer/{id}")
    public String deleteReservation(@PathVariable Long id) {
        reservationService.deleteReservation(id);
        return "redirect:/reservations";
    }

    @GetMapping("/annuler/{id}")
    public String annulerReservation(@PathVariable Long id) {
        reservationService.annulerReservation(id);
        return "redirect:/reservations";
    }

    @GetMapping("/terminer/{id}")
    public String terminerReservation(@PathVariable Long id) {
        reservationService.terminerReservation(id);
        return "redirect:/reservations";
    }

    @GetMapping("/details/{id}")
    public String showReservationDetails(@PathVariable Long id, Model model) {
        Reservation reservation = reservationService.getReservationById(id);
        if (reservation == null) {
            return "redirect:/reservations";
        }

        model.addAttribute("reservation", reservation);
        model.addAttribute("nombreNuits", reservation.getNombreNuits());
        model.addAttribute("montantTotal", reservation.getNombreNuits() * 
                                            reservation.getChambre().getPrixParNuit());

        return "reservation/details";
    }

    @GetMapping("/rechercher")
    public String searchReservations(
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date dateDebut,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date dateFin,
            @RequestParam(required = false) String statut,
            Model model) {

        List<Reservation> reservations;

        if (dateDebut != null && dateFin != null) {
            reservations = reservationService.getReservationsByDateRange(dateDebut, dateFin);
        } else if (statut != null && !statut.isEmpty()) {
            reservations = reservationService.getReservationsByStatut(statut);
        } else {
            reservations = reservationService.getAllReservations();
        }

        model.addAttribute("reservations", reservations);
        model.addAttribute("total", reservations.size());
        model.addAttribute("statuts", new String[]{"CONFIRMEE", "ANNULEE", "TERMINEE"});

        return "reservation/list";
    }
}
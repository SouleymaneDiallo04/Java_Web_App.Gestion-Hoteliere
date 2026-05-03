package diallo.souleymane.ensam.service;

import diallo.souleymane.ensam.dao.ServiceSupplementaireDao;
import diallo.souleymane.ensam.entities.Facture;
import diallo.souleymane.ensam.entities.ServiceSupplementaire;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
@Transactional
public class ServiceSupplementaireService {
    
    @Autowired
    private ServiceSupplementaireDao serviceSupplementaireDao;
    
    @Autowired
    private FactureService factureService;
    
    public ServiceSupplementaire createService(ServiceSupplementaire service, Long factureId) {
        Facture facture = factureService.getFactureById(factureId);
        if (facture == null) {
            throw new RuntimeException("Facture non trouvée");
        }
        
        service.setFacture(facture);
        service.setDateService(new Date());
        
        ServiceSupplementaire savedService = serviceSupplementaireDao.save(service);
        
        // Mettre à jour le total de la facture
        facture.calculerTotal();
        factureService.updateFacture(facture);
        
        return savedService;
    }
    
    public ServiceSupplementaire updateService(ServiceSupplementaire service) {
        ServiceSupplementaire updatedService = serviceSupplementaireDao.update(service);
        
        // Mettre à jour le total de la facture
        if (updatedService.getFacture() != null) {
            updatedService.getFacture().calculerTotal();
            factureService.updateFacture(updatedService.getFacture());
        }
        
        return updatedService;
    }
    
    public void deleteService(Long id) {
        ServiceSupplementaire service = getServiceById(id);
        if (service != null) {
            Facture facture = service.getFacture();
            serviceSupplementaireDao.delete(id);
            
            // Mettre à jour le total de la facture
            if (facture != null) {
                facture.calculerTotal();
                factureService.updateFacture(facture);
            }
        }
    }
    
    public ServiceSupplementaire getServiceById(Long id) {
        return serviceSupplementaireDao.findById(id);
    }
    
    public List<ServiceSupplementaire> getAllServices() {
        return serviceSupplementaireDao.findAll();
    }
    
    public List<ServiceSupplementaire> getServicesByFactureId(Long factureId) {
        return serviceSupplementaireDao.findByFactureId(factureId);
    }
    
    public List<ServiceSupplementaire> getServicesByType(String type) {
        return serviceSupplementaireDao.findByType(type);
    }
    
    public List<ServiceSupplementaire> getServicesByDate(Date date) {
        return serviceSupplementaireDao.findByDateService(date);
    }
    
    public Double getTotalServicesByFacture(Long factureId) {
        return serviceSupplementaireDao.getTotalServicesByFacture(factureId);
    }
    
    public long countServices() {
        return getAllServices().size();
    }
    
    public Double getTotalRevenusServices() {
        List<ServiceSupplementaire> services = getAllServices();
        return services.stream()
            .mapToDouble(ServiceSupplementaire::getPrix)
            .sum();
    }
}
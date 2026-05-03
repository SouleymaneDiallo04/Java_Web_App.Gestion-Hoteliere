package diallo.souleymane.ensam.dao;

import diallo.souleymane.ensam.entities.ServiceSupplementaire;
import java.util.Date;
import java.util.List;

public interface ServiceSupplementaireDao extends GenericDao<ServiceSupplementaire, Long> {
    List<ServiceSupplementaire> findByFactureId(Long factureId);
    List<ServiceSupplementaire> findByType(String type);
    List<ServiceSupplementaire> findByDateService(Date date); // AJOUTÉE
    Double getTotalServicesByFacture(Long factureId); // AJOUTÉE
}
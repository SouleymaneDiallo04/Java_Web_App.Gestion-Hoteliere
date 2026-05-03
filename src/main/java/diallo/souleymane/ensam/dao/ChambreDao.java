package diallo.souleymane.ensam.dao;

import diallo.souleymane.ensam.entities.Chambre;
import java.util.List;

public interface ChambreDao extends GenericDao<Chambre, Long> {
    List<Chambre> findByDisponible(boolean disponible);
    Chambre findByNumero(String numero);
    List<Chambre> findByType(String type);
    List<Chambre> findByPrixBetween(Double min, Double max);
}
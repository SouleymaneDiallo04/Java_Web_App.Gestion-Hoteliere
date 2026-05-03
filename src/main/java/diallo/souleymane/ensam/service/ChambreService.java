package diallo.souleymane.ensam.service;

import diallo.souleymane.ensam.dao.ChambreDao;
import diallo.souleymane.ensam.entities.Chambre;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ChambreService {
    
    @Autowired
    private ChambreDao chambreDao;
    
    public Chambre createChambre(Chambre chambre) {
        // Vérifier l'unicité du numéro
        Chambre existing = chambreDao.findByNumero(chambre.getNumero());
        if (existing != null) {
            throw new RuntimeException("Une chambre avec le numéro " + chambre.getNumero() + " existe déjà");
        }
        return chambreDao.save(chambre);
    }
    
    public Chambre updateChambre(Chambre chambre) {
        return chambreDao.update(chambre);
    }
    
    public void deleteChambre(Long id) {
        chambreDao.delete(id);
    }
    
    public Chambre getChambreById(Long id) {
        return chambreDao.findById(id);
    }
    
    public List<Chambre> getAllChambres() {
        return chambreDao.findAll();
    }
    
    public List<Chambre> getChambresDisponibles() {
        return chambreDao.findByDisponible(true);
    }
    
    public List<Chambre> getChambresOccupees() {
        return chambreDao.findByDisponible(false);
    }
    
    public List<Chambre> getChambresByType(String type) {
        return chambreDao.findByType(type);
    }
    
    public Chambre getChambreByNumero(String numero) {
        return chambreDao.findByNumero(numero);
    }
    
    public long countChambresDisponibles() {
        return chambreDao.findByDisponible(true).size();
    }
    
    public long countChambresOccupees() {
        return chambreDao.findByDisponible(false).size();
    }
}
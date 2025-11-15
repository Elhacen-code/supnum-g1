package universite_api.Student.Managment.API.service;

import universite_api.Student.Managment.API.dao.EtudiantRepository;
import universite_api.Student.Managment.API.dto.EtudiantDto;
import universite_api.Student.Managment.API.model.*;
import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

@Service
// @RequiredArgsConstructor
public class EtudiantService {
    private final Map<Long, Etudiant> etudiants = new HashMap<>();
    private long nextId = 1;

    @Autowired
    private EtudiantRepository repository;
    
    // Récupérer tous les étudiants
    public List<Etudiant> getAllEtudiants() {
        return repository.findAll();
    }
    
    // Récupérer un étudiant par ID
    public Etudiant getEtudiantById(Long id) {
        return etudiants.get(id);
    }
    
    // Ajouter un nouvel étudiant
    public Etudiant ajouterEtudiant(EtudiantDto etudiantDto) {
        Etudiant etudiant = new Etudiant();
        etudiant.setAnnee(etudiantDto.getAnnee());
        etudiant.setEmail(etudiantDto.getEmail());
        etudiant.setFiliere(etudiantDto.getFiliere());
        etudiant.setNom(etudiantDto.getNom());
        etudiant.setPrenom(etudiantDto.getPrenom());
        return repository.save(etudiant) ;
    }
    
    // Modifier un étudiant
    public Etudiant modifierEtudiant(Long id, Etudiant etudiant) {
        if (!etudiants.containsKey(id)) {
            return null;
        }
        etudiant.setId(id);
        etudiants.put(id, etudiant);
        return etudiant;
    }
    
    // Supprimer un étudiant
    public boolean supprimerEtudiant(Long id) {
        return etudiants.remove(id) != null;
    }
}
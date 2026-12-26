package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import java.util.List;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    ProjetServiceImpl projetService;

    @Test
    void testAddProjet() {
        // Arrange : préparer les données
        Projet projet = new Projet();
        projet.setSujet("Application de gestion des projets");

        when(projetRepository.save(projet)).thenReturn(projet);

        // Act : exécuter la méthode à tester
        Projet resultat = projetService.addProjet(projet);

        // Assert : vérifier le résultat
        assertEquals(projet, resultat);
        verify(projetRepository).save(projet);
    }

    
    @Test
    void testUpdateProjet() {
        // Arrange
        Projet projet = new Projet();
        projet.setId(1L);
        projet.setSujet("Projet modifié");

        when(projetRepository.save(projet)).thenReturn(projet);

        // Act
        Projet resultat = projetService.updateProjet(projet);

        // Assert
        assertEquals(projet, resultat);
        verify(projetRepository).save(projet);
    }

    @Test
    void testDeleteProjet() {
        // Arrange
        Long id = 1L;

        // Act
        projetService.deleteProjet(id);

        // Assert
        verify(projetRepository).deleteById(id);
    }

    @Test
    void testGetProjetById() {
        // Arrange
        Long id = 1L;
        Projet projet = new Projet();
        projet.setId(id);
        projet.setSujet("Application de gestion des projets");

        when(projetRepository.findById(id))
                .thenReturn(java.util.Optional.of(projet));

        // Act
        Projet resultat = projetService.getProjetById(id);

        // Assert
        assertEquals(projet, resultat);
        verify(projetRepository).findById(id);
    }

    @Test
    void testGetProjetByIdNotFound() {
        // Arrange
        Long id = 99L;

        when(projetRepository.findById(id))
                .thenReturn(java.util.Optional.empty());

        // Act
        Projet resultat = projetService.getProjetById(id);

        // Assert
        assertEquals(null, resultat);
        verify(projetRepository).findById(id);
    }

    @Test
    void testGetAllProjets() {
        // Arrange
        List<Projet> projets = List.of(
                new Projet(),
                new Projet()
        );

        when(projetRepository.findAll()).thenReturn(projets);

        // Act
        List<Projet> resultat = projetService.getAllProjets();

        // Assert
        assertEquals(2, resultat.size());
        assertEquals(projets, resultat);
        verify(projetRepository).findAll();
    }


}

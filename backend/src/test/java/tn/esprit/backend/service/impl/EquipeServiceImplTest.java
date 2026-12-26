
package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;

import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    EquipeRepository equipeRepository;

    @Mock
    EntrepriseRepository entrepriseRepository;

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    EquipeServiceImpl equipeService;

    @Test
    void testAddEquipe() {
        // Arrange
        Equipe equipe = new Equipe();
        equipe.setNom("Equipe A");

        when(equipeRepository.save(equipe)).thenReturn(equipe);

        // Act
        Equipe resultat = equipeService.addEquipe(equipe);

        // Assert
        assertEquals(equipe, resultat);
        verify(equipeRepository).save(equipe);
    }

    @Test
    void testUpdateEquipe() {
        // Arrange
        Equipe equipe = new Equipe();
        equipe.setId(1L);
        equipe.setNom("Equipe modifiée");

        when(equipeRepository.save(equipe)).thenReturn(equipe);

        // Act
        Equipe resultat = equipeService.updateEquipe(equipe);

        // Assert
        assertEquals(equipe, resultat);
        verify(equipeRepository).save(equipe);
    }

    @Test
    void testDeleteEquipe() {
        // Arrange
        Long id = 1L;

        // Act
        equipeService.deleteEquipe(id);

        // Assert
        verify(equipeRepository).deleteById(id);
    }

    @Test
    void testGetEquipeById() {
        // Arrange
        Long id = 1L;
        Equipe equipe = new Equipe();
        equipe.setId(id);

        when(equipeRepository.findById(id))
                .thenReturn(Optional.of(equipe));

        // Act
        Equipe resultat = equipeService.getEquipeById(id);

        // Assert
        assertEquals(equipe, resultat);
        verify(equipeRepository).findById(id);
    }

    @Test
    void testGetEquipeByIdNotFound() {
        // Arrange
        Long id = 99L;

        when(equipeRepository.findById(id))
                .thenReturn(Optional.empty());

        // Act
        Equipe resultat = equipeService.getEquipeById(id);

        // Assert
        assertNull(resultat);
        verify(equipeRepository).findById(id);
    }

    @Test
    void testGetAllEquipes() {
        // Arrange
        List<Equipe> equipes = List.of(
                new Equipe(),
                new Equipe()
        );

        when(equipeRepository.findAll()).thenReturn(equipes);

        // Act
        List<Equipe> resultat = equipeService.getAllEquipes();

        // Assert
        assertEquals(2, resultat.size());
        assertEquals(equipes, resultat);
        verify(equipeRepository).findAll();
    }

    @Test
    void testGetEquipesByEntreprise() {
        // Arrange
        Long entrepriseId = 1L;

        List<Equipe> equipes = List.of(
                new Equipe(),
                new Equipe()
        );

        when(equipeRepository.findByEntrepriseId(entrepriseId))
                .thenReturn(equipes);

        // Act
        List<Equipe> resultat =
                equipeService.getEquipesByEntreprise(entrepriseId);

        // Assert
        assertEquals(2, resultat.size());
        assertEquals(equipes, resultat);
        verify(equipeRepository).findByEntrepriseId(entrepriseId);
    }

    @Test
    void testAssignEquipeToEntreprise() {
        // Arrange
        Long equipeId = 1L;
        Long entrepriseId = 2L;

        Equipe equipe = new Equipe();
        Entreprise entreprise = new Entreprise();

        when(equipeRepository.findById(equipeId))
                .thenReturn(Optional.of(equipe));

        when(entrepriseRepository.findById(entrepriseId))
                .thenReturn(Optional.of(entreprise));

        when(equipeRepository.save(equipe)).thenReturn(equipe);

        // Act
        Equipe resultat =
                equipeService.assignEquipeToEntreprise(equipeId, entrepriseId);

        // Assert
        assertEquals(entreprise, resultat.getEntreprise());
        verify(equipeRepository).findById(equipeId);
        verify(entrepriseRepository).findById(entrepriseId);
        verify(equipeRepository).save(equipe);
    }

    @Test
    void testAssignEquipeToProjet() {
        // Arrange
        Long equipeId = 1L;
        Long projetId = 2L;

        Equipe equipe = new Equipe();
        equipe.setProjets(new ArrayList<>());

        Projet projet = new Projet();

        when(equipeRepository.findById(equipeId))
                .thenReturn(Optional.of(equipe));

        when(projetRepository.findById(projetId))
                .thenReturn(Optional.of(projet));

        when(equipeRepository.save(equipe)).thenReturn(equipe);

        // Act
        Equipe resultat =
                equipeService.assignEquipeToProjet(equipeId, projetId);

        // Assert
        assertTrue(resultat.getProjets().contains(projet));
        verify(equipeRepository).findById(equipeId);
        verify(projetRepository).findById(projetId);
        verify(equipeRepository).save(equipe);
    }
}

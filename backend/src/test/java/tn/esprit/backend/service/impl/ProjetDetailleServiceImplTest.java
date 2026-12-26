
package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;

import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    ProjetDetailleRepository projetDetailleRepository;

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    ProjetDetailleServiceImpl projetDetailleService;

    @Test
    void testAddProjetDetaille() {
        // Arrange
        ProjetDetaille projetDetaille = new ProjetDetaille();

        when(projetDetailleRepository.save(projetDetaille))
                .thenReturn(projetDetaille);

        // Act
        ProjetDetaille resultat =
                projetDetailleService.addProjetDetaille(projetDetaille);

        // Assert
        assertEquals(projetDetaille, resultat);
        verify(projetDetailleRepository).save(projetDetaille);
    }

    @Test
    void testUpdateProjetDetaille() {
        // Arrange
        ProjetDetaille projetDetaille = new ProjetDetaille();

        when(projetDetailleRepository.save(projetDetaille))
                .thenReturn(projetDetaille);

        // Act
        ProjetDetaille resultat =
                projetDetailleService.updateProjetDetaille(projetDetaille);

        // Assert
        assertEquals(projetDetaille, resultat);
        verify(projetDetailleRepository).save(projetDetaille);
    }

    @Test
    void testDeleteProjetDetaille() {
        // Arrange
        Long id = 1L;

        // Act
        projetDetailleService.deleteProjetDetaille(id);

        // Assert
        verify(projetDetailleRepository).deleteById(id);
    }

    @Test
    void testGetProjetDetailleById() {
        // Arrange
        Long id = 1L;
        ProjetDetaille projetDetaille = new ProjetDetaille();

        when(projetDetailleRepository.findById(id))
                .thenReturn(Optional.of(projetDetaille));

        // Act
        ProjetDetaille resultat =
                projetDetailleService.getProjetDetailleById(id);

        // Assert
        assertEquals(projetDetaille, resultat);
        verify(projetDetailleRepository).findById(id);
    }

    @Test
    void testGetProjetDetailleByIdNotFound() {
        // Arrange
        Long id = 99L;

        when(projetDetailleRepository.findById(id))
                .thenReturn(Optional.empty());

        // Act
        ProjetDetaille resultat =
                projetDetailleService.getProjetDetailleById(id);

        // Assert
        assertNull(resultat);
        verify(projetDetailleRepository).findById(id);
    }

    @Test
    void testGetAllProjetsDetailles() {
        // Arrange
        List<ProjetDetaille> projetsDetailles = List.of(
                new ProjetDetaille(),
                new ProjetDetaille()
        );

        when(projetDetailleRepository.findAll())
                .thenReturn(projetsDetailles);

        // Act
        List<ProjetDetaille> resultat =
                projetDetailleService.getAllProjetsDetailles();

        // Assert
        assertEquals(2, resultat.size());
        assertEquals(projetsDetailles, resultat);
        verify(projetDetailleRepository).findAll();
    }

    @Test
    void testGetProjetDetaillesByProjet() {
        // Arrange
        Long projetId = 1L;

        List<ProjetDetaille> projetsDetailles = List.of(
                new ProjetDetaille(),
                new ProjetDetaille()
        );

        when(projetDetailleRepository.findByProjetId(projetId))
                .thenReturn(projetsDetailles);

        // Act
        List<ProjetDetaille> resultat =
                projetDetailleService.getProjetDetaillesByProjet(projetId);

        // Assert
        assertEquals(2, resultat.size());
        assertEquals(projetsDetailles, resultat);
        verify(projetDetailleRepository).findByProjetId(projetId);
    }

    @Test
    void testAssignProjetDetailleToProjet() {
        // Arrange
        Long projetDetailleId = 1L;
        Long projetId = 2L;

        ProjetDetaille projetDetaille = new ProjetDetaille();
        Projet projet = new Projet();

        when(projetDetailleRepository.findById(projetDetailleId))
                .thenReturn(Optional.of(projetDetaille));

        when(projetRepository.findById(projetId))
                .thenReturn(Optional.of(projet));

        when(projetDetailleRepository.save(projetDetaille))
                .thenReturn(projetDetaille);

        // Act
        ProjetDetaille resultat =
                projetDetailleService.assignProjetDetailleToProjet(
                        projetDetailleId, projetId
                );

        // Assert
        assertEquals(projet, resultat.getProjet());
        verify(projetDetailleRepository).findById(projetDetailleId);
        verify(projetRepository).findById(projetId);
        verify(projetDetailleRepository).save(projetDetaille);
    }
}

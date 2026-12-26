
package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    EntrepriseRepository entrepriseRepository;

    @InjectMocks
    EntrepriseServiceImpl entrepriseService;

    @Test
    void testAddEntreprise() {
        // Arrange
        Entreprise entreprise = new Entreprise();

        when(entrepriseRepository.save(entreprise))
                .thenReturn(entreprise);

        // Act
        Entreprise resultat = entrepriseService.addEntreprise(entreprise);

        // Assert
        assertEquals(entreprise, resultat);
        verify(entrepriseRepository).save(entreprise);
    }

    @Test
    void testUpdateEntreprise() {
        // Arrange
        Entreprise entreprise = new Entreprise();

        when(entrepriseRepository.save(entreprise))
                .thenReturn(entreprise);

        // Act
        Entreprise resultat = entrepriseService.updateEntreprise(entreprise);

        // Assert
        assertEquals(entreprise, resultat);
        verify(entrepriseRepository).save(entreprise);
    }

    @Test
    void testDeleteEntreprise() {
        // Arrange
        Long id = 1L;

        // Act
        entrepriseService.deleteEntreprise(id);

        // Assert
        verify(entrepriseRepository).deleteById(id);
    }

    @Test
    void testGetEntrepriseById() {
        // Arrange
        Long id = 1L;
        Entreprise entreprise = new Entreprise();

        when(entrepriseRepository.findById(id))
                .thenReturn(Optional.of(entreprise));

        // Act
        Entreprise resultat = entrepriseService.getEntrepriseById(id);

        // Assert
        assertEquals(entreprise, resultat);
        verify(entrepriseRepository).findById(id);
    }

    @Test
    void testGetEntrepriseByIdNotFound() {
        // Arrange
        Long id = 99L;

        when(entrepriseRepository.findById(id))
                .thenReturn(Optional.empty());

        // Act
        Entreprise resultat = entrepriseService.getEntrepriseById(id);

        // Assert
        assertEquals(null, resultat);
        verify(entrepriseRepository).findById(id);
    }

    @Test
    void testGetAllEntreprises() {
        // Arrange
        List<Entreprise> entreprises = List.of(
                new Entreprise(),
                new Entreprise()
        );

        when(entrepriseRepository.findAll())
                .thenReturn(entreprises);

        // Act
        List<Entreprise> resultat = entrepriseService.getAllEntreprises();

        // Assert
        assertEquals(2, resultat.size());
        assertEquals(entreprises, resultat);
        verify(entrepriseRepository).findAll();
    }
}

package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTest {

    @Mock
    private IEntrepriseService entrepriseService;

    @InjectMocks
    private EntrepriseController entrepriseController;

    @Test
    void addEntreprise_shouldReturnSavedEntreprise() {
        Entreprise entreprise = mock(Entreprise.class);
        when(entrepriseService.addEntreprise(entreprise)).thenReturn(entreprise);

        Entreprise result = entrepriseController.addEntreprise(entreprise);

        assertSame(entreprise, result);
        verify(entrepriseService).addEntreprise(entreprise);
    }

    @Test
    void updateEntreprise_shouldReturnUpdatedEntreprise() {
        Entreprise entreprise = mock(Entreprise.class);
        when(entrepriseService.updateEntreprise(entreprise)).thenReturn(entreprise);

        Entreprise result = entrepriseController.updateEntreprise(entreprise);

        assertSame(entreprise, result);
        verify(entrepriseService).updateEntreprise(entreprise);
    }

    @Test
    void deleteEntreprise_shouldCallService() {
        Long id = 1L;

        entrepriseController.deleteEntreprise(id);

        verify(entrepriseService).deleteEntreprise(id);
    }

    @Test
    void getEntrepriseById_shouldReturnEntreprise() {
        Long id = 1L;
        Entreprise entreprise = mock(Entreprise.class);
        when(entrepriseService.getEntrepriseById(id)).thenReturn(entreprise);

        Entreprise result = entrepriseController.getEntrepriseById(id);

        assertSame(entreprise, result);
        verify(entrepriseService).getEntrepriseById(id);
    }

    @Test
    void getAllEntreprises_shouldReturnList() {
        List<Entreprise> entreprises = List.of(mock(Entreprise.class));
        when(entrepriseService.getAllEntreprises()).thenReturn(entreprises);

        List<Entreprise> result = entrepriseController.getAllEntreprises();

        assertSame(entreprises, result);
        verify(entrepriseService).getAllEntreprises();
    }
}
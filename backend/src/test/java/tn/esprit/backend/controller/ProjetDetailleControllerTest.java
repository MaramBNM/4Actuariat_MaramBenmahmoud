package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {

    @Mock
    private IProjetDetailleService projetDetailleService;

    @InjectMocks
    private ProjetDetailleController projetDetailleController;

    @Test
    void addProjetDetaille_shouldReturnSavedProjetDetaille() {
        ProjetDetaille projetDetaille = mock(ProjetDetaille.class);
        when(projetDetailleService.addProjetDetaille(projetDetaille))
                .thenReturn(projetDetaille);

        ProjetDetaille result = projetDetailleController.addProjetDetaille(projetDetaille);

        assertSame(projetDetaille, result);
        verify(projetDetailleService).addProjetDetaille(projetDetaille);
    }

    @Test
    void updateProjetDetaille_shouldReturnUpdatedProjetDetaille() {
        ProjetDetaille projetDetaille = mock(ProjetDetaille.class);
        when(projetDetailleService.updateProjetDetaille(projetDetaille))
                .thenReturn(projetDetaille);

        ProjetDetaille result = projetDetailleController.updateProjetDetaille(projetDetaille);

        assertSame(projetDetaille, result);
        verify(projetDetailleService).updateProjetDetaille(projetDetaille);
    }

    @Test
    void deleteProjetDetaille_shouldCallService() {
        Long id = 1L;

        projetDetailleController.deleteProjetDetaille(id);

        verify(projetDetailleService).deleteProjetDetaille(id);
    }

    @Test
    void getProjetDetailleById_shouldReturnProjetDetaille() {
        Long id = 1L;
        ProjetDetaille projetDetaille = mock(ProjetDetaille.class);
        when(projetDetailleService.getProjetDetailleById(id)).thenReturn(projetDetaille);

        ProjetDetaille result = projetDetailleController.getProjetDetailleById(id);

        assertSame(projetDetaille, result);
        verify(projetDetailleService).getProjetDetailleById(id);
    }

    @Test
    void getAllProjetsDetailles_shouldReturnList() {
        List<ProjetDetaille> projets = List.of(mock(ProjetDetaille.class));
        when(projetDetailleService.getAllProjetsDetailles()).thenReturn(projets);

        List<ProjetDetaille> result = projetDetailleController.getAllProjetsDetailles();

        assertSame(projets, result);
        verify(projetDetailleService).getAllProjetsDetailles();
    }

    @Test
    void getProjetDetaillesByProjet_shouldReturnList() {
        Long projetId = 1L;
        List<ProjetDetaille> projets = List.of(mock(ProjetDetaille.class));
        when(projetDetailleService.getProjetDetaillesByProjet(projetId)).thenReturn(projets);

        List<ProjetDetaille> result = projetDetailleController.getProjetDetaillesByProjet(projetId);

        assertSame(projets, result);
        verify(projetDetailleService).getProjetDetaillesByProjet(projetId);
    }

    @Test
    void assignProjetDetailleToProjet_shouldReturnAssignedProjetDetaille() {
        Long projetDetailleId = 1L;
        Long projetId = 2L;
        ProjetDetaille projetDetaille = mock(ProjetDetaille.class);

        when(projetDetailleService.assignProjetDetailleToProjet(projetDetailleId, projetId))
                .thenReturn(projetDetaille);

        ProjetDetaille result = projetDetailleController
                .assignProjetDetailleToProjet(projetDetailleId, projetId);

        assertSame(projetDetaille, result);
        verify(projetDetailleService)
                .assignProjetDetailleToProjet(projetDetailleId, projetId);
    }
}
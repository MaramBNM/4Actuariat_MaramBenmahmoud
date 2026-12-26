package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {

    @Mock
    private IEquipeService equipeService;

    @InjectMocks
    private EquipeController equipeController;

    @Test
    void addEquipe_shouldReturnSavedEquipe() {
        Equipe equipe = mock(Equipe.class);
        when(equipeService.addEquipe(equipe)).thenReturn(equipe);

        Equipe result = equipeController.addEquipe(equipe);

        assertSame(equipe, result);
        verify(equipeService).addEquipe(equipe);
    }

    @Test
    void updateEquipe_shouldReturnUpdatedEquipe() {
        Equipe equipe = mock(Equipe.class);
        when(equipeService.updateEquipe(equipe)).thenReturn(equipe);

        Equipe result = equipeController.updateEquipe(equipe);

        assertSame(equipe, result);
        verify(equipeService).updateEquipe(equipe);
    }

    @Test
    void deleteEquipe_shouldCallService() {
        Long id = 1L;

        equipeController.deleteEquipe(id);

        verify(equipeService).deleteEquipe(id);
    }

    @Test
    void getEquipeById_shouldReturnEquipe() {
        Long id = 1L;
        Equipe equipe = mock(Equipe.class);
        when(equipeService.getEquipeById(id)).thenReturn(equipe);

        Equipe result = equipeController.getEquipeById(id);

        assertSame(equipe, result);
        verify(equipeService).getEquipeById(id);
    }

    @Test
    void getAllEquipes_shouldReturnList() {
        List<Equipe> equipes = List.of(mock(Equipe.class));
        when(equipeService.getAllEquipes()).thenReturn(equipes);

        List<Equipe> result = equipeController.getAllEquipes();

        assertSame(equipes, result);
        verify(equipeService).getAllEquipes();
    }

    @Test
    void getEquipesByEntreprise_shouldReturnList() {
        Long entrepriseId = 1L;
        List<Equipe> equipes = List.of(mock(Equipe.class));
        when(equipeService.getEquipesByEntreprise(entrepriseId)).thenReturn(equipes);

        List<Equipe> result = equipeController.getEquipesByEntreprise(entrepriseId);

        assertSame(equipes, result);
        verify(equipeService).getEquipesByEntreprise(entrepriseId);
    }

    @Test
    void assignEquipeToEntreprise_shouldReturnAssignedEquipe() {
        Long equipeId = 1L;
        Long entrepriseId = 2L;
        Equipe equipe = mock(Equipe.class);

        when(equipeService.assignEquipeToEntreprise(equipeId, entrepriseId))
                .thenReturn(equipe);

        Equipe result = equipeController.assignEquipeToEntreprise(equipeId, entrepriseId);

        assertSame(equipe, result);
        verify(equipeService).assignEquipeToEntreprise(equipeId, entrepriseId);
    }

    @Test
    void assignEquipeToProjet_shouldReturnAssignedEquipe() {
        Long equipeId = 1L;
        Long projetId = 2L;
        Equipe equipe = mock(Equipe.class);

        when(equipeService.assignEquipeToProjet(equipeId, projetId))
                .thenReturn(equipe);

        Equipe result = equipeController.assignEquipeToProjet(equipeId, projetId);

        assertSame(equipe, result);
        verify(equipeService).assignEquipeToProjet(equipeId, projetId);
    }
}
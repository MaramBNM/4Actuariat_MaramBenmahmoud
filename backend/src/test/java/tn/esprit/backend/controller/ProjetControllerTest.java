
package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {

    @Mock
    private IProjetService projetService;

    @InjectMocks
    private ProjetController projetController;

    @Test
    void testAddProjet() {
        Projet projet = new Projet();

        when(projetService.addProjet(projet)).thenReturn(projet);

        Projet result = projetController.addProjet(projet);

        assertSame(projet, result);
        verify(projetService, times(1)).addProjet(projet);
    }

    @Test
    void testUpdateProjet() {
        Projet projet = new Projet();

        when(projetService.updateProjet(projet)).thenReturn(projet);

        Projet result = projetController.updateProjet(projet);

        assertSame(projet, result);
        verify(projetService, times(1)).updateProjet(projet);
    }

    @Test
    void testDeleteProjet() {
        Long id = 1L;

        doNothing().when(projetService).deleteProjet(id);

        projetController.deleteProjet(id);

        verify(projetService, times(1)).deleteProjet(id);
    }

    @Test
    void testGetProjetById() {
        Long id = 1L;
        Projet projet = new Projet();

        when(projetService.getProjetById(id)).thenReturn(projet);

        Projet result = projetController.getProjetById(id);

        assertSame(projet, result);
        verify(projetService, times(1)).getProjetById(id);
    }

    @Test
    void testGetAllProjets() {
        List<Projet> projets = Arrays.asList(
                new Projet(),
                new Projet()
        );

        when(projetService.getAllProjets()).thenReturn(projets);

        List<Projet> result = projetController.getAllProjets();

        assertEquals(2, result.size());
        assertSame(projets, result);
        verify(projetService, times(1)).getAllProjets();
    }
}

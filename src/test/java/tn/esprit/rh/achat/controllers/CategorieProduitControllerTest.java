package tn.esprit.rh.achat.controllers;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.rh.achat.dto.ApiDtos.CategorieProduitDto;
import tn.esprit.rh.achat.entities.CategorieProduit;
import tn.esprit.rh.achat.services.ICategorieProduitService;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.AdditionalAnswers.returnsFirstArg;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CategorieProduitControllerTest {

    @Mock
    ICategorieProduitService service;

    @InjectMocks
    CategorieProduitController controller;

    private CategorieProduit entity(Long id, String code, String libelle) {
        CategorieProduit c = new CategorieProduit();
        c.setIdCategorieProduit(id);
        c.setCodeCategorie(code);
        c.setLibelleCategorie(libelle);
        return c;
    }

    private CategorieProduitDto dto(Long id, String code, String libelle) {
        CategorieProduitDto d = new CategorieProduitDto();
        d.setIdCategorieProduit(id);
        d.setCodeCategorie(code);
        d.setLibelleCategorie(libelle);
        return d;
    }

    @Test
    void getCategorieProduit_returnsMappedList() {
        when(service.retrieveAllCategorieProduits()).thenReturn(Arrays.asList(
                entity(1L, "C1", "Laitiers"), entity(2L, "C2", "Boulangerie")));

        List<CategorieProduitDto> result = controller.getCategorieProduit();

        assertEquals(2, result.size());
        assertEquals("C1", result.get(0).getCodeCategorie());
        assertEquals("Boulangerie", result.get(1).getLibelleCategorie());
    }

    @Test
    void retrieveCategorieProduit_returnsMappedEntity() {
        when(service.retrieveCategorieProduit(1L)).thenReturn(entity(1L, "C1", "Laitiers"));

        CategorieProduitDto result = controller.retrieveCategorieProduit(1L);

        assertEquals(1L, result.getIdCategorieProduit());
        assertEquals("Laitiers", result.getLibelleCategorie());
    }

    @Test
    void addCategorieProduit_savesAndReturnsDto() {
        when(service.addCategorieProduit(any(CategorieProduit.class))).thenAnswer(returnsFirstArg());

        CategorieProduitDto result = controller.addCategorieProduit(dto(null, "C3", "Boissons"));

        assertEquals("C3", result.getCodeCategorie());
        assertEquals("Boissons", result.getLibelleCategorie());
    }

    @Test
    void removeCategorieProduit_delegatesToService() {
        controller.removeCategorieProduit(5L);

        verify(service).deleteCategorieProduit(5L);
    }

    @Test
    void modifyCategorieProduit_returnsUpdatedDto() {
        when(service.updateCategorieProduit(any(CategorieProduit.class))).thenAnswer(returnsFirstArg());

        CategorieProduitDto result = controller.modifyCategorieProduit(dto(1L, "C1", "Produits laitiers"));

        assertEquals(1L, result.getIdCategorieProduit());
        assertEquals("Produits laitiers", result.getLibelleCategorie());
    }
}

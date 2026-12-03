package tn.esprit.rh.achat.controllers;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.rh.achat.dto.ApiDtos.ReglementDto;
import tn.esprit.rh.achat.entities.Facture;
import tn.esprit.rh.achat.entities.Reglement;
import tn.esprit.rh.achat.services.IReglementService;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.AdditionalAnswers.returnsFirstArg;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ReglementRestControllerTest {

    @Mock
    IReglementService reglementService;

    @InjectMocks
    ReglementRestController controller;

    private Reglement entity(Long id, float montantPaye) {
        Reglement r = new Reglement();
        r.setIdReglement(id);
        r.setMontantPaye(montantPaye);
        return r;
    }

    @Test
    void addReglement_savesAndReturnsDto() {
        when(reglementService.addReglement(any(Reglement.class))).thenAnswer(returnsFirstArg());

        ReglementDto input = new ReglementDto();
        input.setMontantPaye(80f);
        input.setFactureId(2L);

        ReglementDto result = controller.addReglement(input);

        assertEquals(80f, result.getMontantPaye(), 0.001f);
        assertEquals(2L, result.getFactureId());
    }

    @Test
    void getReglement_returnsMappedList() {
        when(reglementService.retrieveAllReglements()).thenReturn(Arrays.asList(
                entity(1L, 50f), entity(2L, 70f)));

        List<ReglementDto> result = controller.getReglement();

        assertEquals(2, result.size());
        assertEquals(70f, result.get(1).getMontantPaye(), 0.001f);
    }

    @Test
    void retrieveReglement_returnsMappedEntityWithInvoiceId() {
        Reglement r = entity(1L, 50f);
        Facture facture = new Facture();
        facture.setIdFacture(9L);
        r.setFacture(facture);
        when(reglementService.retrieveReglement(1L)).thenReturn(r);

        ReglementDto result = controller.retrieveReglement(1L);

        assertEquals(1L, result.getIdReglement());
        assertEquals(9L, result.getFactureId());
    }

    @Test
    void retrieveReglementByFacture_returnsMappedList() {
        when(reglementService.retrieveReglementByFacture(9L)).thenReturn(Arrays.asList(
                entity(1L, 50f), entity(2L, 70f)));

        List<ReglementDto> result = controller.retrieveReglementByFacture(9L);

        assertEquals(2, result.size());
        assertEquals(1L, result.get(0).getIdReglement());
    }

    @Test
    void getChiffreAffaireEntreDeuxDate_returnsServiceValue() {
        Date start = new Date(0L);
        Date end = new Date();
        when(reglementService.getChiffreAffaireEntreDeuxDate(start, end)).thenReturn(1200f);

        assertEquals(1200f, controller.getChiffreAffaireEntreDeuxDate(start, end), 0.001f);
    }

    @Test
    void getChiffreAffaireEntreDeuxDate_returnsZeroWhenServiceFails() {
        Date start = new Date(0L);
        Date end = new Date();
        when(reglementService.getChiffreAffaireEntreDeuxDate(start, end))
                .thenThrow(new RuntimeException("boom"));

        assertEquals(0f, controller.getChiffreAffaireEntreDeuxDate(start, end), 0.001f);
    }
}

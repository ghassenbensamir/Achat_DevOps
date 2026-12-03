package tn.esprit.rh.achat.controllers;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.rh.achat.dto.ApiDtos.DetailFactureDto;
import tn.esprit.rh.achat.dto.ApiDtos.FactureDto;
import tn.esprit.rh.achat.entities.Facture;
import tn.esprit.rh.achat.entities.Fournisseur;
import tn.esprit.rh.achat.services.IFactureService;

import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.AdditionalAnswers.returnsFirstArg;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FactureRestControllerTest {

    @Mock
    IFactureService factureService;

    @InjectMocks
    FactureRestController controller;

    private Facture entity(Long id, float montant) {
        Facture f = new Facture();
        f.setIdFacture(id);
        f.setMontantFacture(montant);
        return f;
    }

    @Test
    void getFactures_returnsMappedList() {
        when(factureService.retrieveAllFactures()).thenReturn(Arrays.asList(
                entity(1L, 100f), entity(2L, 250f)));

        List<FactureDto> result = controller.getFactures();

        assertEquals(2, result.size());
        assertEquals(100f, result.get(0).getMontantFacture(), 0.001f);
        assertEquals(2L, result.get(1).getIdFacture());
    }

    @Test
    void retrieveFacture_returnsMappedEntityWithSupplierId() {
        Facture f = entity(1L, 100f);
        Fournisseur fournisseur = new Fournisseur();
        fournisseur.setIdFournisseur(6L);
        f.setFournisseur(fournisseur);
        when(factureService.retrieveFacture(1L)).thenReturn(f);

        FactureDto result = controller.retrieveFacture(1L);

        assertEquals(1L, result.getIdFacture());
        assertEquals(6L, result.getFournisseurId());
    }

    @Test
    void addFacture_savesAndReturnsDto() {
        when(factureService.addFacture(any(Facture.class))).thenAnswer(returnsFirstArg());

        FactureDto input = new FactureDto();
        input.setMontantFacture(300f);
        input.setFournisseurId(6L);
        DetailFactureDto detail = new DetailFactureDto();
        detail.setQteCommandee(2);
        detail.setProduitId(3L);
        input.setDetailsFacture(Collections.singletonList(detail));

        FactureDto result = controller.addFacture(input);

        assertEquals(300f, result.getMontantFacture(), 0.001f);
        assertEquals(6L, result.getFournisseurId());
        assertEquals(1, result.getDetailsFacture().size());
        assertEquals(3L, result.getDetailsFacture().get(0).getProduitId());
    }

    @Test
    void cancelFacture_delegatesToService() {
        controller.cancelFacture(5L);

        verify(factureService).cancelFacture(5L);
    }

    @Test
    void getFactureByFournisseur_returnsMappedList() {
        when(factureService.getFacturesByFournisseur(6L)).thenReturn(Arrays.asList(
                entity(1L, 100f), entity(2L, 250f)));

        List<FactureDto> result = controller.getFactureByFournisseur(6L);

        assertEquals(2, result.size());
        assertEquals(1L, result.get(0).getIdFacture());
    }

    @Test
    void assignOperateurToFacture_delegatesToService() {
        controller.assignOperateurToFacture(3L, 4L);

        verify(factureService).assignOperateurToFacture(3L, 4L);
    }

    @Test
    void pourcentageRecouvrement_returnsServiceValue() {
        Date start = new Date(0L);
        Date end = new Date();
        when(factureService.pourcentageRecouvrement(start, end)).thenReturn(42.5f);

        assertEquals(42.5f, controller.pourcentageRecouvrement(start, end), 0.001f);
    }

    @Test
    void pourcentageRecouvrement_returnsZeroWhenServiceFails() {
        Date start = new Date(0L);
        Date end = new Date();
        when(factureService.pourcentageRecouvrement(start, end)).thenThrow(new RuntimeException("boom"));

        assertEquals(0f, controller.pourcentageRecouvrement(start, end), 0.001f);
    }
}

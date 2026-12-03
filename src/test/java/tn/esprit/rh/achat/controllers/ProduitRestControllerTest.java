package tn.esprit.rh.achat.controllers;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.rh.achat.dto.ApiDtos.ProduitDto;
import tn.esprit.rh.achat.entities.CategorieProduit;
import tn.esprit.rh.achat.entities.Produit;
import tn.esprit.rh.achat.entities.Stock;
import tn.esprit.rh.achat.services.IProduitService;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.AdditionalAnswers.returnsFirstArg;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProduitRestControllerTest {

    @Mock
    IProduitService produitService;

    @InjectMocks
    ProduitRestController controller;

    private Produit entity(Long id, String code, String libelle, float prix) {
        Produit p = new Produit();
        p.setIdProduit(id);
        p.setCodeProduit(code);
        p.setLibelleProduit(libelle);
        p.setPrix(prix);
        return p;
    }

    private ProduitDto dto(Long id, String code, String libelle, float prix) {
        ProduitDto d = new ProduitDto();
        d.setIdProduit(id);
        d.setCodeProduit(code);
        d.setLibelleProduit(libelle);
        d.setPrix(prix);
        return d;
    }

    @Test
    void getProduits_returnsMappedList() {
        when(produitService.retrieveAllProduits()).thenReturn(Arrays.asList(
                entity(1L, "P1", "Lait", 2.5f), entity(2L, "P2", "Pain", 1.0f)));

        List<ProduitDto> result = controller.getProduits();

        assertEquals(2, result.size());
        assertEquals("P1", result.get(0).getCodeProduit());
        assertEquals("Pain", result.get(1).getLibelleProduit());
    }

    @Test
    void retrieveProduit_returnsMappedEntityWithRelationIds() {
        Produit p = entity(1L, "P1", "Lait", 2.5f);
        Stock stock = new Stock();
        stock.setIdStock(7L);
        p.setStock(stock);
        CategorieProduit categorie = new CategorieProduit();
        categorie.setIdCategorieProduit(8L);
        p.setCategorieProduit(categorie);
        when(produitService.retrieveProduit(1L)).thenReturn(p);

        ProduitDto result = controller.retrieveProduit(1L);

        assertEquals(1L, result.getIdProduit());
        assertEquals(2.5f, result.getPrix(), 0.001f);
        assertEquals(7L, result.getStockId());
        assertEquals(8L, result.getCategorieProduitId());
    }

    @Test
    void addProduit_savesAndReturnsDto() {
        when(produitService.addProduit(any(Produit.class))).thenAnswer(returnsFirstArg());

        ProduitDto input = dto(null, "P3", "Jus", 3.0f);
        input.setStockId(4L);
        input.setCategorieProduitId(5L);

        ProduitDto result = controller.addProduit(input);

        assertEquals("P3", result.getCodeProduit());
        assertEquals(4L, result.getStockId());
        assertEquals(5L, result.getCategorieProduitId());
    }

    @Test
    void removeProduit_delegatesToService() {
        controller.removeProduit(5L);

        verify(produitService).deleteProduit(5L);
    }

    @Test
    void modifyProduit_returnsUpdatedDto() {
        when(produitService.updateProduit(any(Produit.class))).thenAnswer(returnsFirstArg());

        ProduitDto result = controller.modifyProduit(dto(1L, "P1", "Lait demi-ecreme", 2.8f));

        assertEquals(1L, result.getIdProduit());
        assertEquals("Lait demi-ecreme", result.getLibelleProduit());
    }

    @Test
    void assignProduitToStock_delegatesToService() {
        controller.assignProduitToStock(1L, 2L);

        verify(produitService).assignProduitToStock(1L, 2L);
    }
}

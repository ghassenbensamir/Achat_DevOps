package tn.esprit.rh.achat.controllers;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.rh.achat.dto.ApiDtos.StockDto;
import tn.esprit.rh.achat.entities.Stock;
import tn.esprit.rh.achat.services.IStockService;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.AdditionalAnswers.returnsFirstArg;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StockRestControllerTest {

    @Mock
    IStockService stockService;

    @InjectMocks
    StockRestController controller;

    private Stock entity(Long id, String libelle, int qte, int qteMin) {
        Stock s = new Stock();
        s.setIdStock(id);
        s.setLibelleStock(libelle);
        s.setQte(qte);
        s.setQteMin(qteMin);
        return s;
    }

    private StockDto dto(Long id, String libelle, int qte, int qteMin) {
        StockDto d = new StockDto();
        d.setIdStock(id);
        d.setLibelleStock(libelle);
        d.setQte(qte);
        d.setQteMin(qteMin);
        return d;
    }

    @Test
    void getStocks_returnsMappedList() {
        when(stockService.retrieveAllStocks()).thenReturn(Arrays.asList(
                entity(1L, "Stock A", 10, 2), entity(2L, "Stock B", 5, 1)));

        List<StockDto> result = controller.getStocks();

        assertEquals(2, result.size());
        assertEquals("Stock A", result.get(0).getLibelleStock());
        assertEquals(5, result.get(1).getQte());
    }

    @Test
    void retrieveStock_returnsMappedEntity() {
        when(stockService.retrieveStock(1L)).thenReturn(entity(1L, "Stock A", 10, 2));

        StockDto result = controller.retrieveStock(1L);

        assertEquals(1L, result.getIdStock());
        assertEquals(2, result.getQteMin());
    }

    @Test
    void addStock_savesAndReturnsDto() {
        when(stockService.addStock(any(Stock.class))).thenAnswer(returnsFirstArg());

        StockDto result = controller.addStock(dto(null, "Stock C", 8, 3));

        assertEquals("Stock C", result.getLibelleStock());
        assertEquals(8, result.getQte());
    }

    @Test
    void removeStock_delegatesToService() {
        controller.removeStock(5L);

        verify(stockService).deleteStock(5L);
    }

    @Test
    void modifyStock_returnsUpdatedDto() {
        when(stockService.updateStock(any(Stock.class))).thenAnswer(returnsFirstArg());

        StockDto result = controller.modifyStock(dto(1L, "Stock A bis", 20, 4));

        assertEquals(1L, result.getIdStock());
        assertEquals(20, result.getQte());
    }
}

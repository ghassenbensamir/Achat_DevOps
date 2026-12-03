package tn.esprit.rh.achat.controllers;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.rh.achat.dto.ApiDtos.SecteurActiviteDto;
import tn.esprit.rh.achat.entities.SecteurActivite;
import tn.esprit.rh.achat.services.ISecteurActiviteService;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.AdditionalAnswers.returnsFirstArg;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SecteurActiviteControllerTest {

    @Mock
    ISecteurActiviteService secteurActiviteService;

    @InjectMocks
    SecteurActiviteController controller;

    private SecteurActivite entity(Long id, String code, String libelle) {
        SecteurActivite s = new SecteurActivite();
        s.setIdSecteurActivite(id);
        s.setCodeSecteurActivite(code);
        s.setLibelleSecteurActivite(libelle);
        return s;
    }

    private SecteurActiviteDto dto(Long id, String code, String libelle) {
        SecteurActiviteDto d = new SecteurActiviteDto();
        d.setIdSecteurActivite(id);
        d.setCodeSecteurActivite(code);
        d.setLibelleSecteurActivite(libelle);
        return d;
    }

    @Test
    void getSecteurActivite_returnsMappedList() {
        when(secteurActiviteService.retrieveAllSecteurActivite()).thenReturn(Arrays.asList(
                entity(1L, "S1", "Agro"), entity(2L, "S2", "Textile")));

        List<SecteurActiviteDto> result = controller.getSecteurActivite();

        assertEquals(2, result.size());
        assertEquals("S1", result.get(0).getCodeSecteurActivite());
        assertEquals("Textile", result.get(1).getLibelleSecteurActivite());
    }

    @Test
    void retrieveSecteurActivite_returnsMappedEntity() {
        when(secteurActiviteService.retrieveSecteurActivite(1L)).thenReturn(entity(1L, "S1", "Agro"));

        SecteurActiviteDto result = controller.retrieveSecteurActivite(1L);

        assertEquals(1L, result.getIdSecteurActivite());
        assertEquals("Agro", result.getLibelleSecteurActivite());
    }

    @Test
    void addSecteurActivite_savesAndReturnsDto() {
        when(secteurActiviteService.addSecteurActivite(any(SecteurActivite.class)))
                .thenAnswer(returnsFirstArg());

        SecteurActiviteDto result = controller.addSecteurActivite(dto(null, "S3", "Energie"));

        assertEquals("S3", result.getCodeSecteurActivite());
        assertEquals("Energie", result.getLibelleSecteurActivite());
    }

    @Test
    void removeSecteurActivite_delegatesToService() {
        controller.removeSecteurActivite(5L);

        verify(secteurActiviteService).deleteSecteurActivite(5L);
    }

    @Test
    void modifySecteurActivite_returnsUpdatedDto() {
        when(secteurActiviteService.updateSecteurActivite(any(SecteurActivite.class)))
                .thenAnswer(returnsFirstArg());

        SecteurActiviteDto result = controller.modifySecteurActivite(dto(1L, "S1", "Agroalimentaire"));

        assertEquals(1L, result.getIdSecteurActivite());
        assertEquals("Agroalimentaire", result.getLibelleSecteurActivite());
    }
}

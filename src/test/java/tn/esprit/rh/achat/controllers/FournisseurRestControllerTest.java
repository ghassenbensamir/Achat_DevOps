package tn.esprit.rh.achat.controllers;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.rh.achat.dto.ApiDtos.DetailFournisseurDto;
import tn.esprit.rh.achat.dto.ApiDtos.FournisseurDto;
import tn.esprit.rh.achat.entities.Fournisseur;
import tn.esprit.rh.achat.entities.SecteurActivite;
import tn.esprit.rh.achat.services.IFournisseurService;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.AdditionalAnswers.returnsFirstArg;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FournisseurRestControllerTest {

    @Mock
    IFournisseurService fournisseurService;

    @InjectMocks
    FournisseurRestController controller;

    private Fournisseur entity(Long id, String code, String libelle) {
        Fournisseur f = new Fournisseur();
        f.setIdFournisseur(id);
        f.setCode(code);
        f.setLibelle(libelle);
        return f;
    }

    private FournisseurDto dto(Long id, String code, String libelle) {
        FournisseurDto d = new FournisseurDto();
        d.setIdFournisseur(id);
        d.setCode(code);
        d.setLibelle(libelle);
        return d;
    }

    @Test
    void getFournisseurs_returnsMappedList() {
        when(fournisseurService.retrieveAllFournisseurs()).thenReturn(Arrays.asList(
                entity(1L, "F1", "Societe A"), entity(2L, "F2", "Societe B")));

        List<FournisseurDto> result = controller.getFournisseurs();

        assertEquals(2, result.size());
        assertEquals("F1", result.get(0).getCode());
        assertEquals("Societe B", result.get(1).getLibelle());
    }

    @Test
    void retrieveFournisseur_returnsMappedEntityWithSectorIds() {
        Fournisseur f = entity(1L, "F1", "Societe A");
        SecteurActivite secteur = new SecteurActivite();
        secteur.setIdSecteurActivite(9L);
        f.setSecteurActivites(new HashSet<SecteurActivite>(Collections.singletonList(secteur)));
        when(fournisseurService.retrieveFournisseur(1L)).thenReturn(f);

        FournisseurDto result = controller.retrieveFournisseur(1L);

        assertEquals(1L, result.getIdFournisseur());
        assertEquals(Collections.singletonList(9L), result.getSecteurActiviteIds());
    }

    @Test
    void addFournisseur_savesAndReturnsDto() {
        when(fournisseurService.addFournisseur(any(Fournisseur.class))).thenAnswer(returnsFirstArg());

        FournisseurDto input = dto(null, "F3", "Societe C");
        DetailFournisseurDto detail = new DetailFournisseurDto();
        detail.setEmail("contact@societe-c.tn");
        input.setDetailFournisseur(detail);
        input.setSecteurActiviteIds(Arrays.asList(1L, 2L));

        FournisseurDto result = controller.addFournisseur(input);

        assertEquals("F3", result.getCode());
        assertEquals("contact@societe-c.tn", result.getDetailFournisseur().getEmail());
        assertEquals(2, result.getSecteurActiviteIds().size());
    }

    @Test
    void removeFournisseur_delegatesToService() {
        controller.removeFournisseur(5L);

        verify(fournisseurService).deleteFournisseur(5L);
    }

    @Test
    void modifyFournisseur_returnsUpdatedDto() {
        when(fournisseurService.updateFournisseur(any(Fournisseur.class))).thenAnswer(returnsFirstArg());

        FournisseurDto result = controller.modifyFournisseur(dto(1L, "F1", "Societe A bis"));

        assertEquals(1L, result.getIdFournisseur());
        assertEquals("Societe A bis", result.getLibelle());
    }

    @Test
    void assignSecteurActiviteToFournisseur_delegatesToService() {
        controller.assignSecteurActiviteToFournisseur(3L, 4L);

        verify(fournisseurService).assignSecteurActiviteToFournisseur(3L, 4L);
    }
}

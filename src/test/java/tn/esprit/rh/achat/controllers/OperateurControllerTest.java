package tn.esprit.rh.achat.controllers;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.rh.achat.dto.ApiDtos.OperateurDto;
import tn.esprit.rh.achat.dto.ApiDtos.OperateurRequest;
import tn.esprit.rh.achat.entities.Operateur;
import tn.esprit.rh.achat.services.IOperateurService;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.AdditionalAnswers.returnsFirstArg;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OperateurControllerTest {

    @Mock
    IOperateurService operateurService;

    @InjectMocks
    OperateurController controller;

    private Operateur entity(Long id, String nom, String prenom) {
        Operateur o = new Operateur();
        o.setIdOperateur(id);
        o.setNom(nom);
        o.setPrenom(prenom);
        return o;
    }

    private OperateurRequest request(Long id, String nom, String prenom, String password) {
        OperateurRequest r = new OperateurRequest();
        r.setIdOperateur(id);
        r.setNom(nom);
        r.setPrenom(prenom);
        r.setPassword(password);
        return r;
    }

    @Test
    void getOperateurs_returnsMappedList() {
        when(operateurService.retrieveAllOperateurs()).thenReturn(Arrays.asList(
                entity(1L, "Ben Ali", "Sami"), entity(2L, "Trabelsi", "Nour")));

        List<OperateurDto> result = controller.getOperateurs();

        assertEquals(2, result.size());
        assertEquals("Ben Ali", result.get(0).getNom());
        assertEquals("Nour", result.get(1).getPrenom());
    }

    @Test
    void retrieveOperateur_returnsMappedEntity() {
        when(operateurService.retrieveOperateur(1L)).thenReturn(entity(1L, "Ben Ali", "Sami"));

        OperateurDto result = controller.retrieveOperateur(1L);

        assertEquals(1L, result.getIdOperateur());
        assertEquals("Sami", result.getPrenom());
    }

    @Test
    void addOperateur_passesPasswordToServiceButNotBackToClient() {
        when(operateurService.addOperateur(any(Operateur.class))).thenAnswer(returnsFirstArg());

        OperateurDto result = controller.addOperateur(request(null, "Gharbi", "Ines", "secret"));

        ArgumentCaptor<Operateur> captor = ArgumentCaptor.forClass(Operateur.class);
        verify(operateurService).addOperateur(captor.capture());
        assertEquals("secret", captor.getValue().getPassword());
        assertEquals("Gharbi", result.getNom());   // OperateurDto has no password field
    }

    @Test
    void removeOperateur_delegatesToService() {
        controller.removeOperateur(5L);

        verify(operateurService).deleteOperateur(5L);
    }

    @Test
    void modifyOperateur_returnsUpdatedDto() {
        when(operateurService.updateOperateur(any(Operateur.class))).thenAnswer(returnsFirstArg());

        OperateurDto result = controller.modifyOperateur(request(1L, "Ben Ali", "Samir", "pwd"));

        assertEquals(1L, result.getIdOperateur());
        assertEquals("Samir", result.getPrenom());
    }
}

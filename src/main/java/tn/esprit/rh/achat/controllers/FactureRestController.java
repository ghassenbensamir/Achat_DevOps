package tn.esprit.rh.achat.controllers;

import io.swagger.annotations.Api;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.rh.achat.dto.ApiDtos.FactureDto;
import tn.esprit.rh.achat.dto.DtoMapper;
import tn.esprit.rh.achat.services.IFactureService;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@Api(tags = "Gestion des factures")
@RequestMapping("/facture")
@RequiredArgsConstructor
public class FactureRestController {

    private final IFactureService factureService;

    @GetMapping("/retrieve-all-factures")
    @ResponseBody
    public List<FactureDto> getFactures() {
        return factureService.retrieveAllFactures()
                .stream()
                .map(DtoMapper::toDto)
                .collect(Collectors.toList());
    }

    @GetMapping("/retrieve-facture/{facture-id}")
    @ResponseBody
    public FactureDto retrieveFacture(
            @PathVariable("facture-id") Long factureId) {
        return DtoMapper.toDto(factureService.retrieveFacture(factureId));
    }

    @PostMapping("/add-facture")
    @ResponseBody
    public FactureDto addFacture(@RequestBody FactureDto dto) {
        return DtoMapper.toDto(
                factureService.addFacture(DtoMapper.toEntity(dto)));
    }

    @PutMapping("/cancel-facture/{facture-id}")
    @ResponseBody
    public void cancelFacture(@PathVariable("facture-id") Long factureId) {
        factureService.cancelFacture(factureId);
    }

    @GetMapping("/getFactureByFournisseur/{fournisseur-id}")
    @ResponseBody
    public List<FactureDto> getFactureByFournisseur(
            @PathVariable("fournisseur-id") Long fournisseurId) {
        return factureService.getFacturesByFournisseur(fournisseurId)
                .stream()
                .map(DtoMapper::toDto)
                .collect(Collectors.toList());
    }

    @PutMapping("/assignOperateurToFacture/{idOperateur}/{idFacture}")
    public void assignOperateurToFacture(
            @PathVariable("idOperateur") Long idOperateur,
            @PathVariable("idFacture") Long idFacture) {
        factureService.assignOperateurToFacture(idOperateur, idFacture);
    }

    @GetMapping("/pourcentageRecouvrement/{startDate}/{endDate}")
    public float pourcentageRecouvrement(
            @PathVariable("startDate")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date startDate,
            @PathVariable("endDate")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date endDate) {
        try {
            return factureService.pourcentageRecouvrement(startDate, endDate);
        } catch (Exception e) {
            return 0;
        }
    }
}
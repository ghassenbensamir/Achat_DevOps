package tn.esprit.rh.achat.controllers;

import io.swagger.annotations.Api;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.rh.achat.dto.ApiDtos.ReglementDto;
import tn.esprit.rh.achat.dto.DtoMapper;
import tn.esprit.rh.achat.services.IReglementService;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@Api(tags = "Gestion des reglements")
@RequestMapping("/reglement")
@RequiredArgsConstructor
public class ReglementRestController {

    private final IReglementService reglementService;

    @PostMapping("/add-reglement")
    @ResponseBody
    public ReglementDto addReglement(@RequestBody ReglementDto dto) {
        return DtoMapper.toDto(
                reglementService.addReglement(DtoMapper.toEntity(dto)));
    }

    @GetMapping("/retrieve-all-reglements")
    @ResponseBody
    public List<ReglementDto> getReglement() {
        return reglementService.retrieveAllReglements()
                .stream()
                .map(DtoMapper::toDto)
                .collect(Collectors.toList());
    }

    @GetMapping("/retrieve-reglement/{reglement-id}")
    @ResponseBody
    public ReglementDto retrieveReglement(
            @PathVariable("reglement-id") Long reglementId) {
        return DtoMapper.toDto(
                reglementService.retrieveReglement(reglementId));
    }

    @GetMapping("/retrieveReglementByFacture/{facture-id}")
    @ResponseBody
    public List<ReglementDto> retrieveReglementByFacture(
            @PathVariable("facture-id") Long factureId) {
        return reglementService.retrieveReglementByFacture(factureId)
                .stream()
                .map(DtoMapper::toDto)
                .collect(Collectors.toList());
    }

    @GetMapping("/getChiffreAffaireEntreDeuxDate/{startDate}/{endDate}")
    public float getChiffreAffaireEntreDeuxDate(
            @PathVariable("startDate")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date startDate,
            @PathVariable("endDate")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date endDate) {
        try {
            return reglementService.getChiffreAffaireEntreDeuxDate(
                    startDate, endDate);
        } catch (Exception e) {
            return 0;
        }
    }
}
package tn.esprit.rh.achat.controllers;

import io.swagger.annotations.Api;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.rh.achat.dto.ApiDtos.ProduitDto;
import tn.esprit.rh.achat.dto.DtoMapper;
import tn.esprit.rh.achat.services.IProduitService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@CrossOrigin("*")
@Api(tags = "Gestion des produits")
@RequestMapping("/produit")
@RequiredArgsConstructor
public class ProduitRestController {

	private final IProduitService produitService;

	@GetMapping("/retrieve-all-produits")
	@ResponseBody
	public List<ProduitDto> getProduits() {
		return produitService.retrieveAllProduits()
				.stream()
				.map(DtoMapper::toDto)
				.collect(Collectors.toList());
	}

	@GetMapping("/retrieve-produit/{produit-id}")
	@ResponseBody
	public ProduitDto retrieveProduit(
			@PathVariable("produit-id") Long produitId) {
		return DtoMapper.toDto(produitService.retrieveProduit(produitId));
	}

	@PostMapping("/add-produit")
	@ResponseBody
	public ProduitDto addProduit(@RequestBody ProduitDto dto) {
		return DtoMapper.toDto(
				produitService.addProduit(DtoMapper.toEntity(dto)));
	}

	@DeleteMapping("/remove-produit/{produit-id}")
	@ResponseBody
	public void removeProduit(@PathVariable("produit-id") Long produitId) {
		produitService.deleteProduit(produitId);
	}

	@PutMapping("/modify-produit")
	@ResponseBody
	public ProduitDto modifyProduit(@RequestBody ProduitDto dto) {
		return DtoMapper.toDto(
				produitService.updateProduit(DtoMapper.toEntity(dto)));
	}

	@PutMapping("/assignProduitToStock/{idProduit}/{idStock}")
	public void assignProduitToStock(
			@PathVariable("idProduit") Long idProduit,
			@PathVariable("idStock") Long idStock) {
		produitService.assignProduitToStock(idProduit, idStock);
	}
}
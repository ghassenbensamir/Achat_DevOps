package tn.esprit.rh.achat.controllers;

import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.*;
import tn.esprit.rh.achat.dto.ApiDtos.CategorieProduitDto;
import tn.esprit.rh.achat.dto.DtoMapper;
import tn.esprit.rh.achat.services.ICategorieProduitService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@Api(tags = "Gestion des categories Produit")
@RequestMapping("/categorieProduit")
public class CategorieProduitController {

	private final ICategorieProduitService categorieProduitService;

	public CategorieProduitController(ICategorieProduitService categorieProduitService) {
		this.categorieProduitService = categorieProduitService;
	}

	@GetMapping("/retrieve-all-categorieProduit")
	public List<CategorieProduitDto> getCategorieProduit() {
		return categorieProduitService.retrieveAllCategorieProduits()
				.stream()
				.map(DtoMapper::toDto)
				.collect(Collectors.toList());
	}

	@GetMapping("/retrieve-categorieProduit/{categorieProduit-id}")
	public CategorieProduitDto retrieveCategorieProduit(
			@PathVariable("categorieProduit-id") Long categorieProduitId) {
		return DtoMapper.toDto(
				categorieProduitService.retrieveCategorieProduit(categorieProduitId));
	}

	@PostMapping("/add-categorieProduit")
	public CategorieProduitDto addCategorieProduit(
			@RequestBody CategorieProduitDto dto) {
		return DtoMapper.toDto(
				categorieProduitService.addCategorieProduit(DtoMapper.toEntity(dto)));
	}

	@DeleteMapping("/remove-categorieProduit/{categorieProduit-id}")
	public void removeCategorieProduit(
			@PathVariable("categorieProduit-id") Long categorieProduitId) {
		categorieProduitService.deleteCategorieProduit(categorieProduitId);
	}

	@PutMapping("/modify-categorieProduit")
	public CategorieProduitDto modifyCategorieProduit(
			@RequestBody CategorieProduitDto dto) {
		return DtoMapper.toDto(
				categorieProduitService.updateCategorieProduit(DtoMapper.toEntity(dto)));
	}
}
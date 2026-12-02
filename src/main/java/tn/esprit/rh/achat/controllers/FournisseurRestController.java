package tn.esprit.rh.achat.controllers;

import io.swagger.annotations.Api;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.rh.achat.dto.ApiDtos.FournisseurDto;
import tn.esprit.rh.achat.dto.DtoMapper;
import tn.esprit.rh.achat.services.IFournisseurService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@Api(tags = "Gestion des fournisseurss")
@RequestMapping("/fournisseur")
@RequiredArgsConstructor
public class FournisseurRestController {

	private final IFournisseurService fournisseurService;

	@GetMapping("/retrieve-all-fournisseurs")
	@ResponseBody
	public List<FournisseurDto> getFournisseurs() {
		return fournisseurService.retrieveAllFournisseurs()
				.stream()
				.map(DtoMapper::toDto)
				.collect(Collectors.toList());
	}

	@GetMapping("/retrieve-fournisseur/{fournisseur-id}")
	@ResponseBody
	public FournisseurDto retrieveFournisseur(
			@PathVariable("fournisseur-id") Long fournisseurId) {
		return DtoMapper.toDto(
				fournisseurService.retrieveFournisseur(fournisseurId));
	}

	@PostMapping("/add-fournisseur")
	@ResponseBody
	public FournisseurDto addFournisseur(@RequestBody FournisseurDto dto) {
		return DtoMapper.toDto(
				fournisseurService.addFournisseur(DtoMapper.toEntity(dto)));
	}

	@DeleteMapping("/remove-fournisseur/{fournisseur-id}")
	@ResponseBody
	public void removeFournisseur(
			@PathVariable("fournisseur-id") Long fournisseurId) {
		fournisseurService.deleteFournisseur(fournisseurId);
	}

	@PutMapping("/modify-fournisseur")
	@ResponseBody
	public FournisseurDto modifyFournisseur(@RequestBody FournisseurDto dto) {
		return DtoMapper.toDto(
				fournisseurService.updateFournisseur(DtoMapper.toEntity(dto)));
	}

	@PutMapping("/assignSecteurActiviteToFournisseur/{idSecteurActivite}/{idFournisseur}")
	public void assignSecteurActiviteToFournisseur(
			@PathVariable("idSecteurActivite") Long idSecteurActivite,
			@PathVariable("idFournisseur") Long idFournisseur) {
		fournisseurService.assignSecteurActiviteToFournisseur(
				idSecteurActivite, idFournisseur);
	}
}
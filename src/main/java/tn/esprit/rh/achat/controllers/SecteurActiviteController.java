package tn.esprit.rh.achat.controllers;

import io.swagger.annotations.Api;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.rh.achat.dto.ApiDtos.SecteurActiviteDto;
import tn.esprit.rh.achat.dto.DtoMapper;
import tn.esprit.rh.achat.services.ISecteurActiviteService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@Api(tags = "Gestion des secteurs activites")
@RequestMapping("/secteurActivite")
@RequiredArgsConstructor
public class SecteurActiviteController {

	private final ISecteurActiviteService secteurActiviteService;

	@GetMapping("/retrieve-all-secteurActivite")
	@ResponseBody
	public List<SecteurActiviteDto> getSecteurActivite() {
		return secteurActiviteService.retrieveAllSecteurActivite()
				.stream()
				.map(DtoMapper::toDto)
				.collect(Collectors.toList());
	}

	@GetMapping("/retrieve-secteurActivite/{secteurActivite-id}")
	@ResponseBody
	public SecteurActiviteDto retrieveSecteurActivite(
			@PathVariable("secteurActivite-id") Long secteurActiviteId) {
		return DtoMapper.toDto(
				secteurActiviteService.retrieveSecteurActivite(secteurActiviteId));
	}

	@PostMapping("/add-secteurActivite")
	@ResponseBody
	public SecteurActiviteDto addSecteurActivite(
			@RequestBody SecteurActiviteDto dto) {
		return DtoMapper.toDto(
				secteurActiviteService.addSecteurActivite(DtoMapper.toEntity(dto)));
	}

	@DeleteMapping("/remove-secteurActivite/{secteurActivite-id}")
	@ResponseBody
	public void removeSecteurActivite(
			@PathVariable("secteurActivite-id") Long secteurActiviteId) {
		secteurActiviteService.deleteSecteurActivite(secteurActiviteId);
	}

	@PutMapping("/modify-secteurActivite")
	@ResponseBody
	public SecteurActiviteDto modifySecteurActivite(
			@RequestBody SecteurActiviteDto dto) {
		return DtoMapper.toDto(
				secteurActiviteService.updateSecteurActivite(DtoMapper.toEntity(dto)));
	}
}
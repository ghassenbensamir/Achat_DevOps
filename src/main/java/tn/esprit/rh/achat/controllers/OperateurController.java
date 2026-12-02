package tn.esprit.rh.achat.controllers;

import io.swagger.annotations.Api;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.rh.achat.dto.ApiDtos.OperateurDto;
import tn.esprit.rh.achat.dto.ApiDtos.OperateurRequest;
import tn.esprit.rh.achat.dto.DtoMapper;
import tn.esprit.rh.achat.services.IOperateurService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@Api(tags = "Gestion des opérateurs")
@RequestMapping("/operateur")
@RequiredArgsConstructor
public class OperateurController {

	private final IOperateurService operateurService;

	@GetMapping("/retrieve-all-operateurs")
	@ResponseBody
	public List<OperateurDto> getOperateurs() {
		return operateurService.retrieveAllOperateurs()
				.stream()
				.map(DtoMapper::toDto)
				.collect(Collectors.toList());
	}

	@GetMapping("/retrieve-operateur/{operateur-id}")
	@ResponseBody
	public OperateurDto retrieveOperateur(
			@PathVariable("operateur-id") Long operateurId) {
		return DtoMapper.toDto(
				operateurService.retrieveOperateur(operateurId));
	}

	@PostMapping("/add-operateur")
	@ResponseBody
	public OperateurDto addOperateur(@RequestBody OperateurRequest dto) {
		return DtoMapper.toDto(
				operateurService.addOperateur(DtoMapper.toEntity(dto)));
	}

	@DeleteMapping("/remove-operateur/{operateur-id}")
	@ResponseBody
	public void removeOperateur(
			@PathVariable("operateur-id") Long operateurId) {
		operateurService.deleteOperateur(operateurId);
	}

	@PutMapping("/modify-operateur")
	@ResponseBody
	public OperateurDto modifyOperateur(@RequestBody OperateurRequest dto) {
		return DtoMapper.toDto(
				operateurService.updateOperateur(DtoMapper.toEntity(dto)));
	}
}
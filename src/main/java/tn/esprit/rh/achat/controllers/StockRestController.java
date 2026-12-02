package tn.esprit.rh.achat.controllers;

import io.swagger.annotations.Api;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.rh.achat.dto.ApiDtos.StockDto;
import tn.esprit.rh.achat.dto.DtoMapper;
import tn.esprit.rh.achat.services.IStockService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@Api(tags = "Gestion des stocks")
@RequestMapping("/stock")
@RequiredArgsConstructor
public class StockRestController {

	private final IStockService stockService;

	@GetMapping("/retrieve-all-stocks")
	@ResponseBody
	public List<StockDto> getStocks() {
		return stockService.retrieveAllStocks()
				.stream()
				.map(DtoMapper::toDto)
				.collect(Collectors.toList());
	}

	@GetMapping("/retrieve-stock/{stock-id}")
	@ResponseBody
	public StockDto retrieveStock(@PathVariable("stock-id") Long stockId) {
		return DtoMapper.toDto(stockService.retrieveStock(stockId));
	}

	@PostMapping("/add-stock")
	@ResponseBody
	public StockDto addStock(@RequestBody StockDto dto) {
		return DtoMapper.toDto(
				stockService.addStock(DtoMapper.toEntity(dto)));
	}

	@DeleteMapping("/remove-stock/{stock-id}")
	@ResponseBody
	public void removeStock(@PathVariable("stock-id") Long stockId) {
		stockService.deleteStock(stockId);
	}

	@PutMapping("/modify-stock")
	@ResponseBody
	public StockDto modifyStock(@RequestBody StockDto dto) {
		return DtoMapper.toDto(
				stockService.updateStock(DtoMapper.toEntity(dto)));
	}
}
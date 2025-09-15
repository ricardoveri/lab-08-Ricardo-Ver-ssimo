package br.ufpb.dcx.dsc.figurinhas.controller;

import br.ufpb.dcx.dsc.figurinhas.dto.FigurinhaDTO;
import br.ufpb.dcx.dsc.figurinhas.models.Figurinha;
import br.ufpb.dcx.dsc.figurinhas.services.FigurinhaService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path="/api")
@Validated
public class FigurinhaController {
    private final ModelMapper modelMapper;
    private final FigurinhaService figurinhaService;

    public FigurinhaController(FigurinhaService figurinhaService, ModelMapper modelMapper) {
        this.figurinhaService = figurinhaService;
        this.modelMapper = modelMapper;
    }

    @GetMapping(path = "/figurinha/{figurinhaId}")
    public FigurinhaDTO getFigurinha(@PathVariable @Min(1) Long figurinhaId){
        Figurinha f =  figurinhaService.getFigurinha(figurinhaId);
        return convertToDTO(f);
    }

    @GetMapping("/figurinha")
    public List<FigurinhaDTO> getFilteredFigurinhas(){
        List<Figurinha> figurinhas = figurinhaService.listFigurinhas();
        return figurinhas.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @PostMapping("/figurinha")
    @ResponseStatus(HttpStatus.CREATED)
    public FigurinhaDTO createFigurinha(@Valid @RequestBody FigurinhaDTO figurinhaDTO){
        Figurinha f = convertToEntity(figurinhaDTO);
        Figurinha figurinhaCreated = figurinhaService.saveFigurinha(f);
        return convertToDTO(figurinhaCreated);
    }

    @PutMapping("/figurinha/{figurinhaId}")
    public FigurinhaDTO updateFigurinha(@PathVariable @Min(1) Long figurinhaId, @Valid @RequestBody FigurinhaDTO figurinhaDTO){
        Figurinha f = convertToEntity(figurinhaDTO);
        Figurinha figurinhaUpdated = figurinhaService.updateFigurinha(figurinhaId, f);
        return convertToDTO(figurinhaUpdated);
    }

    @DeleteMapping("/figurinha/{figurinhaId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteFigurinha(@PathVariable @Min(1) Long figurinhaId){
        figurinhaService.deleteFigurinha(figurinhaId);
    }

    private FigurinhaDTO convertToDTO(Figurinha f) {
        return modelMapper.map(f, FigurinhaDTO.class);
    }

    private Figurinha convertToEntity(FigurinhaDTO figurinhaDTO) {
        return modelMapper.map(figurinhaDTO, Figurinha.class);
    }
}
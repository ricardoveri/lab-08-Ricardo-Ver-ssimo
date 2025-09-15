package br.ufpb.dcx.dsc.figurinhas.controller;

import br.ufpb.dcx.dsc.figurinhas.dto.AlbumDTO;
import br.ufpb.dcx.dsc.figurinhas.models.Album;
import br.ufpb.dcx.dsc.figurinhas.services.AlbumService;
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
@Validated // Adicionado para validação de path variables/query params
public class AlbumController {
    private final ModelMapper modelMapper;
    private final AlbumService albumService;

    public AlbumController(AlbumService albumService, ModelMapper modelMapper) {
        this.albumService = albumService;
        this.modelMapper = modelMapper;
    }

    @GetMapping(path = "/album/{albumId}")
    public AlbumDTO getAlbum(@PathVariable @Min(1) Long albumId){
        Album a =  albumService.getAlbum(albumId);
        return convertToDTO(a);
    }

    @GetMapping("/album")
    public List<AlbumDTO> getFilteredAlbuns(){
        List<Album> albuns = albumService.listAlbuns();
        return albuns.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @PostMapping("/user/{userId}/album")
    @ResponseStatus(HttpStatus.CREATED) // Boa prática: retornar 201 para criação
    public AlbumDTO createAlbum(@PathVariable @Min(1) Long userId, @Valid @RequestBody AlbumDTO albumDTO){
        Album a = convertToEntity(albumDTO);
        Album albumCreated = albumService.saveAlbum(a, userId);
        return convertToDTO(albumCreated);
    }

    @PutMapping("/album/{albumId}")
    public AlbumDTO updateAlbum(@PathVariable @Min(1) Long albumId, @Valid @RequestBody AlbumDTO albumDTO){
        Album a = convertToEntity(albumDTO);
        Album albumUpdated = albumService.updateAlbum(albumId, a);
        return convertToDTO(albumUpdated);
    }

    @DeleteMapping("/album/{albumId}")
    @ResponseStatus(HttpStatus.NO_CONTENT) // Boa prática: retornar 204 para deleção bem-sucedida
    public void deleteAlbum(@PathVariable @Min(1) Long albumId){
        albumService.deleteAlbum(albumId);
    }

    private AlbumDTO convertToDTO(Album a) {
        return modelMapper.map(a, AlbumDTO.class);
    }

    private Album convertToEntity(AlbumDTO albumDTO) {
        return modelMapper.map(albumDTO, Album.class);
    }
}